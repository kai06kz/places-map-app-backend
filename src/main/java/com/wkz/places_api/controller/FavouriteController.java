package com.wkz.places_api.controller;

import com.wkz.places_api.dto.FavouritePlaceRequest;
import com.wkz.places_api.entity.FavouritePlace;
import com.wkz.places_api.service.FavouriteService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController               
@RequestMapping("/api/favourites") 
public class FavouriteController {

    private final FavouriteService favouriteService;

    public FavouriteController(FavouriteService favouriteService) {
        this.favouriteService = favouriteService;
    }

    @PostMapping
    public ResponseEntity<FavouritePlace> saveFavourite(
            @Valid @RequestBody FavouritePlaceRequest request) {

        log.info("[Controller] saveFavourite — request: {}", request);

        FavouritePlace result = favouriteService.saveFavourite(request);

        log.info("[Controller] saveFavourite — response: {}", result);
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<Page<FavouritePlace>> getFavourites(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        log.info("[Controller] getFavourites — page: {}, size: {}", page, size);

        Page<FavouritePlace> result = favouriteService.getFavourites(page, size);

        log.info("[Controller] getFavourites — total {} records", result.getTotalElements());
        return ResponseEntity.ok(result);
    }
}
