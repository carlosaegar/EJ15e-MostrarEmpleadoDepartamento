package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";


        String sql = "SELECT e.NOMBRE, e.SALARIO, d.NOMBRE AS DEP_NOMBRE " +
                "FROM EMPLEADO e " +
                "INNER JOIN DEPARTAMENTO d ON e.DEPARTAMENTO_id = d.id";

        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String nombreEmp = rs.getString("NOMBRE");
                double salario = rs.getDouble("SALARIO");

                String nombreDep = rs.getString("DEP_NOMBRE");

                System.out.println("Empleado: " + nombreEmp +
                        "  Departamento: " + nombreDep +
                        " Salario: " + salario + "€");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
