package com.sqlproject.sql;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String homePage() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Spring Boot SQL Demo</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            margin: 40px;
                            background: #f5f5f5;
                        }
                        main {
                            max-width: 900px;
                            margin: auto;
                            background: white;
                            padding: 24px;
                            border-radius: 12px;
                            box-shadow: 0 2px 8px rgba(0,0,0,0.12);
                        }
                        h1 {
                            margin-top: 0;
                        }
                        table {
                            border-collapse: collapse;
                            width: 100%;
                            margin-top: 16px;
                        }
                        th, td {
                            border: 1px solid #ccc;
                            padding: 10px;
                            text-align: left;
                        }
                        th {
                            background: #eeeeee;
                        }
                        input, button {
                            padding: 8px;
                            margin: 4px 0;
                        }
                        form {
                            display: grid;
                            gap: 8px;
                            max-width: 350px;
                            margin-top: 24px;
                        }
                        .logout-form {
                            display: block;
                            max-width: none;
                            margin-top: 0;
                            text-align: right;
                        }
                        a {
                            display: inline-block;
                            margin-right: 12px;
                            margin-top: 8px;
                        }
                    </style>
                </head>
                <body>
                    <main>
                        <form class="logout-form" action="/logout" method="post">
                            <button type="submit">Log out</button>
                        </form>

                        <h1>Spring Boot 4.0.6 SQL Demo</h1>
                        <p>This page loads restaurant data from the H2 SQL database.</p>
                        <p>You are logged in as <strong>TestAdmin</strong>.</p>

                        <a href="/api/restaurants">JSON Data</a>
                        <a href="/data">Plain Text Data</a>
                        <a href="/h2-console">H2 Console</a>

                        <table>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Cuisine Type</th>
                                    <th>Personal Rating</th>
                                </tr>
                            </thead>
                            <tbody id="restaurant-table-body"></tbody>
                        </table>

                        <form id="add-form">
                            <h2>Add Restaurant</h2>
                            <input id="name" placeholder="Restaurant name" required>
                            <input id="cuisineType" placeholder="Cuisine type" required>
                            <input id="personalRating" placeholder="Personal rating 0-100" type="number" min="0" max="100" required>
                            <button type="submit">Add</button>
                        </form>
                    </main>

                    <script>
                        async function loadRestaurants() {
                            const response = await fetch('/api/restaurants');
                            const restaurants = await response.json();
                            const tableBody = document.getElementById('restaurant-table-body');
                            tableBody.innerHTML = '';

                            for (const restaurant of restaurants) {
                                const row = document.createElement('tr');
                                row.innerHTML = `
                                    <td>${restaurant.id}</td>
                                    <td>${restaurant.name}</td>
                                    <td>${restaurant.cuisineType}</td>
                                    <td>${restaurant.personalRating}</td>
                                `;
                                tableBody.appendChild(row);
                            }
                        }

                        document.getElementById('add-form').addEventListener('submit', async function(event) {
                            event.preventDefault();

                            const restaurant = {
                                name: document.getElementById('name').value,
                                cuisineType: document.getElementById('cuisineType').value,
                                personalRating: Number(document.getElementById('personalRating').value)
                            };

                            const response = await fetch('/api/restaurants', {
                                method: 'POST',
                                headers: {
                                    'Content-Type': 'application/json'
                                },
                                body: JSON.stringify(restaurant)
                            });

                            if (!response.ok) {
                                const error = await response.text();
                                alert(error);
                                return;
                            }

                            event.target.reset();
                            loadRestaurants();
                        });

                        loadRestaurants();
                    </script>
                </body>
                </html>
                """;
    }
}
