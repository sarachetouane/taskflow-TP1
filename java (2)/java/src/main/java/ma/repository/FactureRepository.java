package ma.repository;

import ma.entities.classes.Facture;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static ma.conf.DbConnection.getConnection;


public class FactureRepository {

    public void save(Facture f) throws SQLException {
        if (f.getIdFacture() != null && existsById(f.getIdFacture())) {
            String updateSQL = "UPDATE facture SET totaleFacture=?, totalePaye=?, reste=?, statut=?, dateFacture=?, idDM=? WHERE idFacture=?";
            try (PreparedStatement ps = getConnection().prepareStatement(updateSQL)) {
                ps.setDouble(1, f.getTotaleFacture());
                ps.setDouble(2, f.getTotalePaye());
                ps.setDouble(3, f.getReste());
                ps.setString(4, f.getStatut());
                if (f.getDateFacture() != null) ps.setTimestamp(5, Timestamp.valueOf(f.getDateFacture()));
                else ps.setNull(5, Types.TIMESTAMP);
                if (f.getIdDM() != null) ps.setLong(6, f.getIdDM());
                else ps.setNull(6, Types.BIGINT);
                ps.setLong(7, f.getIdFacture());
                ps.executeUpdate();
            }
        } else {
            String insertSQL = "INSERT INTO facture (totaleFacture, totalePaye, reste, statut, dateFacture, idDM) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = getConnection().prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
                ps.setDouble(1, f.getTotaleFacture());
                ps.setDouble(2, f.getTotalePaye());
                ps.setDouble(3, f.getReste());
                ps.setString(4, f.getStatut());
                if (f.getDateFacture() != null) ps.setTimestamp(5, Timestamp.valueOf(f.getDateFacture()));
                else ps.setNull(5, Types.TIMESTAMP);
                if (f.getIdDM() != null) ps.setLong(6, f.getIdDM());
                else ps.setNull(6, Types.BIGINT);

                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        f.setIdFacture(keys.getLong(1));
                    }
                }
            }
        }
    }

    public Facture findById(long id) throws SQLException {
        String sql = "SELECT * FROM facture WHERE idFacture=?";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Timestamp ts = rs.getTimestamp("dateFacture");
                    LocalDateTime date = (ts != null) ? ts.toLocalDateTime() : null;
                    Long iddm = rs.getObject("idDM") == null ? null : rs.getLong("idDM");
                    return new Facture(
                            rs.getLong("idFacture"),
                            rs.getDouble("totaleFacture"),
                            rs.getDouble("totalePaye"),
                            rs.getDouble("reste"),
                            rs.getString("statut"),
                            date,
                            iddm
                    );
                }
            }
        }
        return null;
    }

    public List<Facture> findAll() throws SQLException {
        List<Facture> list = new ArrayList<>();
        String sql = "SELECT * FROM facture";
        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("dateFacture");
                LocalDateTime date = (ts != null) ? ts.toLocalDateTime() : null;
                Long iddm = rs.getObject("idDM") == null ? null : rs.getLong("idDM");
                list.add(new Facture(
                        rs.getLong("idFacture"),
                        rs.getDouble("totaleFacture"),
                        rs.getDouble("totalePaye"),
                        rs.getDouble("reste"),
                        rs.getString("statut"),
                        date,
                        iddm
                ));
            }
        }
        return list;
    }

    public void deleteById(long id) throws SQLException {
        String sql = "DELETE FROM facture WHERE idFacture=?";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
    public List<Facture> getFacturesNonPayees() throws Exception {
        FactureRepository repo = new FactureRepository();
        LocalDateTime oneMonthAgo = LocalDateTime.now().minusMonths(1);

        return repo.findAll().stream()
                .filter(f -> "NON_PAYE".equalsIgnoreCase(f.getStatut())
                        && f.getDateFacture().isBefore(oneMonthAgo))
                .collect(Collectors.toList());
    }
    public boolean existsById(Long id) throws SQLException {
        if (id == null) return false;
        String sql = "SELECT 1 FROM facture WHERE idFacture=?";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
