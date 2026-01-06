package com.sbms.service;

import java.util.ArrayList;
import java.util.List;

import com.sbms.model.User;

public class UserService {
	 private List<User> users = new ArrayList<>();
	 
    public UserService() {
    	 users.add(new User(1, "admin", "admin123", "ADMIN"));
         users.add(new User(2, "staff", "staff123", "STAFF"));
    }
     
     public User login(String username, String password) {
    	 for(User u : users) {
    		 if(u.getUsername().equals(username) && u.getPassword().equals(password)) {
    			 return u;
    		 }
    	 }
    	 return null;
     }
}
