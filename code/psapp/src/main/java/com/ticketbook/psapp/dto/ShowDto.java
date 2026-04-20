package com.ticketbook.psapp.dto;

import java.time.OffsetTime;
import java.util.UUID;

public class ShowDto {
    private Long id;
    private OffsetTime showStart;
    private Long price;
    private String movie;
    private String screenType;
    private UUID screenId;
    private Long buildingId;
    private String city;

    public ShowDto() {}

    public ShowDto(Long id, OffsetTime showStart, Long price, String movie, String screenType,
                   UUID screenId, Long buildingId, String city) {
        this.id = id;
        this.showStart = showStart;
        this.price = price;
        this.movie = movie;
        this.screenType = screenType;
        this.screenId = screenId;
        this.buildingId = buildingId;
        this.city = city;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public OffsetTime getShowStart() { return showStart; }
    public void setShowStart(OffsetTime showStart) { this.showStart = showStart; }

    public Long getPrice() { return price; }
    public void setPrice(Long price) { this.price = price; }

    public String getMovie() { return movie; }
    public void setMovie(String movie) { this.movie = movie; }

    public String getScreenType() { return screenType; }
    public void setScreenType(String screenType) { this.screenType = screenType; }

    public UUID getScreenId() { return screenId; }
    public void setScreenId(UUID screenId) { this.screenId = screenId; }

    public Long getBuildingId() { return buildingId; }
    public void setBuildingId(Long buildingId) { this.buildingId = buildingId; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

