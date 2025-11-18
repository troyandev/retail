package com.troyandev.retail.test;

import static com.tngtech.archunit.core.domain.JavaModifier.PUBLIC;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.methods;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.assertj.core.api.SoftAssertions;

import com.querydsl.core.types.Expression;
import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.domain.JavaConstructor;
import com.tngtech.archunit.core.domain.JavaParameter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.conditions.ArchConditions;
import com.troyandev.retail.core.buildingblock.BuildingBlock;
import com.troyandev.retail.core.buildingblock.Dto;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;
import com.troyandev.retail.core.buildingblock.application.ApplicationAttribute;
import com.troyandev.retail.core.buildingblock.application.ApplicationMapper;
import com.troyandev.retail.core.buildingblock.domain.DomainRepository;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntity;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@AnalyzeClasses(
    packages = "com.troyandev.retail.bctx",
    importOptions = {ImportOption.DoNotIncludeTests.class, ImportOption.DoNotIncludeJars.class})
public class ArchUnitTest {

  private static final String BASE_PACKAGE = "com.troyandev.retail";

  private static final Set<String> METHOD_NAMES_ALLOWED_RETURN_ENTITY =
      Set.of("delete", "findById", "save");

  private static final Set<Class<?>> TYPES_FOR_ATTRIBUTES =
      Set.of(
          String.class,
          Integer.class,
          Boolean.class,
          BigDecimal.class,
          LocalDate.class,
          LocalDateTime.class);

  @ArchTest
  static final ArchRule layer_dependencies_are_respected =
      layeredArchitecture()
          .consideringAllDependencies()
          .layer("Adapter")
          .definedBy(BASE_PACKAGE + ".bctx.*.adapter..")
          .layer("Application")
          .definedBy(BASE_PACKAGE + ".bctx.*.application..")
          .layer("Domain")
          .definedBy(BASE_PACKAGE + ".bctx.*.domain..")
          .whereLayer("Adapter")
          .mayNotBeAccessedByAnyLayer()
          .whereLayer("Application")
          .mayOnlyBeAccessedByLayers("Adapter")
          .whereLayer("Domain")
          .mayOnlyBeAccessedByLayers("Application", "Adapter");

  @ArchTest
  static final ArchRule all_classes_shouold_implement_building_block =
      classes()
          .that()
          .areNotAssignableTo(Expression.class) // exclude queryDSL QTypes
          .and()
          .areTopLevelClasses() // exclude inner classes created by lombok
          .should()
          .beAssignableTo(BuildingBlock.class);

  @ArchTest
  static final ArchRule all_controllers_should_use_DTO_as_parameters_and_return_types =
      methods()
          .that()
          .areDeclaredInClassesThat()
          .areAssignableTo(ApiController.class)
          .and()
          .arePublic()
          .should(
              ArchConditions.be(
                  DescribedPredicate.describe(
                      "having parameters and return types as DTO building block or primitive types",
                      method -> {
                        // Check if the generic type is DTO
                        Set<JavaClass> classes = method.getAllInvolvedRawTypes();
                        long primitiveNumber =
                            classes.stream().filter(c -> c.isPrimitive()).count();
                        long dtoNumber =
                            classes.stream().filter(c -> c.isAssignableTo(Dto.class)).count();
                        long principalNumber =
                            classes.stream().filter(c -> c.isAssignableTo(Principal.class)).count();
                        long collection =
                            classes.stream()
                                .filter(
                                    c ->
                                        c.isAssignableTo(Iterable.class)
                                            || c.isAssignableTo(Map.class))
                                .count();

                        if (collection + dtoNumber + principalNumber + primitiveNumber
                            == classes.size()) {
                          return true;
                        }
                        return false;
                      })));

