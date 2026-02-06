package com.inheritancequestions;

public class MainPayment {
   public static void main(String[] args) {
	 Payment p = new Payment();
	 UPIPayment u = new UPIPayment();
	 p.Open();
	 p.pay();
	 u.Scanner();
	 u.Number();
	 p.Close();
}
}
