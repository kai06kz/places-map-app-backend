package com.wkz.places_api.dto;

import jakarta.validation.constraints.NotNull;

public class FavouritePlaceRequest {

    @NotNull(message = "placeId not null")
    private String placeId;

    @NotNull(message = "name not null")
    private String name;

    private String address;

    @NotNull(message = "lat not null")
    private Double lat;

    @NotNull(message = "lng not null")
    private Double lng;

    public String getPlaceId() {
        return placeId;
    }

    public void setPlaceId(String placeId) {
        this.placeId = placeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Double getLng() {
        return lng;
    }

    public void setLng(Double lng) {
        this.lng = lng;
    }

}
