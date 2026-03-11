package com.basic.array;

public class TestArray {
	public static void main(String[] args) {
		/*int [] myarray = {10,20,30,40,50};
		for(int i =0; i<myarray.length; i++) {
			System.out.println(myarray[i]);
		}*/
		double[] salary = {50000,568905,453680,7809898,654346};
		System.out.println("Empoloyee salary details(Ater 10% increment):");
		for(int  i = 0; i<salary.length; i++) {
			double increment = salary[i] * 0.10;
			System.out.println(salary[i]);
		}
	}

}
