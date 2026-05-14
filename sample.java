public class sample {
    public static void main(String[] args) {
        int num=1234;
        int c=0;
        int temp=0;
        int r=0;
        while(num>0)
        {
            num=num/10;
            c=c+1;
        }
        while(num >0)
        {
            r=num%10;
            temp=temp+(int)Math.pow(r,c);
            num=num/10;
        }
        System.out.println(temp);
    }
}
