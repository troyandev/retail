package com.troyandev.retail.core.buildingblock.domain.entity;

import static java.util.Objects.requireNonNull;

import java.util.Objects;

import jakarta.persistence.OptimisticLockException;

import org.springframework.data.jpa.repository.support.QuerydslRepositorySupport;

import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.BeanPath;
import com.querydsl.jpa.JPQLQuery;
import com.troyandev.retail.core.buildingblock.Dto;
import com.troyandev.retail.core.buildingblock.domain.DomainRepository;

public abstract class AbstractDomainRepository<E extends AuditDomainEntity, I>
    extends QuerydslRepositorySupport implements DomainRepository {

  private final EntityPath<E> entityPath;
  private final BeanPath<I> idPath;

  protected AbstractDomainRepository(EntityPath<E> entityPath, BeanPath<I> idPath) {
    super(entityPath.getType());
    this.entityPath = entityPath;
    this.idPath = idPath;
  }

  protected <U> JPQLQuery<U> select(Expression<U> expr) {
    return getQuerydsl().createQuery().select(expr).from(entityPath);
  }

  public E save(E entity) {
    getEntityManager().persist(entity);
    return entity;
  }

  public void delete(E entity) {
    getEntityManager().remove(entity);
  }

  private E findByIdInternal(I id) {
    return requireNonNull(
        from(entityPath).where(idPath.eq(id)).fetchOne(),
        "No result for " + entityPath.getType().getCanonicalName() + " with id: " + id);
  }

  /**
   * Entity version is overiden to ensure that no updates are possible. To have an antity with
   * update - always use ({@link AbstractDomainRepository#findById(Object, EntityVersion)}
   */
  public E findById(I id) {
    return findByIdInternal(id);
  }

  public E findById(I id, EntityVersion version) {

    E entity = findByIdInternal(id);

    checkIfEntityIsNotAggregateChild(entity);

    checkVersion(id, entity, version);

    entity.getAuditMetaData().markVersionAsValid();

    return entity;
  }

  // TODO ensure that version check is not required
  public E findByIdIgnoringOptimistingLocking(I id) {

    E entity = findByIdInternal(id);

    entity.getAuditMetaData().markVersionAsValid();

    return entity;
  }



  private void checkVersion(I id, E entity, EntityVersion version) {

    EntityVersion originalVersion = entity.getVersion();

    if (!originalVersion.equals(version)) {
      throw new OptimisticLockException(
          entityPath.getType().getCanonicalName()
              + " with id: "
              + id
              + " requested version: "
              + version
              + " not match to db version:"
              + originalVersion);
    }
  }

  private void checkIfEntityIsNotAggregateChild(E entity) {
    if (entity instanceof AggregateChildDomainEntity<?> childDomainEntity) {
      throw new OptimisticLockException(
          entityPath.getType().getCanonicalName()
              + " is AggregateChild, any modifications should be done via its aggregate Root: "
              + childDomainEntity.getParent().getClass().getCanonicalName());
    }
  }

  protected <T> T checkExistent(T t, Dto... params) {
    StringBuilder paramsString = new StringBuilder();
    for (Dto dto : params) {
      paramsString.append(" ");
      paramsString.append(dto);
    }

    return Objects.requireNonNull(
        t,
        "No result for " + entityPath.getType().getCanonicalName() + " and params:" + paramsString);
  }
}
