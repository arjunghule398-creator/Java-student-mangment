import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame {
    private JTextField rollField, nameField, branchField, emailField, searchField;
    private JTable table;
    private DefaultTableModel model;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel heading = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        main.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        rollField = new JTextField(); nameField = new JTextField();
        branchField = new JTextField(); emailField = new JTextField();
        searchField = new JTextField();

        form.add(new JLabel("Roll Number:")); form.add(rollField);
        form.add(new JLabel("Student Name:")); form.add(nameField);
        form.add(new JLabel("Branch:")); form.add(branchField);
        form.add(new JLabel("Email:")); form.add(emailField);
        form.add(new JLabel("Search Roll Number:")); form.add(searchField);

        model = new DefaultTableModel(new String[]{"Roll Number","Name","Branch","Email"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        JPanel buttons = new JPanel(new FlowLayout());
        JButton add = new JButton("Add Student");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton search = new JButton("Search");
        JButton clear = new JButton("Clear");
        buttons.add(add); buttons.add(update); buttons.add(delete);
        buttons.add(search); buttons.add(clear);

        JPanel center = new JPanel(new BorderLayout(10,10));
        center.add(form, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);
        main.add(center, BorderLayout.CENTER);
        add(main);

        add.addActionListener(e -> addStudent());
        update.addActionListener(e -> updateStudent());
        delete.addActionListener(e -> deleteStudent());
        search.addActionListener(e -> searchStudent());
        clear.addActionListener(e -> clearFields());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    rollField.setText(model.getValueAt(r,0).toString());
                    nameField.setText(model.getValueAt(r,1).toString());
                    branchField.setText(model.getValueAt(r,2).toString());
                    emailField.setText(model.getValueAt(r,3).toString());
                }
            }
        });
        setVisible(true);
    }

    private void addStudent() {
        String roll=rollField.getText().trim(), name=nameField.getText().trim();
        String branch=branchField.getText().trim(), email=emailField.getText().trim();
        if (roll.isEmpty() || name.isEmpty() || branch.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please fill all fields!"); return;
        }
        if (findRow(roll)>=0) {
            JOptionPane.showMessageDialog(this,"Roll number already exists!"); return;
        }
        model.addRow(new Object[]{roll,name,branch,email});
        JOptionPane.showMessageDialog(this,"Student Added Successfully!");
        clearFields();
    }

    private void updateStudent() {
        int r=table.getSelectedRow();
        if (r<0) { JOptionPane.showMessageDialog(this,"Select a student to update!"); return; }
        String roll=rollField.getText().trim(), name=nameField.getText().trim();
        String branch=branchField.getText().trim(), email=emailField.getText().trim();
        if (roll.isEmpty() || name.isEmpty() || branch.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please fill all fields!"); return;
        }
        int existing=findRow(roll);
        if (existing>=0 && existing!=r) {
            JOptionPane.showMessageDialog(this,"Roll number already exists!"); return;
        }
        model.setValueAt(roll,r,0); model.setValueAt(name,r,1);
        model.setValueAt(branch,r,2); model.setValueAt(email,r,3);
        JOptionPane.showMessageDialog(this,"Student Updated Successfully!");
        clearFields();
    }

    private void deleteStudent() {
        int r=table.getSelectedRow();
        if (r<0) { JOptionPane.showMessageDialog(this,"Select a student to delete!"); return; }
        int choice=JOptionPane.showConfirmDialog(this,"Delete selected student?","Confirm Delete",JOptionPane.YES_NO_OPTION);
        if (choice==JOptionPane.YES_OPTION) {
            model.removeRow(r);
            JOptionPane.showMessageDialog(this,"Student Deleted Successfully!");
            clearFields();
        }
    }

    private void searchStudent() {
        String roll=searchField.getText().trim();
        if (roll.isEmpty()) { JOptionPane.showMessageDialog(this,"Enter Roll Number!"); return; }
        int r=findRow(roll);
        if (r>=0) {
            table.setRowSelectionInterval(r,r);
            rollField.setText(model.getValueAt(r,0).toString());
            nameField.setText(model.getValueAt(r,1).toString());
            branchField.setText(model.getValueAt(r,2).toString());
            emailField.setText(model.getValueAt(r,3).toString());
        } else JOptionPane.showMessageDialog(this,"Student Not Found!");
    }

    private int findRow(String roll) {
        for (int i=0;i<model.getRowCount();i++)
            if (model.getValueAt(i,0).toString().equalsIgnoreCase(roll)) return i;
        return -1;
    }

    private void clearFields() {
        rollField.setText(""); nameField.setText(""); branchField.setText("");
        emailField.setText(""); searchField.setText(""); table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentManagementSystem::new);
    }
}
