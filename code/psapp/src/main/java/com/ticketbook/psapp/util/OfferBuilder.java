package com.ticketbook.psapp.util;

public interface OfferBuilder {
	
	OfferBuilder withMovie(String movie);
	OfferBuilder withCity(String city);
	OfferBuilder withTicketId(Long ticketId);
	OfferBuilder withShowId(Long showId);
	OfferBuilder withShowStart(String showStart);
	int build();

}
