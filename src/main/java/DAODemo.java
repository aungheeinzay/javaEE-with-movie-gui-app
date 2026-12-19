
import movieapp.dao.impl.DAO;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MSI
 */
public class DAODemo {
    public static void main(String[] args) {
        DAO dao = DAO.getSingleton();
        DAO another = DAO.getSingleton();
        System.out.println("dao == another "+(dao==another));
        System.out.println("mysql"+ (dao.getConnection()));
    }
}
