package com.example.demo.db.configurations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
//import org.springframework.boot.autoconfigure.jdbc.DataSourceBuilder;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import javax.sql.DataSource;
import java.util.HashMap;

@Configuration
@EnableJpaRepositories(
    basePackages = "com.example.demo.db2.repository",
    entityManagerFactoryRef = "mysqlEntityManagerFactory",
    transactionManagerRef = "db2TransactionManager"
)
public class DB2DataSourceConfig {

//	Line 29 to 42 not working for data source
//    @Bean(name = "db2DataSource")
//    DataSource primaryDataSource() {
//        return DataSourceBuilder.create()
//        		.driverClassName("jdbc:mysql://localhost:3306/user")
//                .url("com.mysql.cj.jdbc.Driver")
//                .username("root")
//                .password("1234")
//                .build();
//    }
    
//    @Bean(name = "db2DataSource")
//    @ConfigurationProperties(prefix = "spring.second.datasource")
//    public DataSource secondaryDataSource() {
//        return DataSourceBuilder.create().build();
//    }
	
//    @Bean(name = "mysqlEntityManagerFactory")
//    LocalContainerEntityManagerFactoryBean mysqlEntityManagerFactory(
//            @Qualifier("db2DataSource") DataSource primaryDataSource) {
//
//        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
//        em.setDataSource(primaryDataSource);
//        em.setPackagesToScan("com.example.demo.db2.entities");
//
//        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
//        em.setJpaVendorAdapter(vendorAdapter);
//
//        HashMap<String, Object> properties = new HashMap<>();
//        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
//        em.setJpaPropertyMap(properties);
//
//        return em;
//    }
	
	@ConfigurationProperties(prefix = "spring.datasource.mysql")
	@Bean(name = "db2DataSourceProperties")
	DataSourceProperties h2DataSourceProperties() {
		return new DataSourceProperties();
	}
	
	@Bean(name = "db2DataSource")
	DataSource h2DataSource() {
		return h2DataSourceProperties().initializeDataSourceBuilder().build();
	}
	
//	@Bean(name = "db2DataSource")
//	public DataSource h2DataSource() {
//		DriverManagerDataSource dataSource = new DriverManagerDataSource();
//		dataSource.setUsername(h2DataSourceProperties().getUsername());
//		dataSource.setPassword(h2DataSourceProperties().getPassword());
//		dataSource.setUrl(h2DataSourceProperties().getUrl());
//		dataSource.setDriverClassName(h2DataSourceProperties().getDriverClassName());
//		return dataSource;
//	}
    
    @Bean//(name = "db2EntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean mysqlEntityManagerFactory(
            EntityManagerFactoryBuilder entityManagerFactoryBuilder, @Qualifier(value = "db2DataSource") DataSource dataSource) {
        return entityManagerFactoryBuilder
        		.dataSource(dataSource)
        		.packages("com.example.demo.db2.entities")
        		.build();
    }

    @Bean(name = "db2TransactionManager")
    JpaTransactionManager db2TransactionManager(
            @Qualifier("mysqlEntityManagerFactory") LocalContainerEntityManagerFactoryBean primaryEntityManagerFactory) {
//        Here we do constructor injection
    	return new JpaTransactionManager(primaryEntityManagerFactory.getObject());
    }
}

