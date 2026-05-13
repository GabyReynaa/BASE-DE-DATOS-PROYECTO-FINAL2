/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import login.FormMenuPrincipal;
import java.sql.PreparedStatement; 
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author PILARES
 */
public class CLogin {
    
    public void validaUsuario(JTextField usuario, JPasswordField contrasena){
        try{
            ResultSet rs=null; 
            PreparedStatement ps=null; 
            
            clases.CConexion objetoConexion=new clases.CConexion();
            String consulta="select * from usuarios where usuarios.ingresoUsuario = (?) and usuarios.ingresoContraseña=(?);";
            ps=objetoConexion.estableceConexion().prepareStatement(consulta);
            String contra= String.valueOf(contrasena.getPassword());
            ps.setString(1, usuario.getText());
            ps.setString(2, contra);
            
            rs=ps.executeQuery();
            
            if (rs.next()){
                JOptionPane.showMessageDialog(null, "El usuario es correcto");
                FormMenuPrincipal objetoMenu=new FormMenuPrincipal();
                objetoMenu.setVisible(true);
                
            }else {
                JOptionPane.showMessageDialog(null,"El usuario es incorrecto vuela a intenterlo");
            }
            
        }catch(Exception e){
                 JOptionPane.showMessageDialog(null,"ERROR: "+ e.toString());
            
            
        }
    }
    
}
