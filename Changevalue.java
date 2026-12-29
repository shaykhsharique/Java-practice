import java.util.Arrays;
   public class ChangeValue{
       public static void main(String[] args){
            int arr[] = {1,2,3,5,6,7};
            Change (arr);
         System.out.println(Arrays.toString(arr));
       }
       static void Change(int arr[]){
           arr[0] = 20;
           arr[1] = 30;
           arr[2] = 40;
           arr[3] = 56;
       
       }
   }