import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class OrderDAO {

    public static void saveOrder(
            String customerName,
            String itemName,
            int quantity
    ) {

        String sql =
                "INSERT INTO orders(customer_name, item_name, quantity) " +
                        "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customerName);
            ps.setString(2, itemName);
            ps.setInt(3, quantity);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void sortOrdersByQuantity() {

        String sql = "SELECT * FROM orders ORDER BY quantity DESC";

        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("customer_name") + " | " +
                                rs.getString("item_name") + " | " +
                                rs.getInt("quantity")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
public static void deleteOrderById(int id) {

    String sql = "DELETE FROM orders WHERE id = ?";

    try (Connection conn = DBConnection.connect();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Order deleted from table");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}


