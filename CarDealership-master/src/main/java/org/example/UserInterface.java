package org.example;

import java.util.Scanner;

public class UserInterface {
    Dealership dealership;
    ContractFileManager contractFileManager;

    void displayMenu(){
        while (true) {
            System.out.println("1 - Find Vehicles");
            System.out.println("2 - Add Vehicle");
            System.out.println("3 - Remove Vehicle");
            System.out.println("4 - Sell/Lease a Vehicle");
            System.out.println("99 - Quit");

            Scanner choice = new Scanner();

            switch (choice) {
                case 4:
                    processSellorLease();
                    break;
                case 99:
                    return;
        }
    }
        void processSellorLease() {
            String vin = askUser("Enter Vin:");
            Vehicle vehicle = dealership.findVehicleByVIN(vin);

            if (vehicle == null) {
                System.out.println("Vehicle not found.");
                return;
            }

            String name = askUser("Enter customer name:");
            String email = askUser("Enter customer email:");
            String contractType = askUser("Sle ore Lease?").toUpperCase();

            if (contractType.equals("LEASE")){
                int currentYear = getCurrentYear();
                if (currentYear - vehicle.getYear() > 3){
                    System.out.println("Vehicle too old to lease.");
                    return;
                }

                LeaseContract lease = new LeaseContract(currentDate(), name, email, vehicle);
                contractFileManager.saveContract(lease);
            } else if (contractType.equals("SALE")) {
                String finance = askUser("Finance the vehicle? (YES/NO");
                SalesContract sale = new SalesContract(currentDate(), name, email, vehicle, finance);
                contractFileManager.saveContract(sale);
            }

            dealership.removeVehicle(vehicle);
            dealership.saveToFile();
            System.out.println("Transaction complete.");
        }



    }
}
