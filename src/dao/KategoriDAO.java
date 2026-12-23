package dao;

import java.sql.SQLException;
import java.util.List;
import model.Kategori;

public interface KategoriDAO {

    List<Kategori> semua() throws SQLException;
}