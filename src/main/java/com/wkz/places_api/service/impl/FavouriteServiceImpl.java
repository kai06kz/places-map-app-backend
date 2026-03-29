package com.wkz.places_api.service.impl;

import com.wkz.places_api.dto.FavouritePlaceRequest;
import com.wkz.places_api.entity.FavouritePlace;
import com.wkz.places_api.repository.FavouriteRepository;
import lombok.extern.slf4j.Slf4j;
import com.wkz.places_api.service.FavouriteService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j              
@Service            
public class FavouriteServiceImpl implements FavouriteService {

    private final FavouriteRepository favouriteRepository;

    public FavouriteServiceImpl(FavouriteRepository favouriteRepository) {
        this.favouriteRepository = favouriteRepository;
    }

    @Override
    @Transactional
    public FavouritePlace saveFavourite(FavouritePlaceRequest request) {
        log.info("[Service] saveFavourite，placeId: {}", request.getPlaceId());

        if (favouriteRepository.existsByPlaceId(request.getPlaceId())) {
            log.warn("[Service] Place {} exists", request.getPlaceId());
            return favouriteRepository.findByPlaceId(request.getPlaceId()).orElseThrow();
        }

        FavouritePlace place = new FavouritePlace();
        place.setPlaceId(request.getPlaceId());
        place.setName(request.getName());
        place.setAddress(request.getAddress());
        place.setLat(request.getLat());
        place.setLng(request.getLng());

        FavouritePlace saved = favouriteRepository.save(place);
        log.info("[Service] saveFavourite successful，id: {}", saved.getId());
        return saved;
    }

    @Override
    @Transactional(readOnly = true) 
    public Page<FavouritePlace> getFavourites(int page, int size) {
        log.info("[Service] getFavourites，page: {}, size: {}", page, size);
        Pageable pageable = PageRequest.of(page, size);
        return favouriteRepository.findAllByOrderByCreatedAtAsc(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public FavouritePlace getFavouriteByPlaceId(String placeId) {
        log.info("[Service] getFavouriteByPlaceId，placeId: {}", placeId);
        return favouriteRepository.findByPlaceId(placeId)
            .orElseThrow(() -> new RuntimeException("place not exists: " + placeId));
    }
}
