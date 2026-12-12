package com.vowelsCount;

import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string to count the frequency of vowels");
		String sen = sc.nextLine().toLowerCase();//Chethan
		
		int count[] = new int[5];
		
		String vowels = "aeiou";
		
		//Actual logic
		for(int i = 0; i<sen.length(); i++) {
			
			int index = vowels.indexOf(sen.charAt(i));//1
			if(index != -1){
				count[index]++;
			}
		}
		
		//Print
		for(int i = 0; i<count.length; i++) {
			System.out.println(vowels.charAt(i)+" repeated " + count[i]+ "times");
		}

	}

}
