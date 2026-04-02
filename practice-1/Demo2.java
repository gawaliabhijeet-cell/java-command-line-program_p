/* WAP to calculate area and perimeter of circle usingcommand line arguments.
p => 2*3.14*r
a => 3.14*r*r
*/

 class Demo2 {
    public static void main(String arg[]){
        double r,p,a;
        r=Double.parseDouble(arg[0]);
        p= 2*3.14*r;
        a=3.14*r*r;
        System.out.println("perimeter of circle:"+p);
        System.out.println("area of circle:"+a);
    }
}
