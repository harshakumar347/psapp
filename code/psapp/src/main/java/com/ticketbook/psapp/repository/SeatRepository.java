package com.ticketbook.psapp.repository;

import com.ticketbook.psapp.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

	@Query("SELECT s FROM Seat s Inner Join Show sh on sh.screen.id=s.screen.id WHERE sh.id = :showId AND NOT EXISTS (" +
           "SELECT 1 FROM SeatOpLock l WHERE  l.lockValue = 1 AND l.id.showId = :showId)")
    List<Seat> findAvailableByScreenId( @Param("showId") Long showId);
}
