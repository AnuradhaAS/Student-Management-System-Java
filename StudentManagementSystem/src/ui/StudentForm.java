package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;

public class StudentForm extends JFrame {

    private JTextField txtId, txtName, txtCourse, txtType;
    private StudentDAO dao = new StudentDAO();
    private StudentManagerGUI main;
    private Student editing;

    public StudentForm(Student editing, StudentManagerGUI main) {

        this.editing = editing;
        this.main = main;

        setTitle(editing == null ? "Add Student" : "Update Student");
        setSize(400,350);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("ID:");
        txtId = new JTextField();

        JLabel l2 = new JLabel("Name:");
        txtName = new JTextField();

        JLabel l3 = new JLabel("Course:");
        txtCourse = new JTextField();

        JLabel l4 = new JLabel("Type:");
        txtType = new JTextField();

        JButton btnSave = new JButton("Save");

        l1.setBounds(40,30,120,25);
        txtId.setBounds(140,30,200,25);

        l2.setBounds(40,70,120,25);
        txtName.setBounds(140,70,200,25);

        l3.setBounds(40,110,120,25);
        txtCourse.setBounds(140,110,200,25);

        l4.setBounds(40,150,120,25);
        txtType.setBounds(140,150,200,25);

        btnSave.setBounds(140,220,200,35);

        add(l1); add(txtId);
        add(l2); add(txtName);
        add(l3); add(txtCourse);
        add(l4); add(txtType);
        add(btnSave);

        if(editing != null){
            txtId.setText(String.valueOf(editing.getId()));
            txtId.setEditable(false);

            txtName.setText(editing.getName());
            txtCourse.setText(editing.getCourse());
            txtType.setText(editing.getType());
        }

        btnSave.addActionListener(e -> save());

        setVisible(true);
    }

    private void save() {
        try{
            Student s = new Student(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtCourse.getText(),
                    txtType.getText()
            );

            if(editing == null){
                dao.addStudent(s);
            }else{
                dao.updateStudent(s);
            }

            main.loadStudents();
            dispose();

        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
