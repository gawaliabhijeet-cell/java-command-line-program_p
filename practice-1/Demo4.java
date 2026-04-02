/* 
WAP to calculate simple interest of an emp. for pricenciple (p),for no.of years and at rate of intersest(r) 
useing command line argument.

si= p*r*n/100
*/

 class Demo4 {
    public static void main(String arg[]){
        double si,p,n,r;
        p=Double.parseDouble(arg[0]);
        n=Double.parseDouble(arg[1]);
        r=Double.parseDouble(arg[2]);
        si=p*r*n/100;
        System.out.println("simple interest:"+si);
    }
    
}