package sesson13_bai4.ptit_cntt1_it210_session13_bai4.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import sesson13_bai4.ptit_cntt1_it210_session13_bai4.model.Medicine;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MedicineService {

    private final SessionFactory sessionFactory;

    public List<Medicine> findAll(){
        Session session = sessionFactory.getCurrentSession();

        return session.createQuery("from Medicine", Medicine.class).list();
    }


    // truyền tham số an toàn bằng :paramName
    public List<Medicine> findExpiredMedicines(Session session, LocalDate today) {
        String hql = "FROM Medicine m WHERE m.expiryDate < :today";
        return session.createQuery(hql, Medicine.class)
                .setParameter("today", today).getResultList();
    }
}
