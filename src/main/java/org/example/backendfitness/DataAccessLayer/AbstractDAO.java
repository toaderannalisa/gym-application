package org.example.backendfitness.DataAccessLayer;

import org.example.backendfitness.Connection.ConnectionFactory;

import java.lang.reflect.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());
    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        Type superClass = getClass().getGenericSuperclass();
        if (superClass instanceof ParameterizedType) {
            this.type = (Class<T>) ((ParameterizedType) superClass).getActualTypeArguments()[0];
        } else {
            throw new RuntimeException("Missing type parameter.");
        }
    }

    private String getTableName() {
        String name = type.getSimpleName().toLowerCase();
        if (name.equals("utilizator")) return "utilizatori";
        if (name.equals("antrenor")) return "antrenori";
        if (name.equals("tipabonament")) return "tipuri_abonamente";
        if (name.equals("abonamentclient")) return "abonamente_clienti";
        if (name.equals("clasafitness")) return "clase_fitness";
        if (name.equals("programareclasa")) return "programari_clase";
        if (name.equals("produs")) return "produse";
        if (name.equals("comanda")) return "comenzi";
        if (name.equals("detaliicomanda")) return "detalii_comanda";
        if (name.equals("plata")) return "plati";
        return name;
    }

    private String getIdFieldName() {
        String name = type.getSimpleName().toLowerCase();
        if (name.equals("utilizator")) return "user_id";
        if (name.equals("antrenor")) return "antrenor_id";
        if (name.equals("tipabonament")) return "tip_abonament_id";
        if (name.equals("abonamentclient")) return "abonament_id";
        if (name.equals("clasafitness")) return "clasa_id";
        if (name.equals("programareclasa")) return "programare_id";
        if (name.equals("produs")) return "produs_id";
        if (name.equals("comanda")) return "comanda_id";
        if (name.equals("detaliicomanda")) return "detaliu_id";
        if (name.equals("plata")) return "plata_id";
        return "id";
    }

    private String createInsertQuery() {
        StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(getTableName()).append(" (");

        Field[] fields = type.getDeclaredFields();
        List<Field> insertFields = new ArrayList<>();

        String idFieldName = getIdFieldName();

        for (Field field : fields) {
            String fieldName = field.getName();
            // Skip ID field and auto-generated fields
            if (!fieldName.equals(idFieldName)
                    && !fieldName.equals("created_at")
                    && !fieldName.equals("updated_at")
                    && !fieldName.equals("subtotal")) {
                insertFields.add(field);
            }
        }

        for (int i = 0; i < insertFields.size(); i++) {
            sb.append(insertFields.get(i).getName());
            if (i < insertFields.size() - 1) sb.append(", ");
        }
        sb.append(") VALUES (");
        for (int i = 0; i < insertFields.size(); i++) {
            sb.append("?");
            if (i < insertFields.size() - 1) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    private String createUpdateQuery() {
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(getTableName()).append(" SET ");

        Field[] fields = type.getDeclaredFields();
        List<Field> updateFields = new ArrayList<>();

        String idFieldName = getIdFieldName();

        for (Field field : fields) {
            String fieldName = field.getName();
            // Skip ID field and auto-generated fields
            if (!fieldName.equals(idFieldName)
                    && !fieldName.equals("created_at")
                    && !fieldName.equals("subtotal")) {
                updateFields.add(field);
            }
        }

        for (int i = 0; i < updateFields.size(); i++) {
            sb.append(updateFields.get(i).getName()).append("=?");
            if (i < updateFields.size() - 1) sb.append(", ");
        }
        sb.append(" WHERE ").append(getIdFieldName()).append("=?");
        return sb.toString();
    }

    private String createSelectQuery(String field) {
        return "SELECT * FROM " + getTableName() + " WHERE " + field + "=?";
    }

    private String createSelectAllQuery() {
        return "SELECT * FROM " + getTableName();
    }

    // BASIC CRUD OPERATIONS
    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(createSelectAllQuery());
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":findAll " + e.getMessage());
        }
        return list;
    }

    public T findById(int id) {
        T result = null;
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(createSelectQuery(getIdFieldName()));
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            List<T> list = createObjects(resultSet);
            if (!list.isEmpty()) {
                result = list.get(0);
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":findById " + e.getMessage());
        }
        return result;
    }

    public T insert(T t) {
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(createInsertQuery(), Statement.RETURN_GENERATED_KEYS);

            Field[] fields = type.getDeclaredFields();
            int paramIndex = 1;
            String idFieldName = getIdFieldName();

            for (Field field : fields) {
                String fieldName = field.getName();
                // Skip ID field and auto-generated fields
                if (!fieldName.equals(idFieldName)
                        && !fieldName.equals("created_at")
                        && !fieldName.equals("updated_at")
                        && !fieldName.equals("subtotal")) {
                    field.setAccessible(true);
                    Object value = field.get(t);
                    setStatementParameter(statement, paramIndex++, value);
                }
            }

            statement.executeUpdate();
            ResultSet rs = statement.getGeneratedKeys();
            if (rs.next()) {
                // Find the ID field and set its value
                for (Field field : fields) {
                    if (field.getName().equals(idFieldName)) {
                        field.setAccessible(true);
                        field.set(t, rs.getInt(1));
                        break;
                    }
                }
            }

            statement.close();
            connection.close();
            return t;
        } catch (SQLException | IllegalAccessException e) {
            LOGGER.log(Level.WARNING, "DAO:insert " + e.getMessage());
        }
        return null;
    }

    public T update(T t, int id) {
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(createUpdateQuery());

            Field[] fields = type.getDeclaredFields();
            int paramIndex = 1;
            String idFieldName = getIdFieldName();

            for (Field field : fields) {
                String fieldName = field.getName();
                // Skip ID field and auto-generated fields
                if (!fieldName.equals(idFieldName)
                        && !fieldName.equals("created_at")
                        && !fieldName.equals("subtotal")) {
                    field.setAccessible(true);
                    setStatementParameter(statement, paramIndex++, field.get(t));
                }
            }
            statement.setInt(paramIndex, id);
            statement.executeUpdate();

            statement.close();
            connection.close();
            return t;
        } catch (SQLException | IllegalAccessException e) {
            LOGGER.log(Level.WARNING, "DAO:update " + e.getMessage());
        }
        return null;
    }

    public boolean deleteById(int id) {
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement("DELETE FROM " + getTableName() + " WHERE " + getIdFieldName() + "=?");
            statement.setInt(1, id);
            int result = statement.executeUpdate();
            statement.close();
            connection.close();
            return result > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":deleteById " + e.getMessage());
        }
        return false;
    }

    // GENERIC FINDER METHODS
    public List<T> findByField(String fieldName, Object value) {
        List<T> list = new ArrayList<>();
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(createSelectQuery(fieldName));
            setStatementParameter(statement, 1, value);
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":findByField " + e.getMessage());
        }
        return list;
    }

    public List<T> findByFieldWithOrder(String fieldName, Object value, String orderField, String direction) {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + getTableName() + " WHERE " + fieldName + "=? ORDER BY " + orderField + " " + direction;
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            setStatementParameter(statement, 1, value);
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":findByFieldWithOrder " + e.getMessage());
        }
        return list;
    }

    // USER-SPECIFIC METHODS
    public List<T> findByUserId(int userId) {
        return findByFieldWithOrder("user_id", userId, "data_comanda", "DESC");
    }

    // STATUS-SPECIFIC METHODS
    public List<T> findByStatus(String status) {
        return findByFieldWithOrder("status", status, "data_comanda", "DESC");
    }

    public List<String> getAllStatuses(String statusField) {
        List<String> statuses = new ArrayList<>();
        String query = "SELECT DISTINCT " + statusField + " FROM " + getTableName() + " WHERE " + statusField + " IS NOT NULL ORDER BY " + statusField;

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                statuses.add(resultSet.getString(statusField));
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":getAllStatuses " + e.getMessage());
        }
        return statuses;
    }

    public boolean updateStatus(int id, String status) {
        String query = "UPDATE " + getTableName() + " SET status = ? WHERE " + getIdFieldName() + " = ?";

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, status);
            statement.setInt(2, id);
            int rowsAffected = statement.executeUpdate();
            statement.close();
            connection.close();
            return rowsAffected > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":updateStatus " + e.getMessage());
            return false;
        }
    }

    // DATE RANGE METHODS
    public List<T> findByDateRange(Date startDate, Date endDate, String dateField) {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + getTableName() + " WHERE " + dateField + " BETWEEN ? AND ? ORDER BY " + dateField + " DESC";

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setTimestamp(1, new Timestamp(startDate.getTime()));
            statement.setTimestamp(2, new Timestamp(endDate.getTime()));
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":findByDateRange " + e.getMessage());
        }
        return list;
    }

    // PRODUCT-SPECIFIC METHODS
    public List<T> findActiveProducts() {
        String query = "SELECT * FROM " + getTableName() + " WHERE activ = true ORDER BY nume";
        return executeQuery(query);
    }

    public List<T> findProductsInStock() {
        String query = "SELECT * FROM " + getTableName() + " WHERE activ = true AND stoc > 0 ORDER BY nume";
        return executeQuery(query);
    }

    public List<T> findByCategory(String category) {
        return findByField("categorie", category);
    }

    public List<T> findByCategoryAndInStock(String category) {
        String query = "SELECT * FROM " + getTableName() + " WHERE categorie = ? AND activ = true AND stoc > 0 ORDER BY nume";
        return executeQueryWithParam(query, category);
    }

    public List<T> findWithLowStock(int threshold) {
        String query = "SELECT * FROM " + getTableName() + " WHERE activ = true AND stoc <= ? AND stoc > 0 ORDER BY stoc ASC";
        return executeQueryWithParam(query, threshold);
    }

    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        String query = "SELECT DISTINCT categorie FROM " + getTableName() + " WHERE categorie IS NOT NULL ORDER BY categorie";

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                categories.add(resultSet.getString("categorie"));
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":getAllCategories " + e.getMessage());
        }
        return categories;
    }

    public boolean isProductAvailable(int productId, int quantity) {
        String query = "SELECT stoc FROM " + getTableName() + " WHERE " + getIdFieldName() + " = ? AND activ = true";

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, productId);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int availableStock = resultSet.getInt("stoc");
                statement.close();
                connection.close();
                return availableStock >= quantity;
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":isProductAvailable " + e.getMessage());
        }
        return false;
    }

    // STOCK MANAGEMENT METHODS
    public boolean updateStock(int productId, int newStock) {
        String query = "UPDATE " + getTableName() + " SET stoc = ? WHERE " + getIdFieldName() + " = ?";
        return executeUpdateWithParams(query, newStock, productId);
    }

    public boolean increaseStock(int productId, int quantity) {
        String query = "UPDATE " + getTableName() + " SET stoc = stoc + ? WHERE " + getIdFieldName() + " = ?";
        return executeUpdateWithParams(query, quantity, productId);
    }

    public boolean decreaseStock(int productId, int quantity) {
        String query = "UPDATE " + getTableName() + " SET stoc = stoc - ? WHERE " + getIdFieldName() + " = ? AND stoc >= ?";
        return executeUpdateWithParams(query, quantity, productId, quantity);
    }

    public boolean toggleActive(int id, boolean active) {
        String activeField = type.getSimpleName().toLowerCase().equals("produs") ? "activ" :
                type.getSimpleName().toLowerCase().equals("clasafitness") ? "activa" : "activ";
        String query = "UPDATE " + getTableName() + " SET " + activeField + " = ? WHERE " + getIdFieldName() + " = ?";
        return executeUpdateWithParams(query, active, id);
    }

    // ORDER DETAILS SPECIFIC METHODS
    public List<T> findByOrderId(int orderId) {
        return findByField("comanda_id", orderId);
    }

    public List<T> findByProductId(int productId) {
        return findByField("produs_id", productId);
    }

    // FINANCIAL CALCULATIONS
    public BigDecimal getTotalSalesByPeriod(Date startDate, Date endDate) {
        BigDecimal total = BigDecimal.ZERO;
        String query = "SELECT SUM(total) as total_sales FROM " + getTableName() +
                " WHERE data_comanda BETWEEN ? AND ? AND status != 'anulata'";

        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setTimestamp(1, new Timestamp(startDate.getTime()));
            statement.setTimestamp(2, new Timestamp(endDate.getTime()));
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                BigDecimal result = resultSet.getBigDecimal("total_sales");
                if (result != null) {
                    total = result;
                }
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":getTotalSalesByPeriod " + e.getMessage());
        }
        return total;
    }

    // HELPER METHODS
    private List<T> executeQuery(String query) {
        List<T> list = new ArrayList<>();
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":executeQuery " + e.getMessage());
        }
        return list;
    }

    private List<T> executeQueryWithParam(String query, Object param) {
        List<T> list = new ArrayList<>();
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            setStatementParameter(statement, 1, param);
            ResultSet resultSet = statement.executeQuery();
            list = createObjects(resultSet);
            statement.close();
            connection.close();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":executeQueryWithParam " + e.getMessage());
        }
        return list;
    }

    private boolean executeUpdateWithParams(String query, Object... params) {
        try {
            Connection connection = ConnectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);

            for (int i = 0; i < params.length; i++) {
                setStatementParameter(statement, i + 1, params[i]);
            }

            int rowsAffected = statement.executeUpdate();
            statement.close();
            connection.close();
            return rowsAffected > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + ":executeUpdateWithParams " + e.getMessage());
            return false;
        }
    }

    private void setStatementParameter(PreparedStatement stmt, int index, Object value) throws SQLException {
        if (value == null) {
            stmt.setObject(index, null);
        } else if (value instanceof Integer) {
            stmt.setInt(index, (Integer) value);
        } else if (value instanceof BigDecimal) {
            stmt.setBigDecimal(index, (BigDecimal) value);
        } else if (value instanceof java.util.Date) {
            stmt.setTimestamp(index, new Timestamp(((java.util.Date) value).getTime()));
        } else if (value instanceof Time) {
            stmt.setTime(index, (Time) value);
        } else if (value instanceof Boolean) {
            stmt.setBoolean(index, (Boolean) value);
        } else if (value instanceof Double) {
            stmt.setDouble(index, (Double) value);
        } else if (value.getClass().isEnum()) {
            stmt.setString(index, value.toString());
        } else {
            stmt.setString(index, value.toString());
        }
    }

    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<>();
        try {
            while (resultSet.next()) {
                T instance = type.getDeclaredConstructor().newInstance();
                for (Field field : type.getDeclaredFields()) {
                    field.setAccessible(true);
                    String fieldName = field.getName();

                    try {
                        Class<?> fieldType = field.getType();
                        Object value = null;

                        if (fieldType.equals(int.class) || fieldType.equals(Integer.class)) {
                            int intValue = resultSet.getInt(fieldName);
                            if (!resultSet.wasNull()) {
                                value = intValue;
                            } else if (fieldType.equals(Integer.class)) {
                                value = null;
                            } else {
                                value = 0;
                            }
                        } else if (fieldType.equals(double.class) || fieldType.equals(Double.class)) {
                            double doubleValue = resultSet.getDouble(fieldName);
                            if (!resultSet.wasNull()) {
                                value = doubleValue;
                            } else if (fieldType.equals(Double.class)) {
                                value = null;
                            } else {
                                value = 0.0;
                            }
                        } else if (fieldType.equals(String.class)) {
                            value = resultSet.getString(fieldName);
                        } else if (fieldType.equals(Date.class)) {
                            java.sql.Timestamp timestamp = resultSet.getTimestamp(fieldName);
                            if (timestamp != null) {
                                value = new Date(timestamp.getTime());
                            }
                        } else if (fieldType.equals(Time.class)) {
                            value = resultSet.getTime(fieldName);
                        } else if (fieldType.equals(Boolean.class) || fieldType.equals(boolean.class)) {
                            boolean boolValue = resultSet.getBoolean(fieldName);
                            if (!resultSet.wasNull()) {
                                value = boolValue;
                            } else if (fieldType.equals(Boolean.class)) {
                                value = null;
                            } else {
                                value = false;
                            }
                        } else if (fieldType.equals(BigDecimal.class)) {
                            value = resultSet.getBigDecimal(fieldName);
                        }

                        if (value != null || !fieldType.isPrimitive()) {
                            field.set(instance, value);
                        }
                    } catch (SQLException e) {
                        LOGGER.log(Level.WARNING, "Field " + fieldName + " not found in result set");
                    }
                }
                list.add(instance);
            }
        } catch (SQLException | InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:createObjects " + e.getMessage());
        }
        return list;
    }

    public String[][] listOfObject(List<T> list) {
        if (list.isEmpty()) return new String[0][0];
        String[][] result = new String[list.size()][type.getDeclaredFields().length];
        try {
            for (int i = 0; i < list.size(); i++) {
                T obj = list.get(i);
                Field[] fields = type.getDeclaredFields();
                for (int j = 0; j < fields.length; j++) {
                    fields[j].setAccessible(true);
                    result[i][j] = String.valueOf(fields[j].get(obj));
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}