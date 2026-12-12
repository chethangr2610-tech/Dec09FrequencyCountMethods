package com.digitCount;

import java.util.Scanner;

class Frequency{
	public void frequencyCount(int arr[], int maxMarks) {
		
		int count[] = new int[maxMarks+1];
		int m ;
		for(int i = 0; i<=arr.length-1; i++) {
			//Actual Logic
			m = arr[i];
			count[m]++;
		}
		
		for(int i = 0; i<=count.length-1;i++) {
			System.out.println("marks "+i+" repeated "+count[i]+"times");
		}
	}
}
public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Array Length: ");
		
		int arr[] = new int[sc.nextInt()];
		
		System.out.println("Enter "+arr.length+" elements");
		
		for(int i = 0; i<= arr.length-1; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter max marks: ");;;;;
		int marks = sc.nextInt();
		
		Frequency frequency = new Frequency();
		frequency.frequencyCount(arr, marks);
		
	}

}
