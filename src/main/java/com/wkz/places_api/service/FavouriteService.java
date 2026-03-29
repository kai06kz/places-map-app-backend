package com.wkz.places_api.service;

import com.wkz.places_api.dto.FavouritePlaceRequest;
import com.wkz.places_api.entity.FavouritePlace;
import org.springframework.data.domain.Page;

public interface FavouriteService {
    FavouritePlace saveFavourite(FavouritePlaceRequest request);
    Page<FavouritePlace> getFavourites(int page, int size);
    FavouritePlace getFavouriteByPlaceId(String placeId);
}
