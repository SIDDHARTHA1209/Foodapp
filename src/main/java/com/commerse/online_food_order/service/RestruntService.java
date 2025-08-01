package com.commerse.online_food_order.service;

import java.util.List;

import com.commerse.online_food_order.entity.Restaurant;

public interface RestruntService {
	Restaurant createRestaurant(Restaurant resturent);
	
	Restaurant getById(Integer id);
	
	List<Restaurant> getAllRestraunt();
}
