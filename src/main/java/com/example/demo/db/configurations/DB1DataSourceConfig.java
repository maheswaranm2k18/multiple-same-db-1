package com.example.demo.db.configurations;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
//import org.springframework.boot.autoconfigure.jdbc.DataSourceBuilder;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

@Configuration
@EnableJpaRepositories(
    basePackages = "com.example.demo.db1.repository",
    entityManagerFactoryRef = "h2EntityManagerFactory",
    transactionManagerRef = "h2TransactionManager"
)
public class DB1DataSourceConfig {

//	Line 29 to 44 not working for data source
//    @Bean(name = "db1DataSource")
//    DataSource primaryDataSource() {
//        return DataSourceBuilder.create()
//        		.driverClassName("org.h2.Driver")
//                .url("jdbc:h2:mem:testdb")
//                .username("sa")
//                .password("password")
//                .build();
//    }
    
//    @Bean(name = "db1DataSource")
//    @ConfigurationProperties(prefix = "spring.datasource")
//    public DataSource primaryDataSource() {
//        return DataSourceBuilder.create().build();
//    }
	
//    @Bean(name = "h2EntityManagerFactory")
//    LocalContainerEntityManagerFactoryBean primaryEntityManagerFactory(
//            @Qualifier("db1DataSource") DataSource primaryDataSource) {
//
//        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
//        em.setDataSource(primaryDataSource);
//        em.setPackagesToScan("com.example.demo.db1.entities");
//
//        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
//        em.setJpaVendorAdapter(vendorAdapter);
//
//        HashMap<String, Object> properties = new HashMap<>();
//        properties.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
//        em.setJpaPropertyMap(properties);
//
//        return em;
//    }
	
    //enable @ConfigurationProperties we need to add dependency in pom xml file
	@ConfigurationProperties(prefix = "spring.datasource.h2")
	@Bean(name = "db1DataSourceProperties")
	DataSourceProperties h2DataSourceProperties() {
		return new DataSourceProperties();
	}
	
	@Bean(name = "db1DataSource")
	DataSource h2DataSource() {
		return h2DataSourceProperties().initializeDataSourceBuilder().build();
	}
	
//	@Bean(name = "db1DataSource")
//	public DataSource h2DataSource() {
//		DriverManagerDataSource dataSource = new DriverManagerDataSource();
//		dataSource.setUsername(h2DataSourceProperties().getUsername());
//		dataSource.setPassword(h2DataSourceProperties().getPassword());
//		dataSource.setUrl(h2DataSourceProperties().getUrl());
//		dataSource.setDriverClassName(h2DataSourceProperties().getDriverClassName());
//		return dataSource;
//	}
	
    @Bean//(name = "db1EntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean h2EntityManagerFactory(
            EntityManagerFactoryBuilder entityManagerFactoryBuilder, @Qualifier(value = "db1DataSource") DataSource dataSource) {
        return entityManagerFactoryBuilder
        		.dataSource(dataSource)
        		.packages("com.example.demo.db1.entities")
        		.build();
    }
    
    @Bean
    public EntityManagerFactoryBuilder entityManagerFactoryBuilder() {
       return new EntityManagerFactoryBuilder(new HibernateJpaVendorAdapter(), new HashMap<>(), null);
    }

    @Bean(name = "h2TransactionManager")
    JpaTransactionManager h2TransactionManager(
            @Qualifier("h2EntityManagerFactory") LocalContainerEntityManagerFactoryBean primaryEntityManagerFactory) {
        return new JpaTransactionManager(primaryEntityManagerFactory.getObject());
    }
}

