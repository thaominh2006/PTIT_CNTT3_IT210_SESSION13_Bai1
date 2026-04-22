package ra.edu.session13_bai1.config;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class HibernateConfig {
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        // package chứa entity
        sessionFactory.setPackagesToScan("com.example.entity");
        Properties props = new Properties();
        // bắt buộc: xác định loại database
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // tự động tạo/cập nhật bảng từ entity
        props.put("hibernate.hbm2ddl.auto", "update");

        // in SQL ra console để debug
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        sessionFactory.setHibernateProperties(props);
        return sessionFactory;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        return new HibernateTransactionManager(sessionFactory);
    }
}
