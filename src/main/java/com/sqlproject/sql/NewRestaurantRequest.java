package com.sqlproject.sql;

public record NewRestaurantRequest(
        String name,
        String cuisineType,
        Integer personalRating
) {
}
