import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.SocketOptions;
import java.sql.*;
import java.sql.Statement;
public class AppGUI extends JFrame implements ActionListener {
    private final JLabel StudentIdLabel, nameLabel, phoneNoLabel, DOBLabel, areaLabel, searchLabel,courserLabel;
    private final JTextField StudentIdField, nameField, phoneNoField, DOBField, areaFiled, searchField ,courseField;
   private final JButton saveButton, displayButton, SearchButton, updateButton,deleteButton;
    private Statement stmt;
    public AppGUI() {
        /*
       %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% Main Application window %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
         */
        JFrame frame = new JFrame("Student Database Management System");
        /*
           @@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Creating main panel @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
         */
        JPanel mainpanel = new JPanel();
        /*
           %%%%%%%%%%%%%%%%%%%%%%%%%%55555 Arrange components in rows and columns, like a table %%%%%%%%%%%%%%%%%%%%%%%
         */
        mainpanel.setLayout(new BoxLayout(mainpanel, BoxLayout.Y_AXIS));
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        /// ********************* Initialize labels ***********************************************

        StudentIdLabel = new JLabel("Student ID:");
        nameLabel = new JLabel(" Name:");
        phoneNoLabel = new JLabel("Phone number:");
        DOBLabel = new JLabel("Date of Birth dd-mm-yy:");
        courserLabel = new JLabel("Course");
        areaLabel = new JLabel("Address");
        searchLabel = new JLabel(" ID");

        ///%%%%%%%%%%%%%%%%%%%%%%%%%% Initialize Feild %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

        StudentIdField = new JTextField();
        nameField = new JTextField();
        phoneNoField = new JTextField();
        DOBField = new JTextField();
        courseField = new JTextField();
        areaFiled = new JTextField();
        searchField = new JTextField();

       ///$$$$$$$$$$$$$$$&&&& Initialize Button $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$

        saveButton = new JButton("Save");
        displayButton = new JButton(" Display");
        SearchButton = new JButton("Search");
        updateButton = new JButton(" Update");
        deleteButton = new JButton(" Delete");

       /// #####################FlowLayout Alignment ########################################

        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelButton.add(saveButton);
        panelButton.add(displayButton);
        panelButton.add(SearchButton);
        panelButton.add(updateButton);
        panelButton.add(deleteButton);

       /// %%%%%%%%%%%%%Add components to panel %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

        panel.add(StudentIdLabel);
        panel.add(StudentIdField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(phoneNoLabel);
        panel.add(phoneNoField);
        panel.add(DOBLabel);
        panel.add(DOBField);
        panel.add(courserLabel);
        panel.add(courseField);
        panel.add(areaLabel);
        panel.add(areaFiled);

     /// $$$$$$$$$$$$$$$$$$$ Add panel to frame $$$$$$$$$$$$$$$$$$$$$$$$$$

        mainpanel.add(panel);
        mainpanel.add(panelButton);
        frame.add(mainpanel);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

      ///%%%%%%%%%%%%%%%%%% Add action listeners to buttons %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
        saveButton.addActionListener(this);
        displayButton.addActionListener(this);
        SearchButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        /*##############################################################################################
        ############################ Handling Button Click Events ##############################################*/

    }@Override
    public void actionPerformed(ActionEvent e) {

        /// %%%%%%%%%%%%%%%%%%%%%%%% DATABASE Connection  %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
        DB_connection DB = new DB_connection();
        Connection conn;
        try {
            conn = DB.getConnection();
        } catch (SQLException | ClassNotFoundException ex) {
            throw new RuntimeException(ex);
        }
        try {
            stmt = conn.createStatement();
        } catch (SQLException e1) {
            e1.printStackTrace();

            ///############################ TABLE Connection ###############################
        }Table Tb = new Table();

        ///%%%%%%%%%%%%%%%%%%%%%%%%%%%%  INSERT NEW STUDENT INTO DATABASE%%%%%%%%%%%%%%%%%%%%%%%%%%%

        if (e.getSource() == saveButton) {

            String sql = "INSERT INTO student_record VALUES('"
                    + StudentIdField.getText() + "', '"
                    + nameField.getText() + "', '"
                    + phoneNoField.getText() + "', '"
                    + DOBField.getText() + "', '"
                    + courseField.getText() + "','"
                    + areaFiled.getText() + "')";

            try {

                stmt.executeUpdate(sql);

                JOptionPane.showMessageDialog(
                        null, "Successfully saved.");
            } catch (Exception ex) {

                if (ex.getMessage().contains("Duplicate")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "This Student ID is already used. Please enter a different ID.",
                            "Duplicate Student ID",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    ex.printStackTrace();
                }
            }
         ///%%%%%%%%%%%%%%%%%%%%%%% DISPLAY ALL STUDENTS IN THE DATABASE %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
        } else if (e.getSource() == displayButton) {
            String sql = "SELECT * FROM student_record ORDER BY Student_Id ASC ";
            try {
                ResultSet rs = stmt.executeQuery(sql);
                JTable table = new JTable(Tb.buildTableModel(rs));
                JOptionPane.showMessageDialog(null, new JScrollPane(table));
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            ///%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% SEARCH FOR STUDENTS BY SELECTED STUDENT ID  %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

        } else if (e.getSource() == SearchButton) {
            JFrame searchFrame = new JFrame("Search Student");
            searchFrame.setSize(500, 250);
            searchFrame.setLocationRelativeTo(this);
            searchFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            searchFrame.setLayout(new BorderLayout(10, 10));

            JPanel topPanel = new JPanel();
            JTextField newIdField = new JTextField(15);
            JButton findBtn = new JButton("Search");
            topPanel.add(new JLabel("Enter Student ID:"));
            topPanel.add(newIdField);
            topPanel.add(findBtn);

            JTable table = new JTable();
            searchFrame.add(topPanel, BorderLayout.NORTH);
            searchFrame.add(new JScrollPane(table), BorderLayout.CENTER);

            findBtn.addActionListener(ev -> {
                String Id = newIdField.getText().trim();
                if (Id.isEmpty()) {
                    JOptionPane.showMessageDialog(searchFrame, "Please enter Student ID");
                    return;
                }
                String sql = "SELECT * FROM student_record WHERE Student_id = ?";
                try {
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, Id);
                    ResultSet rs = ps.executeQuery();
                    table.setModel(Tb.buildTableModel(rs));
                    if (table.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(searchFrame, "Student ID Not Found");
                    }
                    rs.close();
                    ps.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            });
            searchFrame.setVisible(true);
          ///####################### MODIFY STUDENT DETAILS BY SELECTED STUDENT ID ###################################

        } else if (e.getSource() == updateButton) {
            String Id = JOptionPane.showInputDialog(this, "Enter Student ID :");
            if (Id == null || Id.trim().isEmpty()) {
                return;
            }
            try {
                int studentId = Integer.parseInt(Id.trim());
                String sql = "SELECT * FROM student_record WHERE Student_id = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, studentId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    JTextField NameField = new JTextField(rs.getString("Name"));
                    JTextField phoneNoField = new JTextField(rs.getString("PhoneNo"));
                    JTextField DOBField = new JTextField(rs.getString("DoB"));
                    JTextField courseField = new JTextField(rs.getString("Course"));
                    JTextField areaField = new JTextField(rs.getString("Area"));
                    JPanel panel = new JPanel(new java.awt.GridLayout(0, 2, 5, 5));
                    panel.add(new JLabel(" Student Id"));
                    panel.add(new JLabel(String.valueOf(studentId)));
                    panel.add(new JLabel(" Name"));
                    panel.add(NameField);
                    panel.add(new JLabel(" Phone no"));
                    panel.add(phoneNoField);
                    panel.add(new JLabel("DOB  dd-mm-yy"));
                    panel.add(DOBField);
                    panel.add(new JLabel(" Course "));
                    panel.add(courseField);
                    panel.add(new JLabel(" Area"));
                    panel.add(areaField);
                    int result = JOptionPane.showConfirmDialog(
                            this, panel, "Student Details",
                            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if (result == JOptionPane.OK_OPTION) {
                        String updateSql = "UPDATE student_record SET Name = ?,PhoneNo= ?,DOB = ?, Course =?, Area = ? WHERE Student_id = ?";
                        PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                        updateStmt.setString(1, NameField.getText().trim());
                        updateStmt.setString(2, phoneNoField.getText().trim());
                        updateStmt.setString(3, DOBField.getText().trim());
                        updateStmt.setString(4,courseField.getText().trim());
                        updateStmt.setString(5, areaField.getText().trim());
                        updateStmt.setInt(6, studentId);
                        int rowsUpdated = updateStmt.executeUpdate();
                        if (rowsUpdated > 0) {
                            JOptionPane.showMessageDialog(this, "Student details updated successfully!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "No student found with ID: " + studentId);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();

            }///%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% DELETE STUDENT BY SELECTED STUDENT ID %%%%%%%%%%%%%%%%%%%%%%%%%%%%

        }else if ( e.getSource()== deleteButton){
            String Id = JOptionPane.showInputDialog(this, "Enter Student ID to delete :");
            if (Id == null || Id.trim().isEmpty()) {
                return;
            }
            try {
                int studentId = Integer.parseInt(Id.trim());
                String sql = "SELECT * FROM student_record WHERE Student_id = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, studentId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    String details = "Student_id: " + studentId + "\n"
                            + "Name: " + rs.getString("Name") + "\n"
                            + "Phoneno: " + rs.getString("PhoneNo") + "\n"
                            + "DOB: " + rs.getString("DOB") + "\n"
                            +"Course: " + rs.getString("Course") + "\n"
                            + "Area: " + rs.getString("Area");
                    int confirm = JOptionPane.showConfirmDialog(
                            this, "Are you sure you want to delete this student?\n" + details,
                            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    if (confirm == JOptionPane.YES_OPTION) {
                        String deleteSql = "DELETE FROM student_record WHERE student_id = ?";
                        PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);
                        deleteStmt.setInt(1, studentId);
                        int rowsDeleted = deleteStmt.executeUpdate();
                        if (rowsDeleted > 0) {
                            JOptionPane.showMessageDialog(this, "Student record deleted successfully!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "No student found with ID: " + studentId);
                }
            }catch(SQLException ex){
                ex.printStackTrace();
            }
        }//else{
          // JOptionPane.showMessageDialog(this, "No student found Detail found:");

    }
}
