package com.jspiders;

import com.jspiders.ems.Movie;
import com.jspiders.ems.MovieStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static   SessionFactory factory =null;
    static{
        System.out.println("program Starts");
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        factory=cfg.buildSessionFactory();

    }
    public static void addMovie(){
Session session=factory.openSession();
 Transaction transaction=session.beginTransaction();
Movie movie=new Movie();
movie.setTitle("Peddi");
movie.setLanguage("telugu");
movie.setDuration(130);
movie.setCertification("A");
movie.setStatus(MovieStatus.AVALIABLE);
movie.setCreatedAt(LocalDate.now());
movie.setCreatedBy(123l);

try{
    session.persist(movie);
    transaction.commit();
} catch (Exception e) {
    e.printStackTrace();
    transaction.rollback();
}
session.close();
    }
    public static void updateMovie(){
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        Movie movie=session.find(Movie.class,1);
        movie.setDuration(150);
        movie.setStatus(MovieStatus.NOT_AVAILABLE);
        movie.setCreatedBy(1550l);

        try{
            session.merge(movie);
            transaction.commit();

        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
        }
   session.close();
    }
    public static void getMovie(){
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        Movie movie=session.find(Movie.class,1);
        transaction.commit();
        System.out.println("movie found");
        System.out.println(movie);
        session.close();
    }

    public static void main(String[] args) {
    System.out.println("program Starts");
//addMovie();
       // updateMovie();
        getMovie();
    System.out.println("program ends");

}
}
