package com.java.oops.polymorphism;


 
public class polymorphism_compiletme
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 polymorphism_compiletme a1=new  polymorphism_compiletme();
		 a1.add(20, 30);
		 a1.add(13.0, 24.0);
		 
	}	
	void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	
	void add(double a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
}



