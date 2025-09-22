package Functions;
import queries.Queries;
import utils.DBHelper;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

public class LoginFunctions {

    private final DBHelper db;

    public LoginFunctions(DBHelper db) {
        this.db = db;
    }

    public void deleteByUsername(String username) {
        db.executeUpdatePrepared(Queries.DELETE_BY_USERNAME, username);
    }

    public List<Map<String, Object>> getByUsername(String username) {
        return db.executeQueryPrepared(Queries.SELECT_BY_USERNAME, username);
    }

    public void insertLoginHistory(String username, Timestamp loginTime, String status) {
        db.executeUpdatePrepared(Queries.INSERT_LOGIN_HISTORY,
                username, loginTime, status);
    }

}
