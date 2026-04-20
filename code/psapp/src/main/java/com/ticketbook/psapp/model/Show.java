package com.ticketbook.psapp.model;

import jakarta.persistence.*;
import java.time.OffsetTime;

@Entity
@Table(name = "shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "show_start", columnDefinition = "time with time zone")
    private OffsetTime showStart;

    @ManyToOne(optional = false)
    @JoinColumn(name = "screen", referencedColumnName = "id")
    private Screen screen;

    private Long price;
    
    @Column(name = "movie", nullable = false, length = 100)
    private String movie;

    @Column(name = "screen_type", nullable = false, length = 20)
    private String screenType;


    public Show() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public OffsetTime getShowStart() { return showStart; }
    public void setShowStart(OffsetTime showStart) { this.showStart = showStart; }

    public Screen getScreen() { return screen; }
    public void setScreen(Screen screen) { this.screen = screen; }

    public Long getPrice() { return price; }
    public void setPrice(Long price) { this.price = price; }
    
    public String getMovie() { return movie; }
    public void setMovie(String movie) { this.movie = movie; }

    public String getScreenType() { return screenType; }
    public void setScreenType(String screenType) { this.screenType = screenType; }
    
    @Override
    public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		Show show = (Show) o;

		return id != null ? id.equals(show.id) : show.id == null;
	}
    
    @Override
    public int hashCode() {
    			return id != null ? id.hashCode() : 0;
    }
}

