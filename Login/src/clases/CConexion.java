/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.SQLException;

/**
 *
 * @author PILARES
 */
public class CConexion {
    Connection conectar;
    //Aqui vamos a poner las variables que están en MYSQL
    
    String usuario="root";
    String contrasenia="123456";
    String bd="codigoedc";
    String ip="localhost";
    String puerto="3306";
    
    String cadena= "jdbc:mysql://"+ip+":"+puerto+"/"+bd;
    
    //Después creamos el metodo para la clase para la parte de la conexion, algunos métodos están en otros archivos
    public Connection estableceConexion(){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            conectar=DriverManager.getConnection(cadena, usuario, contrasenia);
            JOptionPane.showMessageDialog(null, "Se conecto exitosamente a la BD");
                    
        }catch (ClassNotFoundException | SQLException e){
            JOptionPane.showMessageDialog(null,"Problemas de conexion"+ e.toString());
        }
        return conectar;
    }
    
    
}
