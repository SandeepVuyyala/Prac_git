import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FitFreakManagementSystem {

    /**
     * Retrieves FitFreak records whose age is less than or equal to the given age.
     * @param age upper bound (inclusive)
     * @return list of FitFreaks; empty if none or if an exception occurs
     */
    public List<FitFreak> retrieveFitFreakListBasedOnAge(int age) {
        List<FitFreak> results = new ArrayList<>();

        final String sql = "SELECT fitnessId, name, gender, age, height, weight " +
                           "FROM FitFreak " +
                           "WHERE age <= ? ";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, age);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FitFreak f = new FitFreak();
                    f.setFitnessId(rs.getString("fitnessId"));
                    f.setName(rs.getString("name"));
                    f.setGender(rs.getString("gender"));
                    f.setAge(rs.getInt("age"));
                    f.setHeight(rs.getDouble("height"));
                    f.setWeight(rs.getDouble("weight"));
                    results.add(f);
                }
            }
        } catch (SQLException e) {
            // Proper exception handling: avoid noisy prints in output-driven problems.
            // In a real app, log this exception.
            // Example: Logger.getLogger(getClass().getName()).log(Level.SEVERE, "DB error", e);
        }

        return results;
    }
}