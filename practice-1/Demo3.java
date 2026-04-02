/* WAP to accept 3 no.from command line argument and display its total and avg. */

class Demo3{
    public static void main(String arg[]){
        int a,b,c,total;
        double avg;
        a=Integer.parseInt(arg[0]);
        b=Integer.parseInt(arg[1]);
        c=Integer.parseInt(arg[2]);
        total= a+b+c;
        avg = total/3.0;
        System.out.println("total of three no:"+total);
        System.out.println("avg of three no:"+avg);
    }
}