import java.util.Scanner;

class solution
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String sr=sc.nextLine();
        char array[]= new char[sr.length()];
        array=sr.toCharArray();
        int  count=0,maxCount=0;
        for(int i=0;i<array.length;i++)
        {
           if(array[i]=='1')
           {
            count+=1;
           }
           else
            {
                count=0;
           }
           if(maxCount<count)
           {
              maxCount=count;
              
           }
        }
        System.out.println(maxCount);
        System.out.println(count);
        
    }
}