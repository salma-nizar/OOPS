package com.oops.classobj;

 class car{
	 
 String model="";
 String color="";
 static int wheels=4;

 

 public  void car_model(String model)
 {
	  System.out.println("model of the car : " +model);
  }
 
 public void car_color(String color)
 {
	 System.out.println("color of color : " +color);
 }
 
 public void wheels() 
 {
	 System.out.println("no of wheels : " +wheels);
 }
  }
public class class_obj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    car obj1=new car();
    obj1.car_model("audi");
    obj1.car_color("black");
    obj1.wheels();
    
}

}
