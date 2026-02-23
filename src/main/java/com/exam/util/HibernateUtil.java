package com.exam.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        try {
            factory = new Configuration()
                    .configure("hibernate.cfg2.xml")
                    .buildSessionFactory();

            System.out.println("✅ Hibernate SessionFactory Created Successfully");

        } catch (Exception e) {
            System.out.println("❌ Hibernate SessionFactory Creation Failed");
            e.printStackTrace();
        }
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}