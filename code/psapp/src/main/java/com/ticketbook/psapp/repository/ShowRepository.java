package com.ticketbook.psapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ticketbook.psapp.model.Show;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieIgnoreCaseAndScreen_Building_CityIgnoreCase(String movie, String city);
}

