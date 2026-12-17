package com.naresh.TouristManagementAPI.service;

import java.util.List;

import com.naresh.TouristManagementAPI.exception.TouristNotFoundException;
import com.naresh.TouristManagementAPI.model.Tourist;

public interface ITouristService {
	
	String registerTourist(Tourist tourist);
	Tourist fetchTouristById(Integer id) throws TouristNotFoundException;
	List<Tourist> fetchAllTouristInfo();
	String updateTouristInfo(Tourist tourist)throws TouristNotFoundException;
	String updateTouristInfoById(Integer id,Double budget)throws TouristNotFoundException;
	String deleteTouristInfoById(Integer id)throws TouristNotFoundException;
}
