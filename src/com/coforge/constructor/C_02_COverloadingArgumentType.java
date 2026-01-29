package com.coforge.constructor;

public class C_02_COverloadingArgumentType {
	public C_02_COverloadingArgumentType(int a , int b) {
		int c = a+b;
		System.out.println("Sum is : " + c);
	}
	public C_02_COverloadingArgumentType(double a , double b) {
		double c = a+b;
		System.out.println("sum is : " + c);
	}
	public C_02_COverloadingArgumentType(float p , float q) {
		float r = p+q;
	}
	
	public void Display() {
		System.out.println("constructor overloading is working succesfull");
	}

	public static void main(String[] args) {
		C_02_COverloadingArgumentType obj1 = new C_02_COverloadingArgumentType(10,20);
		obj1.Display();
		C_02_COverloadingArgumentType obj2 = new C_02_COverloadingArgumentType(50,70);
		obj2.Display();
		C_02_COverloadingArgumentType obj3 = new C_02_COverloadingArgumentType(40,71.1);
		obj2.Display();

	}

}
