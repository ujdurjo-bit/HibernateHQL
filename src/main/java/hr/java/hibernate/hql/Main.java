package hr.java.hibernate.hql;

import hr.java.hibernate.hql.model.Product;
import hr.java.hibernate.hql.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Insert product using HQL
        insertProduct("Laptop", 1200);
        insertProduct("Smartphone", 800);
        insertProduct("Smartphone", 300);

        // Select products using HQL
        selectProducts();

        // Update product using HQL
        updateProductPrice("Laptop", 1300);

        // Select products again to see the update
        selectProducts();

        // Delete product using HQL
        deleteProduct("Laptop");

        // Select products again to see the deletion
        selectProducts();

        HibernateUtil.shutdown();
    }

    public static void insertProduct(String name, double price) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Product product = new Product(name, price);
            session.save(product);
            transaction.commit();
        }
    }

    public static void selectProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Product> products = session.createQuery("FROM Product", Product.class).list();
//            List<Product> products = session.createQuery("SELECT DISTINCT p FROM Product p", Product.class).list();
            List<String> products1 = session.createQuery("SELECT DISTINCT p.name FROM Product p", String.class).list();
            System.out.println("Products in database:");
            for (Product product : products) {
                System.out.println(" - " + product.getName() + ": $" + product.getPrice());
            }
            System.out.println("Product names in database:");
            for (String product : products1) {
                System.out.println(" - " + product );
            }
        }
    }

    public static void updateProductPrice(String name, double newPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            String hql = "UPDATE Product SET price = :newPrice WHERE name = :name";
            session.createQuery(hql)
                    .setParameter("newPrice", newPrice)
                    .setParameter("name", name)
                    .executeUpdate();
            transaction.commit();
        }
    }

    public static void deleteProduct(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            String hql = "DELETE FROM Product WHERE name = :name";
            session.createQuery(hql)
                    .setParameter("name", name)
                    .executeUpdate();
            transaction.commit();
        }
    }
}
