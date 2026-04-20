package com.ticketbook.psapp.model;

import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_op_locks")
public class SeatOpLock {
	
	
	

    @EmbeddedId
    private SeatOpLockId id;

    @MapsId("showId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "show", referencedColumnName = "id", insertable = true, updatable = true)
    private Show show;

    @MapsId("seatId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "seat", referencedColumnName = "id", insertable = true, updatable = true)
    private Seat seat;

    @Column(name = "lock", nullable = false)
    @Version
    private Long lockValue;
    
    @Column(name = "sale_id", nullable = false)
    private UUID sale_id;
    
    @Column(name = "ticketprice", nullable = false)
    private Long ticketprice;
    
    @Column(name = "sale_sequence", nullable = false)
    private Long sale_sequence;

    public SeatOpLock() {}

    public SeatOpLock(SeatOpLockId id, Long lockValue) {
        this.id = new SeatOpLockId(show != null ? show.getId() : null, seat != null ? seat.getId() : null);
       
        this.lockValue = lockValue;
    }
    
    

   

	public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }

    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }

    public Long getLockValue() { return lockValue; }
    public void setLockValue(Long lockValue) { this.lockValue = lockValue; }
    
    
    

	public SeatOpLockId getId() {
		return id;
	}

	public void setId(SeatOpLockId id) {
		this.id = id;
	}

	public UUID getSale_id() {
		return sale_id;
	}

	public void setSale_id(UUID sale_id) {
		this.sale_id = sale_id;
	}

	public Long getTicketprice() {
		return ticketprice;
	}

	public void setTicketprice(Long ticketprice) {
		this.ticketprice = ticketprice;
	}

	
	
	 public Long getSale_sequence() {
		return sale_sequence;
	}

	public void setSale_sequence(Long sale_sequence) {
		this.sale_sequence = sale_sequence;
	}

	 @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof SeatOpLock)) return false;
	        SeatOpLock that = (SeatOpLock) o;
	        return id != null && id.equals(that.id);
	    }	
	 
	 @Override
	 public int hashCode() {
	     return id != null ? id.hashCode() : 0;
	 }
}