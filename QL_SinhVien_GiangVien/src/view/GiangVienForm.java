package view;

import dao.GiangVienDAO;
import model.GiangVien;
import java.sql.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GiangVienForm extends javax.swing.JFrame {

    private final GiangVienDAO dao = new GiangVienDAO();
    private DefaultTableModel model;

    public GiangVienForm() {
        initComponents();
        setSize(950, 600);
        setLocationRelativeTo(null);
        model = (DefaultTableModel) tblGV.getModel();
        loadTable(dao.getAll());
    }

    private void loadTable(List<GiangVien> list) {
        model.setRowCount(0);
        for (GiangVien gv : list) {
            model.addRow(new Object[]{
                gv.getMaGV(), gv.getHoDem(), gv.getTen(), gv.getGioiTinh(),
                gv.getNgaySinh(), gv.getHocVi(), gv.getEmail(), gv.getSoDienThoai(), gv.getMaKhoa()
            });
        }
    }

    private String valAt(int row, int col) {
        Object v = model.getValueAt(row, col);
        return v != null ? v.toString() : "";
    }

    private GiangVien getFormData() {
        return new GiangVien(
            txtMaGV.getText().trim(),
            txtHoDem.getText().trim(),
            txtTen.getText().trim(),
            cboGioiTinh.getSelectedItem().toString(),
            Date.valueOf(txtNgaySinh.getText().trim()),
            txtHocVi.getText().trim(),
            txtEmail.getText().trim(),
            txtSDT.getText().trim(),
            txtMaKhoa.getText().trim()
        );
    }

    private void clearForm() {
        txtMaGV.setText("");
        txtHoDem.setText("");
        txtTen.setText("");
        cboGioiTinh.setSelectedIndex(0);
        txtNgaySinh.setText("1985-01-01");
        txtHocVi.setText("Thạc sĩ");
        txtEmail.setText("");
        txtSDT.setText("");
        txtMaKhoa.setText("CNTT");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlInput = new javax.swing.JPanel();
        lblMaGV = new javax.swing.JLabel();
        txtMaGV = new javax.swing.JTextField();
        lblHoDem = new javax.swing.JLabel();
        txtHoDem = new javax.swing.JTextField();
        lblTen = new javax.swing.JLabel();
        txtTen = new javax.swing.JTextField();
        lblGioiTinh = new javax.swing.JLabel();
        cboGioiTinh = new javax.swing.JComboBox<>();
        lblNgaySinh = new javax.swing.JLabel();
        txtNgaySinh = new javax.swing.JTextField();
        lblHocVi = new javax.swing.JLabel();
        txtHocVi = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblSDT = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        lblMaKhoa = new javax.swing.JLabel();
        txtMaKhoa = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGV = new javax.swing.JTable();
        pnlBottom = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        lblTimKiem = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý Giảng viên");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlInput.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin Giảng viên"));
        pnlInput.setLayout(new java.awt.GridLayout(5, 4, 8, 8));

        lblMaGV.setText("Mã GV:");
        pnlInput.add(lblMaGV);
        pnlInput.add(txtMaGV);

        lblHoDem.setText("Họ đệm:");
        pnlInput.add(lblHoDem);
        pnlInput.add(txtHoDem);

        lblTen.setText("Tên:");
        pnlInput.add(lblTen);
        pnlInput.add(txtTen);

        lblGioiTinh.setText("Giới tính:");
        pnlInput.add(lblGioiTinh);

        cboGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", "Khác" }));
        pnlInput.add(cboGioiTinh);

        lblNgaySinh.setText("Ngày sinh (yyyy-MM-dd):");
        pnlInput.add(lblNgaySinh);

        txtNgaySinh.setText("1985-01-01");
        pnlInput.add(txtNgaySinh);

        lblHocVi.setText("Học vị:");
        pnlInput.add(lblHocVi);

        txtHocVi.setText("Thạc sĩ");
        pnlInput.add(txtHocVi);

        lblEmail.setText("Email:");
        pnlInput.add(lblEmail);
        pnlInput.add(txtEmail);

        lblSDT.setText("Số điện thoại:");
        pnlInput.add(lblSDT);
        pnlInput.add(txtSDT);

        lblMaKhoa.setText("Mã khoa (VD: CNTT):");
        pnlInput.add(lblMaKhoa);

        txtMaKhoa.setText("CNTT");
        pnlInput.add(txtMaKhoa);

        getContentPane().add(pnlInput, java.awt.BorderLayout.NORTH);

        tblGV.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã GV", "Họ đệm", "Tên", "Giới tính", "Ngày sinh", "Học vị", "Email", "SĐT", "Mã khoa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGV.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGVMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblGV);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBottom.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pnlBottom.add(btnThem);

        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pnlBottom.add(btnSua);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pnlBottom.add(btnXoa);

        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlBottom.add(btnLamMoi);

        lblTimKiem.setText("Từ khóa:");
        pnlBottom.add(lblTimKiem);

        txtTimKiem.setColumns(15);
        pnlBottom.add(txtTimKiem);

        btnTim.setText("Tìm kiếm");
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });
        pnlBottom.add(btnTim);

        getContentPane().add(pnlBottom, java.awt.BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        try {
            if (dao.insert(getFormData())) {
                JOptionPane.showMessageDialog(this, "Thêm giảng viên thành công!");
                loadTable(dao.getAll());
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại! Kiểm tra trùng Mã GV/Email hoặc Mã khoa.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi nhập liệu (Ngày sinh phải theo dạng yyyy-MM-dd)!");
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        try {
            if (dao.update(getFormData())) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadTable(dao.getAll());
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi nhập liệu!");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        String maGV = txtMaGV.getText().trim();
        if (maGV.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Xóa giảng viên " + maGV + "?", "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (dao.delete(maGV)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadTable(dao.getAll());
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không thể xóa (giảng viên đang chủ nhiệm lớp hoặc có dữ liệu điểm).");
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        clearForm();
        loadTable(dao.getAll());
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        loadTable(dao.search(txtTimKiem.getText().trim()));
    }//GEN-LAST:event_btnTimActionPerformed

    private void tblGVMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGVMouseClicked
        int row = tblGV.getSelectedRow();
        if (row >= 0) {
            txtMaGV.setText(valAt(row, 0));
            txtHoDem.setText(valAt(row, 1));
            txtTen.setText(valAt(row, 2));
            cboGioiTinh.setSelectedItem(valAt(row, 3));
            txtNgaySinh.setText(valAt(row, 4));
            txtHocVi.setText(valAt(row, 5));
            txtEmail.setText(valAt(row, 6));
            txtSDT.setText(valAt(row, 7));
            txtMaKhoa.setText(valAt(row, 8));
        }
    }//GEN-LAST:event_tblGVMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboGioiTinh;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblGioiTinh;
    private javax.swing.JLabel lblHoDem;
    private javax.swing.JLabel lblHocVi;
    private javax.swing.JLabel lblMaGV;
    private javax.swing.JLabel lblMaKhoa;
    private javax.swing.JLabel lblNgaySinh;
    private javax.swing.JLabel lblSDT;
    private javax.swing.JLabel lblTen;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JPanel pnlBottom;
    private javax.swing.JPanel pnlInput;
    private javax.swing.JTable tblGV;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoDem;
    private javax.swing.JTextField txtHocVi;
    private javax.swing.JTextField txtMaGV;
    private javax.swing.JTextField txtMaKhoa;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTen;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
