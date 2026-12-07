import java.util.Scanner;
public class Aver {
    public static void main (String[] args)
    {
        sum();
    }
    public static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the five  numbers");
    int[] arr=new int[5];
    for(int i=0;i<5;i++)
    {
     arr[i]=sc.nextInt();
    } 
    System.out.println("The average is "+avg(arr));
    System.out.println("The maximum number is "+max(arr));
    System.out.println("The minimum number  is "+min(arr));
}
public static int avg (int[] arr)
{
  int sum=0;
for(int i=0; i<arr.length;i++)
{
    sum +=arr[i];
}
int avg=sum/arr.length;
return avg;
}
public static int max(int[] arr)
{
    int max=arr[0];
for(int i=0; i<arr.length;i++)
{
if(arr[i]>max)
{
    max=arr[i];
}
}
return max;
}
public static int min(int[] arr)
{
    int min=arr[0];
for(int i=0; i<arr.length;i++)
{
if(arr[i]<min)
{
    min=arr[i];
}
}
return min;
}
}
