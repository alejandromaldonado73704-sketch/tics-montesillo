
package ProgramasS;

/**
 *
 * @author Alejandro
 */
public class i {
   private int n;
   
  

    public i(int n) {
        this.n = n;
    }
   
    
   public void  M(){
     
              if (n % 4 == 0)
            System.out.println("i^" + n + " = 1");
        else if (n % 4 == 1 || n % 4 == -3)
            System.out.println("i^" + n + " = i");
        else if (n % 4 == 2 || n % 4 == -2)
            System.out.println("i^" + n + " = -1");
        else
            System.out.println("i^" + n + " = -i");
               
               
   }
}

