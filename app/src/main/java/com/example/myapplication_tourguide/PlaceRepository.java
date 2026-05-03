package com.example.myapplication_tourguide;

import java.util.ArrayList;
import java.util.List;

public class PlaceRepository {
    public static List<Place> getPlaces() {
        List<Place> places = new ArrayList<>();
        // Adding sample South India places
        places.add(new Place("Ooty", "Tamil Nadu", "The Queen of Hill Stations", 0));
        places.add(new Place("Munnar", "Kerala", "Famous for tea plantations", 0));
        places.add(new Place("Hampi", "Karnataka", "Historical UNESCO World Heritage site", 0));
        places.add(new Place("Mysore", "Karnataka", "The City of Palaces", 0));
        places.add(new Place("Alleppey", "Kerala", "Venice of the East, famous for backwaters", 0));
        places.add(new Place("Pondicherry", "Puducherry", "French colonial architecture", 0));
        places.add(new Place("Wayanad", "Kerala", "Lush green mountains and wildlife", 0));
        places.add(new Place("Varkala", "Kerala", "Beautiful cliff-side beaches", 0));
        places.add(new Place("Madurai", "Tamil Nadu", "Ancient temple city", 0));
        places.add(new Place("Coorg", "Karnataka", "The Scotland of India", 0));
        return places;
    }
}
