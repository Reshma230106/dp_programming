import java.util.Scanner;
class Climbing{
    public static int steps(int n){
        if(n==1){
            return n;
        }
int dp[]=new int[n+1];
dp[1]=1;
dp[2]=2;
for(int i=3;i<=n;i++){
    dp[i]=dp[i-1]+dp[i-2];
}
return dp[n-1];
}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println(x:"enter n value");
    int n=sc.nextInt();
    System.out.println("Climbing steps:"+steps(n));
}
}