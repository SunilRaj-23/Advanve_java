package com.jspiders;
import com.jspiders.ems.Movie;
import com.jspiders.ems.Users;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {
        //load configuration
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = config.buildSessionFactory();
        System.out.println("sessionFactory created..");

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");

        //logics FROM Entity ref WHERE ref.dataMember = value;
        String selectMovieByTitle_HQL = "FROM Movie m WHERE m.status = 'NOT_AVAILABLE'";
 //..................for one member....................
//        Query<Movie> query = session.createQuery(selectMovieByTitle_HQL, Movie.class);
//        Movie movie = query.uniqueResult();
//        System.out.println(movie);
        //..................for multiple members....................
        Query<Movie> query = session.createQuery(selectMovieByTitle_HQL, Movie.class);
        List<Movie> movies = query.getResultList();
        for (Movie movie : movies) {
            System.out.println(movie);
        }

        //close session
        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");
    }
}
