package com.ticketbook.psapp.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ticketbook.psapp.repository.SeatOpLockRepository;
import com.ticketbook.psapp.repository.SeatRepository;
import com.ticketbook.psapp.repository.ShowRepository;
import com.ticketbook.psapp.util.OffersServiceUtil;
import com.ticketbook.psapp.model.SeatOpLock;
import com.ticketbook.psapp.model.SeatOpLockId;
import com.ticketbook.psapp.model.Show;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.OptimisticLockException;

@Service
public class BookingService {
	
	

    private final SeatOpLockRepository repo;

    public BookingService(@Autowired SeatOpLockRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public String bookSeat(Long showId, Long seatId) {
        SeatOpLockId id = new SeatOpLockId(showId, seatId);
        SeatOpLock lock = null;
        try {
        	lock= repo.findById(id).get();
		} catch (EntityNotFoundException ex) {
			lock = new SeatOpLock(id, 0L);
			
			lock = repo.saveAndFlush(lock);
		}
      

        // increment the versioned lockValue to perform optimistic-lock update
        Long current = lock.getLockValue();
        if (current == 1L) {
			throw new OptimisticLockException("seat is locked by another transaction");
		}else {
        lock.setLockValue(1L);
        }
       
        lock.setSale_sequence(repo.getMaxOfSaleSequenceByShowId(showId) + 1);
     
        lock.setTicketprice(OffersServiceUtil.calculatePrice(lock.getSale_sequence(), lock.getShow()));
        lock.setSale_id(UUID.randomUUID());
        // flush to force optimistic lock check within the transaction
        repo.saveAndFlush(lock);
        
        return "booked";
    }
}
