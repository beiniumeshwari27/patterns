package com.codegnan.patternexamples;

public class Pattern_05 {

	public static void main(String[] args) {
	        int rows = 4; // Change this value for more rows

	        for (int i = 1; i <= rows; i++) {
	            // Print left part
	            for (int j = 1; j <= i; j++) {
	                System.out.print(j + " ");
	            }
	            // Print right part (exclude middle for all except first row)
	            for (int j = i - 1; j >= 1; j--) {
	                System.out.print(j + " ");
	            }
	            System.out.println();
	        }
	    }
	

	}


