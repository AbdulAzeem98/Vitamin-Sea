package com.food_app.Models;

public class Menu {
    private int menuId;
    private int restaurantId;
    private String itemName;
    private String description;
    private int price;
    private boolean isAvailable;
    private float ratings;
    private String imagePath;

    public Menu(int menuId, int restaurantId, String itemName, String description,
                int price, boolean isAvailable, float ratings, String imagePath) {
        this.menuId = menuId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.isAvailable = isAvailable;
        this.ratings = ratings;
        this.imagePath = imagePath;
    }

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public float getRatings() {
		return ratings;
	}

	public void setRatings(float ratings) {
		this.ratings = ratings;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
    
	@Override
	public String toString() {
		return "Menu{menuId=" + menuId +", retaurantId=" + restaurantId + ", itemName=" + itemName +
				", Description=" + description + ", Price= " + price + ", isAvailable= " + isAvailable +
				", ratings=" + ratings ;				
				
	}
    
}