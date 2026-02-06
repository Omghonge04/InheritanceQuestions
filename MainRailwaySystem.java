package com.inheritancequestions;
// Hierarchical Inheritance
public class MainRailwaySystem {
  public static void main(String[] args) {
	Passenger p1 = new Passenger();
	p1.LogIn();
	p1.Details();
	p1.Journey();
	p1.LogOut();
	
	System.err.println("------------------------");
	
	Ticket t1 = new Ticket();
	t1.LogIn();
	t1.FromStation();
	t1.ToStation();
	t1.LogOut();
	
	System.err.println("------------------------");
	
	Train t2 = new Train();
	t2.LogIn();
	t2.TrainName();
	t2.Time();
	t2.LogOut();
	
	System.err.println("------------------------");
	
}
}
