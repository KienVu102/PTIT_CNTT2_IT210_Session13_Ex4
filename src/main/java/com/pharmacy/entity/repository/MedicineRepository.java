package com.pharmacy.repository;

import com.pharmacy.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional(readOnly = true)
    public List<Medicine> findExpiredMedicines() {
        Session session = sessionFactory.getCurrentSession();
        // HQL truy vấn theo tên thuộc tính 'expiryDate' của Class Medicine
        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);
        query.setParameter("today", LocalDate.now());

        return query.getResultList();
    }
}