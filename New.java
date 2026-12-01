import java.util.Scanner;
public class New {
    public static void main(String[] args)
{
    int[] nums={12,17,7,-2,-13,99};
    Scanner sc = new Scanner(System.in);
//maximum number
    int max=nums[0];
    for(int i=1;i<nums.length;i++)
    {
        if(nums[i]>max)
        {
            max=nums[i];
        }
    }
    //minimum number
    int min=nums[0];
    for(int i=1;i<nums.length;i++)
    {
        if(nums[i]<min)
        {
            min=nums[i];
        }
    }
    System.out.println("Maximum number is: " + max);
    System.out.println("Minimum number is: " + min);
    sc.close();
}
}
