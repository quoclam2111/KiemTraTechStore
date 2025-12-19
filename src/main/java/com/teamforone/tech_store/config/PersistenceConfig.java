package com.teamforone.tech_store.config;

import org. springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework. context.annotation.Bean;
import org.springframework.context.annotation. Configuration;
import org.springframework. context.annotation.Primary;
import org.springframework.data.jpa. repository.config.EnableJpaRepositories;
import org.springframework. orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.teamforone.tech_store.repository",
        entityManagerFactoryRef = "jpaSharedEM_entityManagerFactory",
        transactionManagerRef = "jpaTransactionManager"
)
public class PersistenceConfig {

    @Primary
    @Bean(name = "jpaSharedEM_entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean jpaSharedEM_entityManagerFactory(
            EntityManagerFactoryBuilder builder,
            DataSource dataSource) {

        return builder
                .dataSource(dataSource)
                .packages("com.teamforone.tech_store.model")  // ← Thay bằng package chứa Entity của bạn
                .persistenceUnit("default")
                .build();
    }

    @Primary
    @Bean(name = "jpaTransactionManager")
    public PlatformTransactionManager jpaTransactionManager(
            @Qualifier("jpaSharedEM_entityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}