package com.ticketbook.psapp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "theatre_partners")
public class TheatrePartner {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "theatrePartner")
    private List<Screen> screens = new ArrayList<>();

    public TheatrePartner() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Screen> getScreens() { return screens; }
    public void setScreens(List<Screen> screens) { this.screens = screens; }
    
    @Override
    public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		TheatrePartner that = (TheatrePartner) o;

		return id != null ? id.equals(that.id) : that.id == null;
	}
    
    @Override
	public int hashCode() {
		return id != null ? id.hashCode() : 0;
	}
}