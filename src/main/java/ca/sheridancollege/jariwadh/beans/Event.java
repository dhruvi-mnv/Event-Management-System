package ca.sheridancollege.jariwadh.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
	private String name;
    private double price;
    private int numberOfTickets;
    private String email;
    private String eventDate;
    private String mealPreference;
    
    private double[] prices = {35.00, 45.50};
    
    private int[] numoftickets = {1, 2, 3, 4, 5};
    
    private String[] dates = {"12th October", "13th October"};
    
    private String[] meals = {"Vegetarian", "Non-Vegetarian", "Vegan"};
}
