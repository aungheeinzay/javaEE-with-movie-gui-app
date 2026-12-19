//
//import com.mysql.cj.xdevapi.Result;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.util.ArrayList;
//import newpackage.model.Item;
///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//
///**
// *
// * @author MSI
// */
//public class ItemDao {
//    DAO dao = DAO.getSingleton();
//    Connection con = dao.getConnection();
//      ArrayList<Item> getALlItem()
//   {
//    ArrayList<Item> items = new ArrayList();
//    
//    String sql ="SELECT*FROM items";
//
// 
//
//   
//        try(Statement statement  = con.createStatement())
//    {
//    ResultSet resultSet = statement.executeQuery(sql);
//    while(resultSet.next()){
//    int id = resultSet.getInt("id");
//    String name = resultSet.getString("name");
//    String category = resultSet.getString("category");
//    float price = resultSet.getFloat("price");
//    int qty = resultSet.getInt("qty");
//    items.add(new Item(id,name,category,price,qty));
//    }
//    }
//    catch(SQLException ex)
//    {
//    ex.printStackTrace();
//    }
//        return items;
//   }
//      
//      
//    boolean saveItem(Item item)  
//    {
//        String sql ="INSERT INTO items(name,category,price,qty)"
//                + "VALUES(?,?,?,?);";
//        try(PreparedStatement stmt = con.prepareStatement(sql);)
//        {
//            stmt.setString(1, item.name());
//            stmt.setString(2,item.Category());
//            stmt.setFloat(3,item.price());
//            stmt.setInt(4,item.qty());
//            
//            int row =stmt.executeUpdate();
//            return row>0;
//        }
//        catch(SQLException ex)
//        {
//            ex.printStackTrace();
//        }
//        return false;
//    }
//   
//    boolean updateItem(Item item) {
//    String sql = "UPDATE items SET name = ?, category = ?, "
//               + "price = ?, qty = ? WHERE id = ?";
//
//    try (PreparedStatement stmt = con.prepareStatement(sql)) {
//
//        stmt.setString(1, item.name());
//        stmt.setString(2, item.Category());
//        stmt.setFloat(3, item.price());
//        stmt.setInt(4, item.qty());
//        stmt.setInt(5, item.id());
//
//        int row = stmt.executeUpdate();
//        return row > 0;
//
//    } catch (SQLException ex) {
//        ex.printStackTrace();
//    }
//
//    return false;
//}
//    boolean deleteItem(int id) {
//    String sql = "DELETE FROM items WHERE id = ?";
//
//    try (PreparedStatement stmt = con.prepareStatement(sql)) {
//
//        stmt.setInt(1, id);
//
//        int row = stmt.executeUpdate();
//        return row > 0;
//
//    } catch (SQLException ex) {
//        ex.printStackTrace();
//    }
//
//    return false;
//}
//       public static void main(String[] args) {
//           ItemDao itemDao = new ItemDao();
//        ArrayList<Item> items = itemDao.getALlItem();
//     items.forEach(System.out::println);
//     
//     Item newItem = new Item(0,"TestItem\'","Test",12.3F,100);
//     itemDao.saveItem(newItem);
//     
//     Item updatedItem = new Item(1, "Apple", "Fruit", 150.0F, 50);
//
//boolean success = itemDao.updateItem(updatedItem);
//
//System.out.println(success);
//
//boolean isDeleted = itemDao.deleteItem(1);
//
//System.out.println(isDeleted);
//    }
//}
//    