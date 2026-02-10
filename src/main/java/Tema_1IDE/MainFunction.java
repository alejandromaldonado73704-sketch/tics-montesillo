
package Tema_1IDE;


public class MainFunction {
    public static void main(String[] args) {
        Function f=new Function(0,0.25,0.5,0.75,0,0.0625,0.25,0.5625);
        
       System.out.println("p1: "+ f.p1( ));
       System.out.println("p2: "+ f.p2( ));
       System.out.println("p3: "+ f.p3( ));
       System.out.println("Resulatdo final: "+ f.p1() + f.p2() + f.p3());
    }
     
}
   
