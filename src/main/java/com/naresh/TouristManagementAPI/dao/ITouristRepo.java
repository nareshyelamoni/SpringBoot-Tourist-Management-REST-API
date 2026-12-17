package com.naresh.TouristManagementAPI.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.naresh.TouristManagementAPI.model.Tourist;
@Repository
public interface ITouristRepo extends JpaRepository<Tourist, Integer> {

}
