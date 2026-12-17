package com.naresh.TouristManagementAPI.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.naresh.TouristManagementAPI.exception.TouristNotFoundException;
import com.naresh.TouristManagementAPI.model.Tourist;
import com.naresh.TouristManagementAPI.service.ITouristService;

@RestController
public class TouristRestApi {
	@Autowired
	private ITouristService service;
	
	@PostMapping("/regTourist")
	public ResponseEntity<String> registerTourist(@RequestBody Tourist tourist) {
		String res=service.registerTourist(tourist);
		return new ResponseEntity<String>(res,HttpStatus.CREATED);
	}
	
	@GetMapping("/getTourist/{id}")
	public ResponseEntity<?> getTourist(@PathVariable("id") Integer id) {
		try {
			Tourist tourist=service.fetchTouristById(id);
			return new ResponseEntity<Tourist>(tourist,HttpStatus.OK);
		}catch (TouristNotFoundException e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	@GetMapping("/getAllTourist")
	public ResponseEntity<?> getAllTouristsInfo() {
		try {
			 List<Tourist> tourist = service.fetchAllTouristInfo();
			return new ResponseEntity<List<Tourist>>(tourist,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	@PutMapping("/updateTourist")
	public ResponseEntity<String> updateTouristMaxInfo(@RequestBody Tourist tourist) {
		try {
			 String res = service.updateTouristInfo(tourist);
			return new ResponseEntity<String>(res,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	@PatchMapping("/updateTourists/{id}/{budget}")
	public ResponseEntity<String> updateTouristSomeInfoById(@PathVariable("id") Integer id,@PathVariable("budget") Double budget) {
		try {
			 String res = service.updateTouristInfoById(id, budget);
			return new ResponseEntity<String>(res,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
	@DeleteMapping("/deleteTourists/{id}")
	public ResponseEntity<String> deleteTouristsInfoById(@PathVariable("id") Integer id) {
		try {
			 String res = service.deleteTouristInfoById(id);
			return new ResponseEntity<String>(res,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
}
