package com.hexaware.HotelBooking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.HotelOwner;

public interface HotelOwnerRepository extends JpaRepository<HotelOwner, Long> 
{
	
	
}