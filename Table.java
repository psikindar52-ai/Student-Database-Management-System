import java.sql.*;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
public class Table {
 DefaultTableModel buildTableModel(ResultSet rs ) throws SQLException{
     ResultSetMetaData metaData = rs.getMetaData();
     int columnCount = metaData.getColumnCount();
     Vector<String>columnName = new Vector<String>();
     for (int i=1;i<=columnCount;i++)
         columnName.add(metaData.getColumnName(i));
     Vector<Vector<Object>> rowData = new Vector<Vector<Object>>();
     while (rs.next()) {
         Vector<Object> row = new Vector<Object>();
         for (int i=1;i<=columnCount;i++) {
             row.add(rs.getObject(i));
         }
         rowData.add(row);
     }
     return new DefaultTableModel(rowData,columnName);
 }
}
