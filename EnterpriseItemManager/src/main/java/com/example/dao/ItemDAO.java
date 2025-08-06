package com.example.dao;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.model.Item;
import com.example.util.HibernateUtil;

public class ItemDAO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nEnterprise Item CRUD");
            System.out.println("1. Add");
            System.out.println("2. View All");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Get by ID");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addItem(sc);
                case 2 -> viewAllItems();
                case 3 -> updateItem(sc);
                case 4 -> deleteItem(sc);
                case 5 -> getItemById(sc);
                case 0 -> { sc.close(); System.exit(0); }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addItem(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        Item item = new Item();
        item.setName(name);
        item.setPrice(price);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(item);
        tx.commit();
        session.close();
        System.out.println("Item added.");
    }

    private static void viewAllItems() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Item> items = session.createQuery("from Item", Item.class).list();
        for (Item i : items) {
            System.out.println(i.getId() + " " + i.getName() + " " + i.getPrice());
        }
        session.close();
    }

    private static void updateItem(Scanner sc) {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Item item = session.get(Item.class, id);
        if (item != null) {
            System.out.print("Enter new name: ");
            item.setName(sc.next());
            System.out.print("Enter new price: ");
            item.setPrice(sc.nextDouble());

            Transaction tx = session.beginTransaction();
            session.update(item);
            tx.commit();
            System.out.println("Item updated.");
        } else {
            System.out.println("Item not found.");
        }
        session.close();
    }

    private static void deleteItem(Scanner sc) {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Item item = session.get(Item.class, id);
        if (item != null) {
            Transaction tx = session.beginTransaction();
            session.delete(item);
            tx.commit();
            System.out.println("Item deleted.");
        } else {
            System.out.println("Item not found.");
        }
        session.close();
    }

    private static void getItemById(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Item item = session.get(Item.class, id);
        if (item != null) {
            System.out.println(item.getId() + " " + item.getName() + " " + item.getPrice());
        } else {
            System.out.println("Item not found.");
        }
        session.close();
    }
}
