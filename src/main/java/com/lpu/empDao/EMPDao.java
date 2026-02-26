package com.lpu.empDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.lpu.entity.EMP;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

@Component
public class EMPDao {

	@Autowired
	private EntityManagerFactory emf;
	

	public EMP saveEmp(EMP emp) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		em.persist(emp);
		et.commit();

		return emp;

	}


	public List<EMP> findAllEmp() {

        EntityManager em = emf.createEntityManager();

        Query q = em.createQuery("select e from EMP e");
        List<EMP> empList = q.getResultList();

        em.close();

        return empList; 
	}
	public void deleteEmp(int id) {
		EntityManager em= emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		EMP emp = em.find(EMP.class, id);
		em.remove(emp);
		et.commit();
	}
	
	
	public EMP findById(int id) {

        EntityManager em = emf.createEntityManager();
        EMP emp = em.find(EMP.class, id);
        em.close();

        return emp;
    }
	
	public void mergeEmp(EMP emp) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.merge(emp);
		et.commit();
		
		
	}
}


