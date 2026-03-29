package com.wkz.places_api.repository;

import com.wkz.places_api.entity.FavouritePlace;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FavouriteRepository extends JpaRepository<FavouritePlace, Long> {
    
    Optional<FavouritePlace> findByPlaceId(String placeId);
    
    Page<FavouritePlace> findAllByOrderByCreatedAtAsc(Pageable pageable);
    
    boolean existsByPlaceId(String placeId);
}
