import java.sql.*;

public class InventoryManager {

    public void addProduct(String name, double price, int quantity) {
        String sql = "INSERT INTO products(name, price, quantity) VALUES(?,?,?)";
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, quantity);
            pstmt.executeUpdate();
            System.out.println("\n[+] Product saved to database.");

        } catch (SQLException e) {
            System.err.println("Error saving: " + e.getMessage());
        }
    }

    public void displayProducts() {
        String sql = "SELECT * FROM products";
        try (Connection conn = DatabaseHelper.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n======================= CURRENT STOCK =======================");
            boolean empty = true;
            while (rs.next()) {
                empty = false;
                Product p = new Product(
                        rs.getInt("id"), rs.getString("name"),
                        rs.getDouble("price"), rs.getInt("quantity")
                );
                System.out.println(p);
            }
            if (empty) System.out.println("   (No items in inventory yet)");
            System.out.println("=============================================================");

        } catch (SQLException e) {
            System.err.println("Error reading: " + e.getMessage());
        }
    }

    public void updateStock(int id, int newQuantity) {
        String sql = "UPDATE products SET quantity = ? WHERE id = ?";
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newQuantity);
            pstmt.setInt(2, id);
            int affected = pstmt.executeUpdate();

            if (affected > 0) System.out.println("\n[+] Stock updated!");
            else System.out.println("\n[-] Error: No product found with ID " + id);

        } catch (SQLException e) {
            System.err.println("Error updating: " + e.getMessage());
        }
    }
}