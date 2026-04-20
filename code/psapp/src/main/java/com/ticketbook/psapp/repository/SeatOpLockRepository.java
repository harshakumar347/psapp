package com.ticketbook.psapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.ticketbook.psapp.model.SeatOpLock;
import com.ticketbook.psapp.model.SeatOpLockId;

@Repository
public interface SeatOpLockRepository extends JpaRepository<SeatOpLock, SeatOpLockId> {
	
	@Query("SELECT COALESCE(MAX(s.sale_sequence), 0) FROM SeatOpLock s WHERE s.id.showId = :showId")
	Long getMaxOfSaleSequenceByShowId(Long showId);
}

