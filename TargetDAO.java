import java.sql.*;
import java.util.ArrayList;

public class TargetDAO {

    public void simpanTarget(Target t) {

        String sql =
                "INSERT INTO bounty_list(nama_target,harga_bounty) VALUES(?,?)";

        Connection conn =
                DatabaseConnection.getConnection();

        if (conn == null) {

            return;

        }

        try (

                PreparedStatement ps =
                        conn.prepareStatement(sql)

        ) {

            // [UAS] - Bukti Pemahaman
            // PreparedStatement digunakan agar query aman dari SQL Injection

            ps.setString(
                    1,
                    t.getNamaTarget()
            );

            ps.setInt(
                    2,
                    t.getHargaBounty()
            );

            ps.executeUpdate();

            SecurityLogger
                    .getInstance()
                    .catatLog(
                            "Tambah target : "
                                    + t.getNamaTarget()
                    );

        } catch (SQLException e) {

            System.out.println(
                    "Gagal menyimpan data : "
                            + e.getMessage()
            );

        }
    }

    public ArrayList<Target> getAllTarget() {

        ArrayList<Target> data =
                new ArrayList<>();

        String sql =
                "SELECT * FROM bounty_list";

        Connection conn =
                DatabaseConnection.getConnection();

        if (conn == null) {

            return data;

        }

        try (

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql)

        ) {

            while (rs.next()) {

                Target t =
                        new Target();

                t.setId(
                        rs.getInt("id")
                );

                t.setNamaTarget(
                        rs.getString("nama_target")
                );

                t.setHargaBounty(
                        rs.getInt("harga_bounty")
                );

                data.add(t);

            }

        } catch (SQLException e) {

            System.out.println(
                    "Gagal mengambil data : "
                            + e.getMessage()
            );

        }

        return data;
    }
}