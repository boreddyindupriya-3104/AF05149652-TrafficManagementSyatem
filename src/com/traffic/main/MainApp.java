package com.traffic.main;

import java.util.Scanner;
import com.traffic.dao.VehicleDAO;
import com.traffic.dao.ViolationDAO;
import com.traffic.model.Vehicle;

public class MainApp {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
			VehicleDAO vdao = new VehicleDAO();
			ViolationDAO violDAO = new ViolationDAO();

			while (true) {
			    System.out.println("\n=== Traffic Management System ===");
			    System.out.println("1. Add Vehicle");
			    System.out.println("2. Add Violation");
			    System.out.println("3. Exit");

			    int choice = sc.nextInt();

			    switch (choice) {

			        case 1:
			            sc.nextLine();
			            System.out.print("Enter Owner Name: ");
			            String name = sc.nextLine();

			            System.out.print("Enter Vehicle Number: ");
			            String num = sc.nextLine();

			            vdao.addVehicle(new Vehicle(name, num));
			            break;

			        case 2:
			            System.out.print("Enter Vehicle ID: ");
			            int id = sc.nextInt();

			            sc.nextLine();
			            System.out.print("Enter Violation Type: ");
			            String type = sc.nextLine();

			            System.out.print("Enter Fine Amount: ");
			            double fine = sc.nextDouble();

			            violDAO.addViolation(id, type, fine);
			            break;

			        case 3:
			            System.out.println("Thank You!");
			            System.exit(0);

			        default:
			            System.out.println("Invalid Choice");
			    }
			}
		}
    }
}
