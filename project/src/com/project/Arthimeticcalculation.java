package com.project;
public class Arthimeticcalculation {
	// method 1 -Add
	
		int Add(int a ,int b) {
			
			int result=a+b;
			System.out.println("a"+"+"+"b+="+result);
			return result;
			
		} 
		//method 2 substraction
		
		int substract (int a,int b) {
			int result =a-b;
			
			System.out.println(a + " - " + b + " = " + result);
			return result;
		} 
		//method 3 multiplication 
		int multiply(int a,int b) {
			int result=a*b;
			System.out.println(a+"* "+b+"="+result);
					return result;
		}
		// method 4 division 
  int divison(int a,int b) {
	  int result=a/b;
	  System.out.println(a+"/"+b+"="+result);
	  return result;
  }
		

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arthimeticcalculation ac=new Arthimeticcalculation();
		int firstnumber= 20;
		int secondnumber= 5;
		// Result of one method goes as first argument to next method

int result1=ac.Add(firstnumber, secondnumber);
int result2=ac.substract(result1,secondnumber);
int result3=ac.multiply(result2,secondnumber);
int result4=ac.divison(result3,secondnumber);
System.out.println("Final result="+result4);
	}

}
