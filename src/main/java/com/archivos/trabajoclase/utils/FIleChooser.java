
import javax.swing.JFileChooser;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author krmushin
 */
public class FIleChooser {
    
    private final static JFileChooser file = new JFileChooser();
    
    
    static{
        file.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    
    }
    
    
}
