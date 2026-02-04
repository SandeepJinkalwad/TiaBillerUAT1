package utils;

import java.util.Random;

import base.USAddress;

public class USAddressGenerator 
{
	private static final String[] STREETS = {
	        "Maple Avenue", "Oak Street", "Pine Ridge Rd",
	        "Cypress Blvd", "Lake View Dr"
	    };

	    private static final String[][] CITY_DATA = {
	        {"New York", "New York", "10001"},
	        {"Austin", "Texas", "78701"},
	        {"Orlando", "Florida", "32806"},
	        {"San Jose", "California", "95112"},
	        {"Raleigh", "North Carolina", "27603"}
	    };

	    public static USAddress generate() {
	        Random r = new Random();

	        int houseNumber = 100 + r.nextInt(9000);
	        String streetName = STREETS[r.nextInt(STREETS.length)];

	        String[] city = CITY_DATA[r.nextInt(CITY_DATA.length)];

	        String street = houseNumber + " " + streetName;

	        return new USAddress(
	                street,
	                city[0],  // city
	                city[1],  // state
	                city[2]   // zip
	        );
	    }
}
