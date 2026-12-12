package com.lettersCount;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string: ");
		
		String sen = sc.nextLine().toLowerCase();
		
		char [] arr = sen.toCharArray();
		
		int[] count = new int[26];
		
		char ch;
		for(int i = 0; i<arr.length; i++) {
			ch = arr[i];
			if(ch != ' ') {
				count[ch-'a']++;
			}
		}
		
		for(int i = 0; i<count.length; i++) {
			if(count[i] > 0) {
				System.out.println((char)(i+'a')+" repeated "+count[i]+" times");
			}
		}

	}

}
