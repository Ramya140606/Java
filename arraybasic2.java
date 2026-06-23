import java.util.Scanner;
class arraybasic2{
    public static void main(String []args){
        
        Scanner scan=new Scanner(System.in);
        int Size=scan.nextInt();
        int num[]=new int[Size];
        for(int i=0 ;i<Size; i=i+1){
          num[i]=scan.nextInt();
          System.out.println(num[0]);
        }
        for(int i=0 ;i<Size; i=i+1){
          System.out.println("num: "+num[i]);
        }
    }
    
}