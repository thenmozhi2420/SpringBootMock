package com.Ride.RidePricingSystem.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Ride.RidePricingSystem.Entity.Ride;
import com.Ride.RidePricingSystem.Entity.RideResponse;

@Service
public class RideService {

	List<Ride> list=Arrays.asList(
			new Ride(1,200,true,60),
			new Ride(2,150,false,40),
			new Ride(3,300,true,80));
	public RideResponse getSurgeRides()
	{
		List<Ride> filter=list.stream()
				.filter(l1->l1.getDemand()>50)
				.filter(l1->l1.isPeakTime())
				.collect(Collectors.toList());
		int totalRides=(int)filter.stream().count();
		
		List<Ride> filterProcess=filter.stream().map(l1->{
			l1.setFare(l1.getFare()*1.25);
			return l1;
		}).toList();
		
		double totalFare=filterProcess.stream()
				.mapToDouble(Ride::getFare).sum();
		
		return  new RideResponse(totalRides,totalFare,filter);
	}
	
}
