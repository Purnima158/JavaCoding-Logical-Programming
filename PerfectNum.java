class PerfectNum {
    public static void main(String[] args) {

             int sum=0;
        int n=6;
        for(int i=1;i<=n;i++)
            {
                if(n%i==0)
                {
                    sum=sum=i;
                }
            }
        if(n==sum)
        {
            System.out.println("Perfect number");
        }
        else {
            {
                System.out.println("Not Perfect Number");
            }
        }
    }
}