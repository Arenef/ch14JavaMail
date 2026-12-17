package dao;

import dto.User;
import jakarta.persistence.*;
import util.DBUtil;

public class UserDB {
    public static int insert(User user){
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try{
            trans.begin();
            em.persist(user);
            trans.commit();
            return 1;
        }
        catch(Exception e) {
            System.out.println(e);
            trans.rollback();
            return 0;
        }
        finally {
            em.close();
        }
    }

    public static boolean existEmail(String email) {
        User u = selectUser(email);
        return u != null;
    }

    public static int update(User user) {

        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        String qString = "UPDATE User u SET u.firstName = :firstName" + ", u.lastName = :lastName" +
                " WHERE u.email = :email";

        Query q = em.createQuery(qString);
        q.setParameter("email", user.getEmail());
        q.setParameter("firstName", user.getFirstName());
        q.setParameter("lastName", user.getFirstName());
        int count = 0;
        try {
            trans.begin();
            count = q.executeUpdate();
            trans.commit();
            return count;
        }
        catch(Exception e) {
            System.out.println(e);
            trans.rollback();
            return count;
        }
        finally {
            em.close();
        }
    }

    public static int delete(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        String qString = "DELETE FROM User u WHERE u.email = :email";
        Query q = em.createQuery(qString);
        q.setParameter("email", user.getEmail());
        int count = 0;
        try {
            trans.begin();
            count = q.executeUpdate();
            return count;
        }
        catch (Exception e) {
            System.out.println(e);
            return count;
        }
        finally {
            em.close();
        }
    }

    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();

        String qString = "SELECT u FROM User u" + " WHERE u.email = :email";
        TypedQuery<User> q = em.createQuery(qString, User.class);
        q.setParameter("email", email);
        User user = null;
        try {
            user = q.getSingleResult();
            return user;
        }
        catch (NoResultException e) {
            return null;
        }
        finally {
            em.close();
        }
    }
}

