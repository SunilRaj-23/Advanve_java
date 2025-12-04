package com.jspiders;

import com.jspiders.ems.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Scanner;

public class HQLDemo2 {
    public static void main(String[] args) {
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = config.buildSessionFactory();
        System.out.println("sessionFactory created..");

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");
        Scanner  sc = new Scanner(System.in);
        String selectMovieByStatus_HQL2 = "FROM Movie m WHERE m.status = :status";
        Query < Movie> query2 = session.createQuery(selectMovieByStatus_HQL2,Movie.class);
        query2.setParameter("status", "NOT_AVAILABLE");


    }
}
