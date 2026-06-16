package LeetCodePrograms;

import java.lang.reflect.Array;
import java.util.Arrays;

public class CheckStrings {
public static void main(String[] args) {
	String s1="abcdba";
	String s2="cabdab";
	
	char arr1[]=s1.toCharArray();
	char arr2[]=s2.toCharArray();
	
	Arrays.sort(arr1);
	Arrays.sort(arr2);
	
	if(Arrays.equals(arr1, arr2)) {
		System.out.println(true);
	}
	else {
		System.out.println(false);
	}
}
}
