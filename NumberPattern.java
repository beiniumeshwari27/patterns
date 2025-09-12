package com.codegnan.patternexamples;

public class NumberPattern {

	public static void main(String[] args) {
		int n=4;
		for(int i=1;i<=n;i++) {
			//ascending
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
				System.out.println();
			}
			for(int i=n-1;i>=1;i--) {
				//descending
				for(int j=1;j<=i;j++) {
					System.out.print(j+" ");
				}
					System.out.println();
				}
			}
		
		}
	