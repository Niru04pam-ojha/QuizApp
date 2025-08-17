package com.Nirupam.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Nirupam.util.UserData;

public interface UserDataDao extends JpaRepository<UserData,Integer>{
	
	public UserData findByUsername(String username);

}
