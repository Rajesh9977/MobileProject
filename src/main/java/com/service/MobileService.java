package com.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.Dao.MobileDao;
import com.controller.Employee;
import com.entity.MobileEntity;


@Service
public class MobileService {
	@Autowired
	private MobileDao md;
	
	public String postAll(List<MobileEntity> mobiles) {
		return md.postAll(mobiles);
	}
	
	public List<MobileEntity> get(){
		return md.get();
	}

	public MobileEntity getmobyid(int id) {
        return md.getmobyid(id);
    }

	public String getUpdate(MobileEntity mobiles, int b) {
		// TODO Auto-generated method stub
		return md.getUpdate(mobiles, b);
	}

	public String getDelete(int c) {
		// TODO Auto-generated method stub
		return md.getDelete(c);
	}

	public String Updatefield(MobileEntity m, int d) {
		// TODO Auto-generated method stub
		return md.Updatefield(m,d);
	}

	public Integer getMax() {
		List<MobileEntity> a = md.get();
		// TODO Auto-generated method stub
		return a.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
	}

	public MobileEntity getB(MobileEntity e) {
		List<MobileEntity> s = md.get();
		// TODO Auto-generated method stub
		return s.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}

	public List<String> getNames() {
		List<MobileEntity> p = md.get();
	
		// TODO Auto-generated method stub
		return p.stream().map(MobileEntity::getBrand).collect(Collectors.toList());
	}

	public List<Integer> getPrices() {
		List<MobileEntity> r = md.get();
		return r.stream().map(MobileEntity::getPrice).sorted().collect(Collectors.toList());
		}

	public List<MobileEntity> getTop() {
		List<MobileEntity> q = md.get();
		// TODO Auto-generated method stub
		return q.stream().sorted(Comparator.comparing(MobileEntity::getPrice).reversed()).limit(2).collect(Collectors.toList());
	}

	public List<String> getDistictName() {
		List<MobileEntity> t = md.get();
		// TODO Auto-generated method stub
		
		return t.stream().map(MobileEntity::getBrand).distinct().collect(Collectors.toList());
	}
	
}




