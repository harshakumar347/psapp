package com.ticketbook.psapp.util;

import tools.jackson.databind.JsonNode;

public class JsonOfferBuilder implements OfferBuilder {
	 int offerPrice;
	
	JsonNode jsonNode;
	
	JsonOfferBuilder( JsonNode  jsonNode) {
		
		this.jsonNode = jsonNode;
	}

	@Override
	public OfferBuilder withMovie(String movie) {
		if(jsonNode.has("movie") && !jsonNode.get("movie").isNull() && !jsonNode.get("movie").asText().equals(movie)) {
			return  (OfferBuilder)this;
		}  else {
			throw new IllegalArgumentException("Movie field is missing in JSON");
		}
	
	}

	@Override
	public OfferBuilder withCity(String city) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OfferBuilder withTicketId(Long ticketId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OfferBuilder withShowId(Long showId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OfferBuilder withShowStart(String showStart) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int build() {
		// TODO Auto-generated method stub
		return 0;
	}

}
