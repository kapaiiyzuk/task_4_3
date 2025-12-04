package org.example.repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.example.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    @PersistenceContext
    private EntityManager em;

    public List<User> findAll() {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    public User findById(Long id) {
        return em.find(User.class, id);
    }

    public void save(User user) {
        if(user.getId() == null) {
            em.persist(user);
        } else {
            em.merge(user);
        }
    }

    public void delete(Long id) {
        User u = em.find(User.class, id);
        if(u != null) {
            em.remove(u);
        }
    }

}
