import config.FactoryConfiguration;
import entity.Customer;
import entity.FullName;
import entity.oneToMany.Order;
import entity.oneToMany.User;
import entity.oneToOne.Client;
import entity.oneToOne.Passport;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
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
//
//        Transaction transaction = session.beginTransaction();
//
//        User user = new User();
//        user.setName("Jhon");
//
//        Order order1 = new Order();
//        order1.setOrderDate(Date.valueOf(LocalDate.now()));
//        order1.setUser(user);
//
//        Order order2 = new Order();
//        order2.setOrderDate(Date.valueOf(LocalDate.now()));
//        order2.setUser(user);
//
//        List<Order> ordersList = new ArrayList<>();
//        ordersList.add(order1);
//        ordersList.add(order2);
//
//        user.setOrders(ordersList);
//
//        session.persist(user);
//        transaction.commit();


//          one to one
//        // first save passport after save client
//        // or
//        Transaction transaction = session.beginTransaction();
//
//        Client client = new Client();
//        client.setName("John");
//
//        Passport passport = new Passport();
//        passport.setPassportNumber("234565432");
//
//        client.setPassport(passport);
//
//        session.persist(client);
//        transaction.commit();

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
