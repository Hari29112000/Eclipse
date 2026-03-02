package com.Package.day1;

public class UseAc1 {
	public static void main(String[]args) {
		UseAc a=new UseAc();
		a.name="samsung";
		a.Price=65000;
		a.tax=4500;
		a.color="white";
		a.netprice=a.taxprice+a.Price;
		System.out.println("name="+a.name+"Price="+a.Price+"tax="+a.tax);
		UseAc a1=new UseAc();
		a1.name="panasonic";
		a1.Price=35000;
		a1.tax=4100;
		a1.color="white";
		a1.netprice=a1.taxprice+a1.Price;
		System.out.println("name="+a1.name+"price="+a1.Price+"tax="+a.tax);
		
		
		
		
		
	}

}
