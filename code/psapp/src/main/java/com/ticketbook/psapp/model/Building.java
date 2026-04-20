package com.ticketbook.psapp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "buildings")
public class Building {

    @Id
    private Long id;

    private String name;

    @Column(name = "site_number")
    private String siteNumber;

    private String street;
    private String area;
    private String city;
    private String pincode;

    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Screen> screens = new ArrayList<>();

    public Building() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSiteNumber() { return siteNumber; }
    public void setSiteNumber(String siteNumber) { this.siteNumber = siteNumber; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public List<Screen> getScreens() { return screens; }
    public void setScreens(List<Screen> screens) { this.screens = screens; }
    
    @Override
    public boolean equals(Object o) {	
    			if (this == o) return true;	
    			if (o == null || getClass() != o.getClass()) return false;		
    			Building building = (Building) o;
    				return id != null ? id.equals(building.id) : building.id == null;  							
               }
    
    @Override
    	public int hashCode() {	
				return id != null ? id.hashCode() : 0;	
		}
    
}
