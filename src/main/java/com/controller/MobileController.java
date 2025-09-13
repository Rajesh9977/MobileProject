package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.MobileEntity;

import com.service.MobileService;

import java.util.*;
import java.util.stream.Collectors;


@RestController //handles all responce and request
@RequestMapping(value = "/mobile/api")
public class MobileController {
	@Autowired
	MobileService ms;
	
	@PostMapping(value = "/postvalue")
	public String postAll(@RequestBody List<MobileEntity> mobiles) {
		return ms.postAll(mobiles);
		
	}
	
	@GetMapping("/getall")
	public List<MobileEntity> get(){
		return ms.get();
		
	}
	
	@GetMapping("/getbyid/{a}")
	public MobileEntity getmobyid(@PathVariable int a) {
		return ms.getmobyid(a);
	}
	
	@PutMapping("/update/{b}")
	public String getUpdate(@RequestBody MobileEntity mobiles, @PathVariable int b){
		return ms.getUpdate(mobiles, b);
	} 
	
	@DeleteMapping("/delete/{c}")
	public String getDelete(@PathVariable int c) {
		return ms.getDelete(c);
	}
	
	@PatchMapping("/updateanyone/{d}")
	public String Updatefield(@RequestBody MobileEntity m, @PathVariable int d) {
		return ms.Updatefield(m, d);
	}
	
	@GetMapping("/getMax")
	public Integer getMax() {
		return ms.getMax();
	}
	
	@GetMapping("/maxobj")
	public MobileEntity getB(@RequestBody MobileEntity e) {
		return ms.getB(e);
	}
	
	@GetMapping("/getName")
	public List<String> getNames() {
		return ms.getNames();
	}
	
	@GetMapping("/sortByPrice")
	public List<Integer> getPrices(){
		return ms.getPrices();
	}
	
	@GetMapping("/top2")
	public List<MobileEntity> getTop(){
		return ms.getTop();
		}
	
	@GetMapping("Distict")
	public List<String> getDistictName(){
		return ms.getDistictName();
	}

}


