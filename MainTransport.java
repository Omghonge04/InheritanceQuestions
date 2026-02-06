package com.inheritancequestions;

public class MainTransport {
   public static void main(String[] args) {
	Bus b = new Bus();
	Metro m = new Metro();
	Auto a = new Auto();
	
	b.BusInfo();
	System.out.println("");
	m.MetroInfo();
	System.out.println(""); 
	a.AutoInfo();
}
}
