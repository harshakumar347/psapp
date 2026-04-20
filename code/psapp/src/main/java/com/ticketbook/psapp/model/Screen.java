package com.ticketbook.psapp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "screens")
public class Screen {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "screen_number")
    private Long screenNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "building", referencedColumnName = "id")
    private Building building;

    @ManyToOne
    @JoinColumn(name = "theater_partner", referencedColumnName = "id")
    private TheatrePartner theatrePartner;

    @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Seat> seets = new ArrayList<>();

    @OneToMany(mappedBy = "screen")
    private List<Show> shows = new ArrayList<>();

    public Screen() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Long getScreenNumber() { return screenNumber; }
    public void setScreenNumber(Long screenNumber) { this.screenNumber = screenNumber; }

    public Building getBuilding() { return building; }
    public void setBuilding(Building building) { this.building = building; }

    public TheatrePartner getTheatrePartner() { return theatrePartner; }
    public void setTheatrePartner(TheatrePartner theatrePartner) { this.theatrePartner = theatrePartner; }

    public List<Seat> getSeets() { return seets; }
    public void setSeets(List<Seat> seets) { this.seets = seets; }

    public List<Show> getShows() { return shows; }
    public void setShows(List<Show> shows) { this.shows = shows; }
    
    @Override
    public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		Screen screen = (Screen) o;

		return id != null ? id.equals(screen.id) : screen.id == null;
	}
    
    @Override
    	public int hashCode() {	
    			return id != null ? id.hashCode() : 0;
    			
    }
}