package com.codegnan.oopexamples;

import java.util.Scanner;

public class VehicleMileageTracker {
	String vehcileNo;
	String brand;
	double fuelconsumed;
	double distanceTravelled;
	public VehicleMileageTracker() {
		this("unknown", "unknown", 0.0, 0.0);
		}
		
	public VehicleMileageTracker(String vehcileNo, String brand, double fuelconsumed, double distanceTravelled) {
		this.vehcileNo = vehcileNo;
		this.brand=brand;
		this.fuelconsumed=fuelconsumed;
		this.distanceTravelled=distanceTravelled;	
	}
	double calculateMileage() {
		if(this.fuelconsumed==0) {
			return 0;
		}
		return this.distanceTravelled/this.fuelconsumed;		
	}
	public void dispalyDetails() {
		System.out.println("===========Vehcile Deatils=========");
		System.out.println("Vehcile no:" +this.vehcileNo);
		System.out.println("Brand: " +this.brand);
		System.out.println("fuelconsumed: " +this.fuelconsumed);
		System.out.println("Distance Travelled: " +this.distanceTravelled);
		System.out.println("Mileage: " +this.calculateMileage() + "km/1");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String vehcileNo = sc.next();
		String brand = sc.next();
		double fuelconsumed = sc.nextDouble();
		double distanceTravelled = sc.nextDouble();
		VehicleMileageTracker v1 = new VehicleMileageTracker(vehcileNo, brand, fuelconsumed, distanceTravelled);
		v1.dispalyDetails();
		sc.close();
	}
}
