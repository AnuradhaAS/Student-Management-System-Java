package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentManagerGUI extends JFrame {

    private JTable table;
    private JLabel lblCount;
    private DefaultTableModel model;
    private StudentDAO dao = new StudentDAO();

    public StudentManagerGUI() {

        setTitle("Student Management System");
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel title = new JLabel("Students List");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Name","Course","Type"},0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);
    
        lblCount = new JLabel("Total: 0 Students");
        lblCount.setHorizontalAlignment(SwingConstants.CENTER);
        lblCount.setFont(new Font("Segoe UI", Font.PLAIN, 18));

     

        
        JPanel buttons = new JPanel(new FlowLayout());

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnRefresh = new JButton("Refresh");

        JTextField txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Search");

        
        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnRefresh);
        
        buttons.add(txtSearch);
        buttons.add(btnSearch);
        
        
        String courses[] = {"ALL","BSc","BCA","MCA","MBA"};
        JComboBox<String> cmbCourse = new JComboBox<>(courses);
        buttons.add(cmbCourse);

        JButton btnFilter = new JButton("Filter");
        buttons.add(btnFilter);

        lblCount = new JLabel("Total: 0 Students");
        buttons.add(lblCount);
        
        add(buttons, BorderLayout.SOUTH);
        

        // events
        btnAdd.addActionListener(e -> openAddForm());
        btnUpdate.addActionListener(e -> openUpdateForm());
        btnDelete.addActionListener(e -> deleteStudent());
        btnRefresh.addActionListener(e -> loadStudents());

        btnSearch.addActionListener(e -> search(txtSearch.getText()));
        btnFilter.addActionListener(e -> filter(cmbCourse.getSelectedItem().toString()));

        loadStudents();
    }

    private void openAddForm() {
        new StudentForm(null, this);
    }

    private void openUpdateForm() {
        int row = table.getSelectedRow();
        if(row < 0){
            JOptionPane.showMessageDialog(this,"Select row first");
            return;
        }
        Student s = new Student(
                (int)model.getValueAt(row,0),
                model.getValueAt(row,1).toString(),
                model.getValueAt(row,2).toString(),
                model.getValueAt(row,3).toString()
        );
        new StudentForm(s, this);
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if(row < 0){
            JOptionPane.showMessageDialog(this,"Select row first");
            return;
        }
        try{
            int id = (int)model.getValueAt(row,0);
            dao.deleteStudent(id);
            loadStudents();
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public void loadStudents() {
        try {
            model.setRowCount(0);
            for(Student s : dao.getStudents()){
                model.addRow(new Object[]{s.getId(),s.getName(),s.getCourse(),s.getType()});
            }
            lblCount.setText("Total: " + model.getRowCount() + " Students");

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    private void search(String keyword) {
        try{
            model.setRowCount(0);
            for(Student s : dao.getStudents()){
                if(s.getName().toLowerCase().contains(keyword.toLowerCase())){
                    model.addRow(new Object[]{
                            s.getId(), s.getName(), s.getCourse(), s.getType()
                    });
                }
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    
    private void filter(String course) {
        try {
            model.setRowCount(0);

            for(Student s : dao.getStudents()){
                if(course.equals("ALL") || s.getCourse().equalsIgnoreCase(course)){
                    model.addRow(new Object[]{
                            s.getId(), s.getName(), s.getCourse(), s.getType()
                    });
                }
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }


    public static void main(String[] args) {
        new StudentManagerGUI().setVisible(true);
    }
}
