package com.inheritancequestions;

public class Ticket extends RailwaySystem{
  public void FromStation() {
	  System.out.println("Select the starting journey station");
  }
  
  public void ToStation() {
	  System.out.println("Select the destination journey station");
  }
  
  public void Fare() {
	  System.out.println("Your Fare is 200");
  }
}
