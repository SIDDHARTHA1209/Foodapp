package com.commerse.online_food_order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerse.online_food_order.dto.ResponseStructure;
import com.commerse.online_food_order.entity.Restaurant;
import com.commerse.online_food_order.service.RestruntService;

@RestController
@RequestMapping("/restarunt/api")
public class RestaurantController {
	
	@Autowired
	private RestruntService restaruntService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Restaurant>> createRestrunt(@RequestBody Restaurant restrunt){
		Restaurant savedRestarunt = restaruntService.createRestaurant(restrunt);
		ResponseStructure apiResponse = new ResponseStructure<>();
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		apiResponse.setMessage("Restarunt created sucessfully");
		apiResponse.setData(savedRestarunt);
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>> getById(@PathVariable Integer id){
		Restaurant responce = restaruntService.getById(id);
		ResponseStructure apiResponse = new ResponseStructure<>();
		apiResponse.setStatusCode(HttpStatus.OK.value());
		apiResponse.setMessage("Restarunt created found");
		apiResponse.setData(responce);	
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);	
	}
	
	@GetMapping("/getall")
	public ResponseEntity<ResponseStructure<List<Restaurant>>> findAllRestraunt(){
		List<Restaurant> responce = restaruntService.getAllRestraunt();
		ResponseStructure<List<Restaurant>> structure = new ResponseStructure<>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setData(responce);
		structure.setMessage("All resturant found sucessfully");
		return new ResponseEntity<>(structure,HttpStatus.OK) ;
	}
	
}
