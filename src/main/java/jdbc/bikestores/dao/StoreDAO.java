package jdbc.bikestores.dao;

import jdbc.bikestores.entities.Store;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StoreDAO {

    private final Connection conn;

    public StoreDAO(Connection conn) {
        this.conn = conn;
    }

    // ================= CREATE =================

    public boolean addStore(Store store) throws SQLException {
        String sql = "INSERT INTO stores(name, address, phone) VALUES(?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, store.getName());
            ps.setString(2, store.getAddress());
            ps.setString(3, store.getPhone());

            return ps.executeUpdate() > 0;
        }
    }

    // ================= READ ALL =================

    public List<Store> getAllStore() throws SQLException {
        List<Store> stores = new ArrayList<>();
        String sql = "SELECT * FROM stores";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                stores.add(map(rs));
            }
        }

        return stores;
    }

    // ================= READ BY ID =================

    public Store getStoreById(int storeId) throws SQLException {
        String sql = "SELECT * FROM stores WHERE store_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, storeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        }

        return null;
    }

    // ================= SEARCH =================

    public List<Store> searchStore(String keyword) throws SQLException {
        List<Store> stores = new ArrayList<>();
        String sql = """
                SELECT * 
                FROM stores
                WHERE name LIKE ?
                   OR address LIKE ?
                   OR phone LIKE ?
                """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String value = "%" + keyword + "%";

            ps.setString(1, value);
            ps.setString(2, value);
            ps.setString(3, value);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    stores.add(map(rs));
                }
            }
        }

        return stores;
    }

    // ================= UPDATE =================

    public boolean updateStore(Store store) throws SQLException {
        String sql = "UPDATE stores SET name = ?, address = ?, phone = ? WHERE store_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, store.getName());
            ps.setString(2, store.getAddress());
            ps.setString(3, store.getPhone());
            ps.setInt(4, store.getStoreID());

            return ps.executeUpdate() > 0;
        }
    }

    // ================= DELETE =================

    public boolean deleteStore(int storeId) throws SQLException {
        String sql = "DELETE FROM stores WHERE store_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, storeId);

            return ps.executeUpdate() > 0;
        }
    }

    // ================= CHECK EXISTENCE =================

    public boolean existsStore(int storeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM stores WHERE store_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, storeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean existsStoreName(String name) throws SQLException {
        String sql = "SELECT COUNT(*) FROM stores WHERE name = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean existsAddress(String address) throws SQLException {
        String sql = "SELECT COUNT(*) FROM stores WHERE address = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, address);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean existsPhone(String phone) throws SQLException {
        String sql = "SELECT COUNT(*) FROM stores WHERE phone = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean isStoreInUse(int storeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM staffs WHERE store_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, storeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // ================= MAP RESULTSET TO ENTITY =================

    private Store map(ResultSet rs) throws SQLException {
        Store store = new Store();
        store.setStoreID(rs.getInt("store_id"));
        store.setName(rs.getString("name"));
        store.setAddress(rs.getString("address"));
        store.setPhone(rs.getString("phone"));

        return store;
    }
}