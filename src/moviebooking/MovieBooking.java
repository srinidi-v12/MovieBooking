/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package moviebooking;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.*;
/**
 *
 * @author Sowmiya
 */
public class MovieBooking {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/moviebooking","root","iksrini@12");
            System.out.println(con);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MovieBooking.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MovieBooking.class.getName()).log(Level.SEVERE, null, ex);
        }
         Home form = new Home();
        form.setVisible(true);
    }
    
}
