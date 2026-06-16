package Interview;

public class SearchingElementinArray {
public static void main(String[] args) {
	int arr[]= {1,4,5,7,48,8432,5236,432,62,2314,6,247,62,212664};
	int targetEle=7888;
	boolean status=false;
	for(int number: arr) {
		if(number==targetEle) {
			status=true;
		}
	}
	if(status==true) {
System.out.println("Element Found in array: "+ status);
	}
	else {
		System.out.println("Element not Found: "+ status);
	}
}
}
