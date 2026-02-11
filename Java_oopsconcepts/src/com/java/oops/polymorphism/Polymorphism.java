package com.java.oops.polymorphism;


 class Animals{
	 
	void  cries() {
		System.out.println("roar");
		
	}
	void hastails() {
		System.out.println("has tails");
	}
}
 
 class Dog extends Animals{
	 
	 void cries() {  //method overrriding
		 System.out.println("bark");
	 }
 }

public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Dog d1=new Dog ();
      d1.cries();
    	  
      }
	}


