package com.mvc.vehcile.Service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.vehcile.entity.Vehcile;
import com.mvc.vehcile.respository.Respository;

@Service
public class VehcileService {
	
	@Autowired
	private Respository repository;
	
	Scanner sc = new Scanner(System.in);
	
	public ModelAndView addvehcile(Vehcile vehcile) {
		repository.saveVehcile(vehcile);
		
		ModelAndView mav = new ModelAndView();
		mav.setViewName("index.jsp");
		return mav;
		
	}

	public ModelAndView findAllVehcile() {
		//Resolving request
		List<Vehcile> vehciles = repository.findAll();
		
//		Generating response
		ModelAndView mav = new ModelAndView();
		mav.setViewName("displayAllVehcile.jsp");
		mav.addObject("vehcileList",vehciles);
		return mav;
	}
	
		

	public ModelAndView updateById(Vehcile vehcile) {
		Vehcile existingvehcile = repository.findById(vehcile.getId());
		if(existingvehcile != null) {
		existingvehcile.setModel(vehcile.getModel());
		existingvehcile.setBrand(vehcile.getBrand());
		existingvehcile.setType(vehcile.getType());
		existingvehcile.setPrice(vehcile.getPrice());
		existingvehcile.setColor(vehcile.getColor());
		
		repository.update(existingvehcile);		
		}
		 ModelAndView mav = new ModelAndView("update.jsp");
		 mav.addObject("vehcileList",existingvehcile);
		 return mav;
				 }

	public ModelAndView deleteById(int vehcileId) {
		repository.deleteVehcile(vehcileId);
		ModelAndView mav = new ModelAndView("displayAllVehcile.jsp");
		mav.addObject("VehcileList", repository.findAll());
		return mav;
	}

	
	
}
