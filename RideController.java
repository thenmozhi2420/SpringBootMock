package com.Ride.RidePricingSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Ride.RidePricingSystem.Entity.RideResponse;
import com.Ride.RidePricingSystem.Service.RideService;

@RestController
@RequestMapping("/api/rides")
public class RideController {

	@Autowired
	private RideService rs;
	@GetMapping("/surge")
	public RideResponse getRides()
	{
		return rs.getSurgeRides();
	}
}
