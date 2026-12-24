
public class TwoSum {
   public static void main(Strings[] args){
   int[]arr ={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
   int count=0;
   for(int i=0; i < arr.length;i++){
    for(int j=i; j < arr.length;j++ ){
        if (arr[i]+arr[j]==7){
            System.out.println("("+ arr[i] + ","+ arr[j] +")");
        count ++;
        }
    }
   } 
   if (count == 0)
   {
    System.out.println("There is no pairs");
   }
}
}
