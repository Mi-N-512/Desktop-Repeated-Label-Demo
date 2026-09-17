/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package checkpoint1lu5pg93;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Checkpoint1lu5pg93 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String name;
        name = JOptionPane.showInputDialog ("Type in the name of your bissness");
        for(int count = 10; count <=20; count = count +1)
        {
            System.out.println(name + "");
            
            //math class important random between numbers 
            Math.random();
           int randnum = (int) (Math.random() * (20-15+1) + 15);
           System.out.println(randnum);
          
          
           
            
        }
       
        
        
        
    }
    
}
