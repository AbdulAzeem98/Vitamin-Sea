<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@page import="java.util.List,com.food_app.Models.Restaurant"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurants | FoodApp</title>
<link rel="stylesheet" href="Restaurant.css">
</head>
<body>

	<div class="navbar">
		<div class="logo">FoodApp</div>
		<div class="nav-links">
			<a href="#">Home</a> <a href="#">Restaurants</a> <a href="#">Offers</a>
			<a href="#">Cart</a> <a href="#">Profile</a>
		</div>
	</div>
	<div class="container">
  <h2 class="section-title">Top Restaurants Near You</h2>
  <div class="restaurant-grid">
    <%
      List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("allRestaurants");

      for (Restaurant restaurant : restaurants) {
    %>
    <a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>">
    <div class="restaurant-card">
      <img src="<%=restaurant.getImagePath() != null ? restaurant.getImagePath() : "https://source.unsplash.com/400x300/?restaurant,food" %>" alt="<%=restaurant.getName()%>">
      <div class="restaurant-info">
        <div class="restaurant-name"><%= restaurant.getName() %></div>
        <div class="restaurant-location"><%= restaurant.getAddress() %></div>
        <div class="restaurant-delivery-time">ETA: <%= restaurant.getDeliveryTime() %></div>
        <div class="restaurant-cuisine-type"><%= restaurant.getCuisineType() %></div>
        <div class="restaurant-rating"><%= restaurant.getRating() %> ★</div>
      </div>
    </div>
    </a>
    <% } %>
  </div>
</div>


</body>
</html>
