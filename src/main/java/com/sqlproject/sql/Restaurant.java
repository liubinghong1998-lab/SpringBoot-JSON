package com.sqlproject.sql;

public record Restaurant(
        Long id,
        String name,
        String cuisineType,
        Integer personalRating
) {
}
