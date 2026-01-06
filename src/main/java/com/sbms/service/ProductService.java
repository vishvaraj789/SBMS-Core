package com.sbms.service;

import com.sbms.model.Product;
import com.sbms.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductService {

    /* ===================== INSERT (SINGLE) ===================== */
    public void addProduct(Product product) {

        String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getStock());

            ps.executeUpdate();
            System.out.println("Product added successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /* ===================== INSERT (BATCH) ===================== */
    public void addProductsBatch(List<Product> productList) {

        String sql = "INSERT INTO products (name, price, stock) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (Product p : productList) {
                ps.setString(1, p.getName());
                ps.setDouble(2, p.getPrice());
                ps.setInt(3, p.getStock());
                ps.addBatch();
            }

            ps.executeBatch();
            System.out.println("Batch insert completed");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /* ===================== UPDATE ===================== */
    public boolean updateProduct(int id, double newPrice, int newStock) {

        String sql = "UPDATE products SET price = ?, stock = ? WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newPrice);
            ps.setInt(2, newStock);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /* ===================== DELETE ===================== */
    public boolean deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /* ===================== SELECT ALL ===================== */
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    /* ===================== PAGINATION ===================== */
    public List<Product> getProductsPage(int page, int pageSize) {

        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products LIMIT ? OFFSET ?";

        int offset = (page - 1) * pageSize;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    /* ===================== COUNT ===================== */
    public int getProductCount() {

        String sql = "SELECT COUNT(*) FROM products";
        

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    /* ===================== EMPTY CHECK ===================== */
    public boolean isEmpty() {
        return getProductCount() == 0;
    }
}
