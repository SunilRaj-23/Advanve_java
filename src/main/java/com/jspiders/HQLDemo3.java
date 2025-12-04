package com.jspiders;

import com.jspiders.ems.Movie;
import com.jspiders.ems.Users;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Scanner;



public class HQLDemo3 {
    private static SessionFactory sessionFactory ;
    public static void login(){
Session session=sessionFactory.openSession();
        Scanner sc = new Scanner(System.in);
        String findBymobileAndPass_HQL2 = "FROM Users us WHERE us.mobile = :mobile AND us.password=:password" ;
        Query<Movie> query2 = session.createQuery(findBymobileAndPass_HQL2,Movie.class);

        query2.setParameter("mobile", mobile);
        Movie movie = query2.getSingleResult();
        for (Movie movies : movie) {
            System.out.println(movies);
        }


    }
    public static void main(String[] args) {
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
       ;

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");

        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");

    }
}
