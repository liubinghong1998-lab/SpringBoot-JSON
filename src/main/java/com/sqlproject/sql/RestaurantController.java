package com.sqlproject.sql;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestaurantController {

    private final RestaurantRepository restaurantRepository;

    public RestaurantController(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @GetMapping("/api/restaurants")
    public List<Restaurant> getRestaurants() {
        return restaurantRepository.findAll();
    }

    @GetMapping("/api/restaurants/{id}")
    public Restaurant getRestaurantById(@PathVariable Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException(id));
    }

    @PostMapping("/api/restaurants")
    @ResponseStatus(HttpStatus.CREATED)
    public Restaurant addRestaurant(@RequestBody NewRestaurantRequest request) {
        validateRequest(request);
        return restaurantRepository.save(request);
    }

    @GetMapping(value = "/data", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getRestaurantsAsPlainText() {
        StringBuilder text = new StringBuilder();
        text.append("Restaurant Data").append(System.lineSeparator());
        text.append("===============").append(System.lineSeparator()).append(System.lineSeparator());

        for (Restaurant restaurant : restaurantRepository.findAll()) {
            text.append("ID: ").append(restaurant.id()).append(System.lineSeparator());
            text.append("Name: ").append(restaurant.name()).append(System.lineSeparator());
            text.append("Cuisine Type: ").append(restaurant.cuisineType()).append(System.lineSeparator());
            text.append("Personal Rating: ").append(restaurant.personalRating()).append(System.lineSeparator());
            text.append(System.lineSeparator());
        }

        return text.toString();
    }

    private void validateRequest(NewRestaurantRequest request) {
        if (request == null) {
            throw new BadRestaurantRequestException("Request body is missing.");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new BadRestaurantRequestException("Restaurant name is required.");
        }
        if (request.cuisineType() == null || request.cuisineType().isBlank()) {
            throw new BadRestaurantRequestException("Cuisine type is required.");
        }
        if (request.personalRating() == null || request.personalRating() < 0 || request.personalRating() > 100) {
            throw new BadRestaurantRequestException("Personal rating must be between 0 and 100.");
        }
    }
}
