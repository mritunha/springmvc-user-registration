package springmvc.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import springmvc.model.User;

@Repository
public class UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public Integer saveUser(User user) {

        Session session = sessionFactory.getCurrentSession();
        session.persist(user);

        return user.getId();   // Change if your ID getter has another name
    }
}