  @ArchTest
  static final ArchRule all_controller_parameters_should_be_validated =
      methods()
          .that()
          .areDeclaredInClassesThat()
          .areAssignableTo(ApiController.class)
          .and()
          .arePublic()
          .should(
              ArchConditions.be(
                  DescribedPredicate.describe(
                      "having parameters with jakarta.validation.Valid annotation",
                      method -> {
                        for (JavaParameter parameter : method.getParameters()) {
                          if (parameter.tryGetAnnotationOfType(Valid.class).isEmpty()
                              && !parameter.getRawType().isAssignableTo(Principal.class)) {
                            return false;
                          }
                        }
                        return true;
                      })));

  @ArchTest
  static final ArchRule all_repositories_should_not_return_entity_except_findById_method =
      methods()
          .that()
          .areDeclaredInClassesThat()
          .areAssignableTo(DomainRepository.class)
          .and()
          .arePublic()
          .should(
              ArchConditions.be(
                  DescribedPredicate.describe(
                      "not return Entity except " + METHOD_NAMES_ALLOWED_RETURN_ENTITY,
                      method -> {
                        if (!METHOD_NAMES_ALLOWED_RETURN_ENTITY.contains(method.getName())) {
                          Set<JavaClass> classes = method.getAllInvolvedRawTypes();
                          return classes.stream()
                              .filter(c -> c.isAssignableTo(DomainEntity.class))
                              .findAny()
                              .isEmpty();
                        }
                        return true;
                      })));

  @ArchTest
  static final ArchRule all_transactions_should_start_in_controller_only =
      methods()
          .that()
          .areDeclaredInClassesThat()
          .areAssignableTo(BuildingBlock.class)
          .should(
              ArchConditions.be(
                  DescribedPredicate.describe(
                      " not has annotation @Transactional except public method of controllers",
                      method -> {
                        if (method.isAnnotatedWith(Transactional.class)) {

                          if (method.getModifiers().contains(PUBLIC)
                              && method.getOwner().isAssignableTo(ApiController.class)) {
                            return true;
                          }
                          return false;
                        }
                        return true;
                      })));

  @ArchTest
  static final ArchRule building_blocks_should_not_have_public_cunstructor_except_dto =
      classes()
          .that()
          .areAssignableTo(BuildingBlock.class)
          .and()
          .areNotAssignableTo(Dto.class)
          .and()
          .areNotAssignableTo(ApplicationMapper.class)
          .should(
              ArchConditions.be(
                  DescribedPredicate.describe(
                      "has no public constructors",
                      clazz -> {
                        for (JavaConstructor c : clazz.getConstructors()) {
                          if (c.getModifiers().contains(PUBLIC)) {
                            return false;
                          }
                        }
                        return true;
                      })));

  @ArchTest
  static final ArchRule dto_interfaces_should_be_implemented_onlyby_records_or_enums =
      classes()
          .that()
          .areNotInterfaces()
          .and()
          .areNotRecords()
          .and()
          .areNotEnums()
          .and()
          .areAssignableTo(Dto.class)
          .should(ArchConditions.beRecords())
          .allowEmptyShould(true);

  @ArchTest
  static void records_should_have_one_simple_field(JavaClasses classes) {

    SoftAssertions softly = new SoftAssertions();

    var attributes =
        classes.stream()
            .filter(
                c ->
                    c.isAssignableTo(ApplicationAttribute.class)
                        || c.isAssignableTo(DomainAttribute.class))
            .toList();

    for (var recordClass : attributes) {
      Class<?> clazz = recordClass.reflect();
      if (clazz.isRecord()) {
        var recordComponents = clazz.getRecordComponents();

        softly
            .assertThat(recordComponents)
            .withFailMessage(
                "Record %s must have exactly one component, but has %d",
                clazz.getName(), recordComponents.length)
            .hasSize(1);

        if (recordComponents.length == 1) {
          Class<?> fieldType = recordComponents[0].getType();
          boolean isSimple = fieldType.isPrimitive() || TYPES_FOR_ATTRIBUTES.contains(fieldType);

          softly
              .assertThat(isSimple)
              .withFailMessage(
                  "Record %s has non-simple component type: %s",
                  clazz.getName(), fieldType.getName())
              .isTrue();
        }
      }
    }

    softly.assertAll(); // throws one exception with all collected failures
  }
}
