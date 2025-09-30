package TestNG_MySql_Sorgulari;

import org.json.JSONObject;
import org.testng.annotations.Test;
import utilities.DatabaseUtility;
import utilities.JDBCReusableMethods;

public class US001 {


    @Test
    public void TC02() {

        DatabaseUtility.createConnection();
        DatabaseUtility.executeQuery("SELECT * FROM users");
        DatabaseUtility.closeConnection();

    }

    @Test
    public void TC03() {
        String tableName = "xyzt";
        DatabaseUtility.createConnection();
        String query = "UPDATE " + tableName + " SET password = 'newPassword123' WHERE username = 'ahmet'";
        DatabaseUtility.executeUpdate(query);
    }

    @Test
    public void TC04() {
        String tableName = "xyzt";
        DatabaseUtility.createConnection();

        String query = "INSERT INTO xyzt (id, username, password) VALUES (2, 'mehmet', '12345');";

        DatabaseUtility.executeUpdate(query);


    }

    @Test
    public void TC05(){
        JSONObject data=new JSONObject();
        data.put("title","Ahmet");
        data.put("body","Merhaba");
        data.put("userId",1);

        System.out.println(data);
    }

}
