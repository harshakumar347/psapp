package com.ticketbook.psapp.util;

import java.time.OffsetTime;

import com.ticketbook.psapp.model.Show;

public class OffersServiceUtil {
	
	

	public static Long calculatePrice(Long showId, Show show) {
		// TODO Auto-generated method stub
		if(showId == null || show == null) {
			throw new IllegalArgumentException("Show ID and Seat ID cannot be null");
		}if(showId == 3) return show.getPrice()- (show.getPrice() * 50 / 100);
		else if(show.getShowStart().isAfter(OffsetTime.parse("12:00")) && show.getShowStart().isBefore(OffsetTime.parse("18:00")))
			return show.getPrice() - (show.getPrice() * 20 / 100);
		else return show.getPrice();
	}
	
	
	

}
