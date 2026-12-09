package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main{
    static Connection con;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try{
            con = DBConnection.getConnection();
            if(con!=null){
                System.out.println("Connection is done");
            }
            boolean flag = true;
            while(flag){
                System.out.println("--- Product Management");
                System.out.println("1. Add Product");
                System.out.println("2. Update Product");
                System.out.println("3. Remove Product By Id");
                System.out.println("4. Search Product");
                System.out.println("5. Show All Products");
                System.out.println("6. Exit");
                System.out.println("Enter Option : ");
                int opt = sc.nextInt();
                if(opt==1){
                    int id = sc.nextInt();
                    sc.nextLine();
                    String name = sc.nextLine();
                    String city = sc.nextLine();
                    int quantity = sc.nextInt();
                    Product product = new Product(id,name,city,quantity);
                    addProduct(product);
                }else if(opt==2){
//                    System.out.println("Enter the Product Id to update : ");
//                    int id = sc.nextInt();
//                    System.out.println("Enter New Quantity : ");
//                    int quantity = sc.nextInt();
//                    updateProduct(id,quantity);
                    System.out.println("Enter the Product Id to update : ");
                    int id = sc.nextInt();
                    System.out.println("Enter New City : ");
                    String city = sc.next();
                    updateProductUsingProcedure(id,city);
                }else if(opt==3){
                    System.out.println("Enter Product Id we wants to remove : ");
                    int id = sc.nextInt();
                    removeProductById(id);
                }else if(opt==4){
                    //searchProduct(1);
                    Product p = getProductByIdUsingProcedure(4);
                    if(p==null){
                        System.out.println("No Product is available based on the given Id");
                    }else {
                        System.out.println(p.getId() + "--" + p.getName() + "--" + p.getCity() + "--" + p.getQuantity());
                    }
                }else if(opt==5){
                    showProducts();
                }else if(opt==6){
                    System.out.println("Exit");
                    flag = false;
                }
            }

        } catch (SQLException e) {
            System.out.println("Connection is not done");
        }
    }
    public static void addProduct(Product product){
        String sql = "insert into product values (?,?,?,?)";
        try {
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setInt(1,product.getId());
            prep.setString(2,product.getName());
            prep.setString(3,product.getCity());
            prep.setInt(4,product.getQuantity());
            int f = prep.executeUpdate();
            System.out.println(f==1?"Product Added":"Product Not Added");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void updateProduct(int id,int quantity){
        String sql = "update product set quantity = ? where id = ?";
        try{
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setInt(1,quantity);
            prep.setInt(2,id);

            int f = prep.executeUpdate();
            System.out.println(f==1?"Updated Successfully":"Process Failed");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void removeProductById(int id){
        String sql = "delete from product where id = ?";
        try{
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setInt(1,id);

            int f = prep.executeUpdate();
            System.out.println(f==1?"Deleted Successfully":"Record Not presented");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void searchProduct(int id){
//        String sql = "";
//        while(true){
//            System.out.println("1. Search By Id");
//            System.out.println("2. Search By Name");
//            System.out.println("3. Search By City");
//            System.out.println("4. Search By Quantity");
//            System.out.println("Enter choice");
//            int choice = sc.nextInt();
//        }
//        try{
//            PreparedStatement prep = con.prepareStatement(sql);
//            prep.setInt(1,id);
//            ResultSet rs = prep.executeQuery();
//            while(rs.next()){
//                System.out.println("Id : "+rs.getInt("id")+" | Name : "+rs.getString("name")+" | City : "+rs.getString("city")+" | Quantity : "+rs.getInt("quantity"));
//            }
//            rs.close();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
        String sql = "select * from product where id =?";
        try{
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setInt(1,id);
            ResultSet rs = prep.executeQuery();
            while(rs.next()){
                System.out.println("Id : "+rs.getInt("id")+" | Name : "+rs.getString("name")+" | City : "+rs.getString("city")+" | Quantity : "+rs.getInt("quantity"));
            }
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Product getProductByIdUsingProcedure(int id) throws SQLException {

        String sql = "{CALL search_product_by_id(?)}";

        try (CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);

            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {

                    return new Product(rs.getInt("id"), rs.getString("name"), rs.getString("city"), rs.getInt("quantity"));
                }
            }
        }

        return null;
    }

    public static void updateProductUsingProcedure(int id,String city){
        String sql = "{CALL update_product_by_id(?,?)}";

        try (CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);
            cs.setString(2,city);
            int f = cs.executeUpdate();
            if (f==1) {
                System.out.println("Product Updated Successfully");
            }else{
                System.out.println("Product Not Updated");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void showProducts(){
        String sql = "select * from product";
        try {
            PreparedStatement prep = con.prepareStatement(sql);
            ResultSet rs = prep.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt("id")+"--"+rs.getString("name")+"--"+rs.getString("city")+"--"+rs.getInt("quantity"));
            }
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}