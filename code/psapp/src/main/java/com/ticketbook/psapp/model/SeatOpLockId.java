package com.ticketbook.psapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SeatOpLockId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "show", nullable = false)
    private Long showId;

    @Column(name = "seat", nullable = false)
    private Long seatId;

    public SeatOpLockId() {}

    public SeatOpLockId(Long showId, Long seatId) {
        this.showId = showId;
        this.seatId = seatId;
    }

    public Long getShowId() { return showId; }
    public void setShowId(Long showId) { this.showId = showId; }

    public Long getSeatId() { return seatId; }
    public void setSeatId(Long seatId) { this.seatId = seatId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SeatOpLockId)) return false;
        SeatOpLockId that = (SeatOpLockId) o;
        return Objects.equals(showId, that.showId) && Objects.equals(seatId, that.seatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(showId, seatId);
    }
}

