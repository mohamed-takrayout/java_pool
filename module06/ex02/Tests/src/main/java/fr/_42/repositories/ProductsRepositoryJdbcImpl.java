package fr._42.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import fr._42.models.Product;

public class ProductsRepositoryJdbcImpl implements ProductsRepository {

    private final DataSource dataSource;

    public ProductsRepositoryJdbcImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Product> findAll() {
        List<Product> productsList = new ArrayList<>();
        String sql = "select * from products;";
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement pst = connection.prepareStatement(sql);
            ResultSet resultSet = pst.executeQuery();
            while (resultSet.next()) {
                Long id = resultSet.getLong("id");
                String name = resultSet.getString("name");
                long price = resultSet.getLong("price");
                Product pr = new Product(id, name, price);
                productsList.add(pr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productsList;
    }

    @Override
    public Optional<Product> findById(Long id) {
        Product product = new Product();
        String sql = "select * from products where id=?";

        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, id);
            ResultSet resultSet = pst.executeQuery();
            resultSet.next();
            product.setId(resultSet.getLong("id"));
            product.setName(resultSet.getString("name"));
            product.setPrice(resultSet.getLong("price"));
            return Optional.of(product);
        } catch (SQLException e) {
            return Optional.empty();
        }
    }

    @Override
    public void update(Product product) {
        String sql = "UPDATE products SET name=? , price=? WHERE id=?";
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, product.getName());
            pst.setLong(2, product.getPrice());
            pst.setLong(3, product.getId());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void save(Product product) {
        String sql = "INSERT INTO products (name, price) VALUES (?,?)";
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, product.getName());
            pst.setLong(2, product.getPrice());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, id);
            pst.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
