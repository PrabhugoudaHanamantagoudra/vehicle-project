package com.mvc.vehcile.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.vehcile.Service.VehcileService;
import com.mvc.vehcile.entity.Vehcile;

@Controller
public class VehcileController {
	@Autowired
	private VehcileService service;
	
	@RequestMapping(value="/add-vehcile", method = RequestMethod.POST)
	public ModelAndView addvehcile(Vehcile vehcile) {
		
		return service.addvehcile(vehcile);
		
	}
	
	@RequestMapping(value="/dislay-all-Vehciles", method = RequestMethod.GET)
	public ModelAndView findAllVehcile() {
		return service.findAllVehcile();
		
	}
	
	@RequestMapping(value="/find-bt-id", method = RequestMethod.GET)
	public ModelAndView findById(int vehcile) {
		return findById(vehcile);
		
	}
	
	@RequestMapping(value="/update-by-id", method = RequestMethod.POST)
	public ModelAndView updateById(Vehcile vehcile) {
		return service.updateById(vehcile);
		
	}
	
	@RequestMapping(value="/delete-by-id", method = RequestMethod.GET)
	public ModelAndView deleteById(int vehcileId) {
		return service.deleteById(vehcileId);
	}
		
	
	}
