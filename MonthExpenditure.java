package com.codegnan.arrays;

import java.util.Scanner;

public class MonthExpenditure {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the number of days in a month: ");
		int n=scanner.nextInt();
		int[] expenditure=new int[n];
		int total=0;
		System.out.println("Enter expenditure for each day:");
	for(int i=0;i<n;i++) {
		expenditure[i]=scanner.nextInt();
		total+=expenditure[i];
		
		
	}
	System.out.println("Total expenditure in the month : " + total);
		scanner.close();
	}

}
