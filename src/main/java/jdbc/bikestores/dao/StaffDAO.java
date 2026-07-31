package jdbc.bikestores.dao;


import jdbc.bikestores.entities.Staff;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    private final Connection conn;

    public StaffDAO(Connection conn) {
        this.conn = conn;
    }

// CREATE

    public boolean addStaff(Staff staff) throws SQLException {

        String sql =
                "INSERT INTO staffs(name, role, email, phone, store_id) VALUES(?,?,?,?,?)";


        try(PreparedStatement ps =
                    conn.prepareStatement(sql)) {
            ps.setString(1, staff.getName());
            ps.setString(2, staff.getRole());
            ps.setString(3, staff.getEmail());
            ps.setString(4, staff.getPhone());
            ps.setInt(5, staff.getStoreID());
            int row =
                    ps.executeUpdate();
            return row > 0;

        }
    }

// READ ALL

    public List<Staff> getAllStaff() throws SQLException {

        List<Staff> staffs = new ArrayList<>();

        String sql = "SELECT * FROM staffs";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                staffs.add(map(rs));
            }
        }

        return staffs;
    }

// READ BY ID

    public Staff getStaffById(int staffId) throws SQLException {

        String sql =
                "SELECT * FROM staffs WHERE staff_id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, staffId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return map(rs);
                }
            }
        }

        return null;
    }

// SEARCH

    public List<Staff> searchStaff(
            String name,
            String role,
            Integer storeId)
            throws SQLException {

        List<Staff> staffs = new ArrayList<>();

        String sql =
                "SELECT * FROM staffs " +
                        "WHERE name LIKE ? " +
                        "AND role LIKE ? " +
                        "AND (? IS NULL OR store_id=?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ps.setString(2, "%" + role + "%");
            ps.setObject(3, storeId);
            ps.setObject(4, storeId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    staffs.add(map(rs));
                }
            }
        }

        return staffs;
    }

// UPDATE

    public boolean updateStaff(int id,Staff staff)
            throws SQLException {

        String sql =
                "UPDATE staffs " +
                        "SET name=?, role=?, email=?, phone=?, store_id=? " +
                        "WHERE staff_id= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, staff.getName());
            ps.setString(2, staff.getRole());
            ps.setString(3, staff.getEmail());
            ps.setString(4, staff.getPhone());
            ps.setObject(5, staff.getStoreID());
            ps.setInt(6, id);

            return ps.executeUpdate() > 0;
        }
    }

// DELETE

    public boolean deleteStaff(int staffId)
            throws SQLException {

        String sql =
                "DELETE FROM staffs WHERE staff_id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, staffId);

            return ps.executeUpdate() > 0;
        }
    }


    public boolean existsStaff(int staffId)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM staffs WHERE staff_id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, staffId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean existsEmail(String email)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM staffs WHERE email=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    public boolean existsPhone(String phone)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM staffs WHERE phone=?";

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

    public boolean existsStore(int storeId)
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM stores WHERE store_id=?";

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

    public boolean isStaffInUse(int staffId)
            throws SQLException {

        return false;
    }

// MAP RESULTSET TO ENTITY

    private Staff map(ResultSet rs)
            throws SQLException {

        Staff staff = new Staff();

        staff.setStaffID(rs.getInt("staff_id"));
        staff.setName(rs.getString("name"));
        staff.setRole(rs.getString("role"));
        staff.setEmail(rs.getString("email"));
        staff.setPhone(rs.getString("phone"));
        staff.setStoreID((Integer) rs.getObject("store_id"));

        return staff;
    }

}
