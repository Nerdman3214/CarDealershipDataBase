package org.example;

import java.util.ArrayList;

public class Dealership {
    private String name;
    private String address;
    private String phone;
    private ArrayList<String> inventory;

    public Dealership(String name, String address, String phone, ArrayList<String> inventory) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        inventory = new ArrayList<>();
    }

    public void addVehicle(String vehicle) {
        inventory.add(vehicle);
    }

    public void removeVehicle(String vehicleId){
        inventory.remove(vehicleId);
    }

    public void getAllVehicles(){
        return inventory;
    }
    public ArrayList<Double>findByPricesMin(){
        if (inventory.isEmpty()) {
            System.out.println("There is no car with that price.");
            return -1;
        }
        double min = inventory.get(0);
        for (double i : inventory){
            if (i<min){
                min = i;
            }
        }
        return min;
    }
    public ArrayList<Double>findByPricesMax(){
        if (inventory.isEmpty()) {
            System.out.println("There is no car with that price.");
            return -1;
        }
        double max = inventory.get(0);
        for (double i : inventory){
            if (i>max){
                max = i;
            }
        }
        return max;
    }
    public void findByMakeModel(make, model) {
        inventory.add(vehicle);
    }

    public void findByYearRange(min, max){
        inventory.remove()
    }

    public ArrayList<String>findByColor(String color){
        ArrayList<String> result = new ArrayList<>();

        for (String inventory : inventory){
            if (inventory.toLowerCase().contains(color.toLowerCase())){
                result.add(inventory);
            }
        }

        return result;
    }
    public ArrayList<Double>findByMileageMin(){
        if (inventory.isEmpty()) {
            System.out.println("There is no car with that price.");
            return -1;
        }
        double max = inventory.get(0);
        for (double i : inventory){
            if (i<min){
                min = i;
            }
        }
        return min;
    }
    public ArrayList<Double>findByMileageMax(){
        if (inventory.isEmpty()) {
            System.out.println("There is no car with that price.");
            return -1;
        }
        double max = inventory.get(0);
        for (double i : inventory){
            if (i>max){
                max = i;
            }
        }
        return max;
    }
    public void findByType(String type){
        ArrayList<String> result = new ArrayList<>();

        for (String inventory : inventory){
            if (inventory.toLowerCase().contains(type.toLowerCase())){
                result.add(inventory);
            }
        }

        return result;
    }
}
