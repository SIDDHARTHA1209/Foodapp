package com.commerse.online_food_order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.commerse.online_food_order.entity.Restaurant;

public interface RestaurantRepo extends JpaRepository<Restaurant, Integer>{

}
