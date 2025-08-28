<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.food_app.Models.Menu"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Menu | FoodApp</title>
  <link rel="stylesheet" href="Menu.css">
</head>
<body>
  <div class="navbar">
    <div class="logo">FoodApp</div>
    <div class="nav-links">
      <a href="#">Home</a>
      <a href="#">Menu</a>
      <a href="#">Offers</a>
      <a href="#">Cart</a>
      <a href="#">Profile</a>
    </div>
  </div>

  <div class="container">
    <h2 class="section-title">Popular Menu Items</h2>
    <div class="menu-grid">
      <%
        List<Menu> menus = (List<Menu>) request.getAttribute("allMenusByRestaurant");
        if (menus != null && !menus.isEmpty()) {
          for (Menu menu : menus) {
      %>
        <div class="menu-card">
          <img src="<%=menu.getImagePath() != null && !menu.getImagePath().isEmpty() ? menu.getImagePath() : "https://source.unsplash.com/400x300/?food,%20restaurant"%>" alt="<%=menu.getItemName()%>">
          <div class="menu-info">
            <h3><%= menu.getItemName() %></h3>
            <p class="description"><%= menu.getDescription() %></p>
            <div class="details">
              <span class="price">₹<%= menu.getPrice() %></span>
              <span class="rating"><%= String.format("%.1f", menu.getRatings()) %> ★</span>
            </div>
            <button class="add-btn">Add to Cart</button>
          </div>
        </div>
      <%
          }
        } else {
      %>
        <p>No menu items available for this restaurant.</p>
      <%
        }
      %>
    </div>
  </div>
</body>
</html>
