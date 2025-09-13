package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Repository.MobileRepository;
import com.entity.MobileEntity;
@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;
	public String postAll(List<MobileEntity> mobiles) {
		mr.saveAll(mobiles);
		return "saved Successfully";
	}
	
	public List<MobileEntity> get(){
		return mr.findAll();
	}

	public MobileEntity getmobyid(int a) {
		// TODO Auto-generated method stub
		return mr.findById(a).orElse(null);
	}

	public String getUpdate(MobileEntity mobiles, int b) {
		MobileEntity m = mr.findById(b).get();
		m.setBrand(mobiles.getBrand());
		m.setPrice(mobiles.getPrice());
		m.setColor(mobiles.getColor());
		m.setWarranty(mobiles.getWarranty());
		mr.save(m);
		// TODO Auto-generated method stub
		return "update Succesfully";
	}

	public String getDelete(int c) {
		mr.deleteById(c);		
		// TODO Auto-generated method stub
		return "Delete Succesfully";
	}

	public String Updatefield(MobileEntity m, int d) {
		MobileEntity  e = mr.findById(d).get();
		e.setBrand(m.getBrand());
		mr.save(e);
		
		// TODO Auto-generated method stub
		return "patch succesfully";
	}
	
	
	
	
	
	

	

}
