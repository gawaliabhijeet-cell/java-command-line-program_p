/*
 WAP to accept two number  and interchange them using command line argument.
*/

class Demo5 {
    public static void main(String arg[]){
        int a,b,temp;
        a=Integer.parseInt(arg[0]);
        b=Integer.parseInt(arg[1]);
        temp=a;
        a=b;
        b=temp;
        System.out.println("a:"+a);
        System.out.println("b:"+b);
    }
}