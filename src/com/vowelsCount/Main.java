package com.vowelsCount;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string to count the frequency of vowels");
		String sen = sc.nextLine().toLowerCase();
		
		char [] arr = sen.toCharArray();
		
		int [] count = new int[26];
		
		for(int i=0; i<arr.length; i++) {
			char ch = arr[i];
			
			if(ch != ' ' && (ch =='a' || ch =='e' || ch =='i' || ch == 'o' || ch == 'u')) {
				count[ch - 'a']++;
			}
		}
		
		for(int i=0; i<count.length; i++) {
			if(count[i] > 0) {
				System.out.println((char)(i+'a')+" repeated "+count[i]+" times");
			}
		}

	}

}
