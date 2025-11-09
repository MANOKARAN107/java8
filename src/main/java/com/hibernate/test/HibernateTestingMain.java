package com.hibernate.test;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * HibernateTestingMain.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.hibernate.test
 * @created Aug 01, 2024
 */

public class HibernateTestingMain {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            /* Save or update */
            Student student = new Student();
            student.setId(3);
            student.setName("Karunakaran");
            student.setAge(26);
            session.saveOrUpdate(student);
            transaction.commit();

            /* Getting the data*/
//            Student student = session.get(Student.class, 1);
//            System.out.println(student);

            /* Updating the object*/
//            Student student1 = session.get(Student.class, 1);
//            student.setAge(26);
//            session.update(student1);
//            transaction.commit();

            /*Deleting the object*/
//            Student student2 = session.get(Student.class, 2);
//            session.delete(student2);
//            transaction.commit();

            /* HQL */
//            String hql = "FROM Student WHERE age > 20";
//            Query query = session.createQuery(hql);
//            List<Student> students = query.list();
//            for (Student student1 : students) {
//                System.out.println(student1);
//            }

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }

        HibernateUtil.shutdown();
    }
}
