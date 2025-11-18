package com.troyandev.retail.test.infra;

import static org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace.NONE;
import static org.springframework.context.annotation.FilterType.ANNOTATION;
import static org.springframework.test.context.jdbc.SqlMergeMode.MergeMode.MERGE;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.stereotype.Repository;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlMergeMode;

import com.troyandev.retail.config.SecurityConfig;
import com.troyandev.retail.config.UserSecurityConfig;
import com.troyandev.retail.test.config.AbstractTestContainerTest;
import com.troyandev.retail.test.config.DataJpaTestAuditConfiguration;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = ANNOTATION, classes = Repository.class))

@Import({ DataJpaTestAuditConfiguration.class })

@AutoConfigureTestDatabase(replace = NONE)

@Sql("/com/troyandev/retail/test/clear-all-tables.sql")
@SqlMergeMode(MERGE)

@EnableAutoConfiguration(exclude = { SecurityConfig.class, UserSecurityConfig.class })
public abstract class AbstractInfraTest extends AbstractTestContainerTest {
}
