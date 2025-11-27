
package PracticaPelota;

import javax.swing.JFrame;

/**
 *
 * @author ISABEL
 */
public class AplicacionPelota {
  public static void main (String [] args){
      FramePelota x= new FramePelota(); 
      
      x.setSize(500, 500);
      x.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      x.setVisible(true);
     
  }  
}
