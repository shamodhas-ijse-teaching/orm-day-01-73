package config;

import entity.Customer;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
import entity.manyToMany.Course;
import entity.manyToMany.Student;
import entity.oneToMany.Order;
import entity.oneToMany.User;
import entity.oneToOne.Client;
import entity.oneToOne.Passport;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/4/2025 11:40 AM
 * Project: hibernate-start
 * --------------------------------------------
 **/

public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    private FactoryConfiguration() {
        Configuration configuration = new Configuration().configure();
        // XML file
        // property file
//        configuration.addAnnotatedClass(Customer.class);
//        configuration.addAnnotatedClass(Client.class);
//        configuration.addAnnotatedClass(Passport.class);
//        configuration.addAnnotatedClass(User.class);
//        configuration.addAnnotatedClass(Order.class);
        configuration.addAnnotatedClass(Student.class);
        configuration.addAnnotatedClass(Course.class);

        sessionFactory = configuration.buildSessionFactory();
    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ?
                factoryConfiguration = new FactoryConfiguration() :
                factoryConfiguration;
    }

    public Session getSession() {
        return sessionFactory.openSession();
    }
}
