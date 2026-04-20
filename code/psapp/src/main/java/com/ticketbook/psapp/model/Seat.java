package com.ticketbook.psapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "seat_number")
    private String seatNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "screen_number", referencedColumnName = "id")
    private Screen screen;

    public Seat() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public Screen getScreen() { return screen; }
    public void setScreen(Screen screen) { this.screen = screen; }
    
    @Override
    public boolean equals(Object o) {	
    			if (this == o) return true;	
				if (o == null || getClass() != o.getClass()) return false;		
				Seat seat = (Seat) o;
					return id != null ? id.equals(seat.id) : seat.id == null;
    }
    
    @Override
    	public int hashCode() {	
			return id != null ? id.hashCode() : 0;
		}
}

