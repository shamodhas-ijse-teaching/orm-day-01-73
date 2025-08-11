import config.FactoryConfiguration;
import entity.Customer;
import entity.FullName;
import entity.oneToOne.Client;
import entity.oneToOne.Passport;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/4/2025 2:22 PM
 * Project: Hibernate-MVN
 * --------------------------------------------
 **/

public class Main {
    public static void main(String[] args) {
        Session session = FactoryConfiguration.getInstance().getSession();

        // first save passport after save client
        // or
        Transaction transaction = session.beginTransaction();

        Client client = new Client();
        client.setName("John");

        Passport passport = new Passport();
        passport.setPassportNumber("234565432");

        client.setPassport(passport);

        session.persist(client);
        transaction.commit();

//        Customer customer = new Customer();
//        customer.setName("Doe");
//
//        FullName fullName = new FullName();
//        fullName.setFirstName("shamodha");
//        fullName.setLastName("sahan");
//
//        customer.setFullName(fullName);
//
//        Transaction transaction = session.beginTransaction();
//
////        session.save(customer); // deprecated
//        session.persist(customer);
//
//        transaction.commit();
//       saveCustomer();
//       getCustomer();

//     session.merge() for update data
//        3 "Doe" to "Bob"
//        updateCustomer();
//deleteCustomer();
//                session.delete();
//        Session session = FactoryConfiguration.getInstance().getSession();
//        Query<Customer> query =
//                session.createQuery("from Customer", Customer.class);
//
//        List<Customer> customerList = query.list();
//
//        customerList.forEach(System.out::println);
    }

    private static void deleteCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, 3);

        Transaction transaction = session.beginTransaction();

//        session.delete(customer);
        session.remove(customer);

        transaction.commit();
    }

    private static void updateCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, 3);

        Transaction transaction = session.beginTransaction();

        customer.setName("Bob");

//        session.merge(customer);
        transaction.commit();
    }

    private static void getCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();
        Customer customer = session.get(Customer.class, 3);
        System.out.println(customer.toString());
    }

    private static void saveCustomer() {
        Session session = FactoryConfiguration.getInstance().getSession();

        Customer customer = new Customer();
        customer.setName("Doe");

        Transaction transaction = session.beginTransaction();

//        session.save(customer); // deprecated
        session.persist(customer);

        transaction.commit();
    }
}
