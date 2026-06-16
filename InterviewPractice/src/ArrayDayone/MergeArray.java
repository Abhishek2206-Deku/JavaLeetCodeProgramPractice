package ArrayDayone;

public class MergeArray {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int b[]= {6,7,8,9,10};
		
		int updateA[]= {1,2,4,5};
		
		int result[]= new int[updateA.length + b.length];
		
		for(int i=0;i<updateA.length;i++) {
			result[i]=updateA[i];
		}
		
		for(int i=0;i<b.length;i++) {
			result[updateA.length+ i]=b[i];
		}
		
		System.out.print("{ ");
		for(int i=0;i<result.length;i++) {
			System.out.print(result[i]);
			if(i<result.length-1) {
				System.out.print(",");
			}
		}
		System.out.print(" }");
	}
}
