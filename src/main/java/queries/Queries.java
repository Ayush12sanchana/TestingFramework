package queries;

public class Queries {

    public static final String DELETE_BY_USERNAME =
            "DELETE FROM login_history WHERE username = ?";

    public static final String SELECT_BY_USERNAME =
            "SELECT * FROM login_history WHERE username = ?";
    public static final String INSERT_LOGIN_HISTORY =
            "INSERT INTO login_history (username, login_time, status) VALUES (?, ?, ?)";

}
