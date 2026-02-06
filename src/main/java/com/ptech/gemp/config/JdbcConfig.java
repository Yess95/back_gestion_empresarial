package com.ptech.gemp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.PostConstruct;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.DatabasePopulator;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

@Configuration
@MapperScan("com.ptech.gemp.mappers")
public class JdbcConfig {
   
   @Value("classpath:schema.sql")
   private Resource schemaScript;
   
   @Value("${spring.datasource.driverClassName}")
   private String DB_DRIVER;
   
   @Value("${spring.datasource.username}")
   private String DB_USERNAME;
   
   @Value("${spring.datasource.password}")
   private String DB_PASSWORD;
   
   @Value("${spring.datasource.url}")
   private String DB_URL;

   @Value("${spring.datasource.hikari.maximum-pool-size:10}")
   private int maximumPoolSize;

   @Value("${spring.datasource.hikari.minimum-idle:5}")
   private int minimumIdle;

   @Value("${spring.datasource.hikari.connection-timeout:30000}")
   private long connectionTimeout;

   @Value("${spring.datasource.hikari.idle-timeout:600000}")
   private long idleTimeout;

   @Value("${spring.datasource.hikari.max-lifetime:1800000}")
   private long maxLifetime;

   @Bean
   @org.springframework.context.annotation.Profile("!test") // No ejecutar en tests
   public DataSourceInitializer dataSourceInitializer(DataSource dataSource) {
      DataSourceInitializer initializer = new DataSourceInitializer();
      initializer.setDataSource(dataSource);
      initializer.setDatabasePopulator(this.databasePopulator());
      return initializer;
   }

   @Bean
   public DataSource dataSource() {
      try {
         HikariConfig config = new HikariConfig();
         config.setDriverClassName(DB_DRIVER);
         config.setJdbcUrl(DB_URL);
         config.setUsername(DB_USERNAME);
         config.setPassword(DB_PASSWORD);
         config.setMaximumPoolSize(maximumPoolSize);
         config.setMinimumIdle(minimumIdle);
         config.setConnectionTimeout(connectionTimeout);
         config.setIdleTimeout(idleTimeout);
         config.setMaxLifetime(maxLifetime);
         config.setPoolName("GempHikariPool");
         
         return new HikariDataSource(config);
      } catch (Exception e) {
         throw new RuntimeException("Error al configurar DataSource: " + e.getMessage(), e);
      }
   }

   private DatabasePopulator databasePopulator() {
      ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
      populator.addScript(this.schemaScript);
      return populator;
   }
}
