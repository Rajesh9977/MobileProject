package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.MobileEntity;

public interface MobileRepository extends JpaRepository <MobileEntity, Integer>{
	
	
}
