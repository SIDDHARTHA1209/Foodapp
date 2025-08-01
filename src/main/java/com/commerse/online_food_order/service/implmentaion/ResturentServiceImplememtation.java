package com.commerse.online_food_order.service.implmentaion;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.commerse.online_food_order.entity.Restaurant;
import com.commerse.online_food_order.repository.RestaurantRepo;
import com.commerse.online_food_order.service.RestruntService;

@Service
public class ResturentServiceImplememtation implements RestruntService{
	
	@Autowired
	private RestaurantRepo restrauntRepo;

	@Override
	public Restaurant createRestaurant(Restaurant resturent) {
		return restrauntRepo.save(resturent);
	}

	@Override
	public Restaurant getById(Integer id) {
		Optional<Restaurant> optional = restrauntRepo.findById(id);
		if(optional.isPresent()) {
			return optional.get();
		}
		else {
			throw new NoSuchElementException("Resturent with ID : "+id+" not found");
		}	
//		return restrauntRepo.findById(id).orElseThrow(()->new NoSuchElementException("Resturent with ID : "+id+" not found") );
	}

	@Override
	public List<Restaurant> getAllRestraunt() {
		return restrauntRepo.findAll();
	}
	
}
