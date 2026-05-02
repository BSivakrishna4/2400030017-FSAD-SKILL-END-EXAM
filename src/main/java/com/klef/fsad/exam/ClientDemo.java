package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // I. Insert a new record
        session.beginTransaction();

        Project p = new Project();
        p.setName("CLOUD Project");
        p.setDescription("Devops model Development");
        p.setDate(new Date());
        p.setStatus("Completed");

        session.save(p);

        session.getTransaction().commit();

        int insertedId = p.getId();
        System.out.println("Record Inserted Successfully. ID: " + insertedId);

        // II. View the record based on ID
        Project proj = session.get(Project.class, insertedId);

        if (proj != null) {
            System.out.println("---- Project Details ----");
            System.out.println("ID          : " + proj.getId());
            System.out.println("Name        : " + proj.getName());
            System.out.println("Description : " + proj.getDescription());
            System.out.println("Date        : " + proj.getDate());
            System.out.println("Status      : " + proj.getStatus());
        } else {
            System.out.println("No record found for ID: " + insertedId);
        }

        session.close();
        sf.close();
    }
}