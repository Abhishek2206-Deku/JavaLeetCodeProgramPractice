package QaInterviewPractice;

public class ReverseNumbersOnly {
    public static void main(String[] args) {
        String str="abc124fred6598";
        
        char arr[]=str.toCharArray();
        int left=0;
        int right=arr.length-1;
        
        while(left<right){
            if(!Character.isDigit(arr[left])){
                left++;
            }
            else if(!Character.isDigit(arr[right])){
                right--;
            }
            else{
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                
                left++;
                right--;
            }
        }
        System.out.println(new String(arr));
    }
}
