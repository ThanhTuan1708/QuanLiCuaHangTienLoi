package ui;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import connectDB.ConnectDB;
import ui.forms.FormDangNhap;
import ui.gui.GUI_NhanVienCuaHang;
import ui.gui.GUI_QuanLyCuaHang;

public class Application {
    public static String currentLoggedInUser = "";

    public static void main(String[] args) {
        // Đóng kết nối CSDL khi tắt chương trình
        Runtime.getRuntime().addShutdownHook(new Thread(() -> ConnectDB.getInstance().disconnect()));

        SwingUtilities.invokeLater(() -> {
            try {
                ConnectDB.getInstance().connect();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Không kết nối được cơ sở dữ liệu!\n" + e.getMessage()
                                + "\n\nKiểm tra SQL Server và file db.properties.",
                        "Lỗi kết nối", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
                return;
            }
            showLogin();
        });
    }

    /**
     * Hiển thị form đăng nhập rồi mở giao diện theo vai trò.
     * Dùng cho cả lúc khởi động và sau khi đăng xuất.
     */
    public static void showLogin() {
        FormDangNhap formDangNhap = new FormDangNhap();
        formDangNhap.setVisible(true); // modal: chờ tới khi đóng form

        currentLoggedInUser = formDangNhap.getMaNVDangNhap();
        if (currentLoggedInUser == null) {
            System.exit(0); // Người dùng bấm Thoát hoặc đóng form
            return;
        }

        try {
            if (currentLoggedInUser.equals("admin")) {
                new GUI_QuanLyCuaHang().setVisible(true);
            } else {
                new GUI_NhanVienCuaHang(currentLoggedInUser).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi mở giao diện: " + e.getMessage(), "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
