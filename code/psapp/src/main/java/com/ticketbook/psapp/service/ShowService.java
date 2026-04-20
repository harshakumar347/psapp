package com.ticketbook.psapp.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import com.ticketbook.psapp.repository.ShowRepository;
import com.ticketbook.psapp.dto.ShowDto;
import com.ticketbook.psapp.model.Show;
import com.ticketbook.psapp.model.Screen;
import com.ticketbook.psapp.model.Building;

@Service
public class ShowService {

    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public List<ShowDto> findByCityAndMovie(String city, String movie) {
        return showRepository
            .findByMovieIgnoreCaseAndScreen_Building_CityIgnoreCase(movie, city)
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    private ShowDto toDto(Show s) {
        Screen screen = s.getScreen();
        Building building = (screen != null) ? screen.getBuilding() : null;

        return new ShowDto(
            s.getId(),
            s.getShowStart(),
            s.getPrice(),
            s.getMovie(),
            s.getScreenType(),
            (screen != null) ? screen.getId() : null,
            (building != null) ? building.getId() : null,
            (building != null) ? building.getCity() : null
        );
    }
    
    
    
}
