public class apptest {
    public static void main(String[] args) {
        int a=10;
        int b=40;
        int sum=a+b;
         System.out.println("testing java application");
        System.out.println("value of a: " + a);
        System.out.println("value of b: " + b);
        System.out.println("calculation of sum: " + sum);
       if(sum==30){
            System.out.println("test case passed");
        }else{
            throw new RuntimeException("test case failed"); 
       }
    }
}
