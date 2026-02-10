
package Tema_1IDE;

/**
 *
 * @author Alejandro
 */
public class Function {
    private double x1,x2,x3,x4;
    private double y1,y2,y3,y4;

    public Function(double x1, double x2, double x3, double x4, double y1, double y2, double y3, double y4) {
        this.x1 = x1;
        this.x2 = x2;
        this.x3 = x3;
        this.x4 = x4;
        this.y1 = y1;
        this.y2 = y2;
        this.y3 = y3;
        this.y4 = y4;
    }
   

   
    
    public double p1(){
      return Math.sqrt(Math.pow(x2-x1,2) + Math.pow(y2-y1, 2)) ;
    }
    
    public double p2(){
       
             return Math.sqrt((x3-x2)*(x3-x2) + (y3-y2)*(y3-y2)) ;
    }
    
    public double p3(){
              return Math.sqrt((x4-x3)*(x4-x3) + (y4-y3)*(y4-y3)) ;

    }
    
    

   

  
    

    
    
}
