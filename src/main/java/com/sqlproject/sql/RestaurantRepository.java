package com.sqlproject.sql;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class RestaurantRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Restaurant> restaurantRowMapper = (resultSet, rowNumber) -> new Restaurant(
            resultSet.getLong("id"),
            resultSet.getString("name"),
            resultSet.getString("cuisineType"),
            resultSet.getInt("personalRating")
    );

    public RestaurantRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Restaurant> findAll() {
        return jdbcTemplate.query(
                "SELECT id, name, cuisineType, personalRating FROM restaurants ORDER BY id",
                restaurantRowMapper
        );
    }

    public Optional<Restaurant> findById(Long id) {
        List<Restaurant> restaurants = jdbcTemplate.query(
                "SELECT id, name, cuisineType, personalRating FROM restaurants WHERE id = ?",
                restaurantRowMapper,
                id
        );

        return restaurants.stream().findFirst();
    }

    public Restaurant save(NewRestaurantRequest request) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO restaurants (name, cuisineType, personalRating) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            preparedStatement.setString(1, request.name());
            preparedStatement.setString(2, request.cuisineType());
            preparedStatement.setInt(3, request.personalRating());
            return preparedStatement;
        }, keyHolder);

        Long newId = Objects.requireNonNull(keyHolder.getKey()).longValue();
        return findById(newId).orElseThrow();
    }
}
