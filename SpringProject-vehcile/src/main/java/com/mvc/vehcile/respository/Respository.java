package com.mvc.vehcile.respository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.vehcile.entity.Vehcile;
@Repository
public class Respository {

	@Autowired
	private EntityManagerFactory emf;

	public void saveVehcile(Vehcile vehcile) {;
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(vehcile);
		et.commit();
		em.close();
		
	}

	public List<Vehcile> findAll() {
		EntityManager em = emf.createEntityManager();
		Query query = em.createQuery("FROM Vehcile");
		List<Vehcile> vehciles = query.getResultList();
		em.close();
		return vehciles;
	}

	public Vehcile  findById(int id) {
		EntityManager em = emf.createEntityManager();
		Vehcile vehciles = em.find(Vehcile.class, id) ;
		em.close();
		return vehciles;
	}

	
	public void update(Vehcile vehcile) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.merge(vehcile);
		et.commit();
		em.close();
	}

	public void deleteVehcile(int vehcileId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		 Vehcile vehcile = em.find(Vehcile.class, vehcileId);
		 if(vehcile != null) {
			 em.remove(vehcile);
		 }
		 et.commit();
		 em.close();
	}

	

	

}
