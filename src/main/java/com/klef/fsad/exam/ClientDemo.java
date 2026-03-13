
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Hospital.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {

            // Insert Record
            Hospital h = new Hospital("Apollo Hospital", "Multi Specialty", new Date(), "Active");

            session.beginTransaction();
            session.save(h);
            session.getTransaction().commit();

            int generatedId = h.getId();
            System.out.println("Inserted Hospital ID: " + generatedId);

            // View Record by ID
            session.beginTransaction();
            Hospital hospital = session.get(Hospital.class, generatedId);
            System.out.println("Hospital Name: " + hospital.getName());
            System.out.println("Description: " + hospital.getDescription());
            System.out.println("Status: " + hospital.getStatus());
            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}
