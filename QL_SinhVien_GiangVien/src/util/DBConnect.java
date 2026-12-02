package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    // Sửa lại USER và PASS đúng với tài khoản SQL Server trên máy bạn
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=QL_SinhVien_GiangVien;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASS = "123456";

    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public static void main(String[] args) {
    if (getConnection() != null) {
        System.out.println("Ket noi SQL Server thanh cong!");
    } else {
        System.out.println("Ket noi that bai!");
    }
}
}