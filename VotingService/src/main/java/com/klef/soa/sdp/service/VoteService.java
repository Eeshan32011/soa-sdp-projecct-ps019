package com.klef.soa.sdp.service;


import java.util.List;

import com.klef.soa.sdp.entity.Voter;



public interface VoteService {
	
	//Saving User
	Voter saveVoter(Voter user);//
	
	//Find User By Id
	 Voter getById(Long id);//
	 
	 //Get all users
	 List<Voter> getAll();//
	 
	 //Update User
	 Voter updateUser(Voter v);
	
	 //Delete User
	 String deleteUser(Long id);//
	 
	 
	 
}	
