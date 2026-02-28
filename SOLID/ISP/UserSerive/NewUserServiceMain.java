import java.util.Arrays;
import java.util.List;

// Before: Fat interface bundles three unrelated sets of operations

interface UserCrud{
    void createUser(String name, String email);
    String getUser(String userId);
    void updateUser(String userId, String newEmail);
    void deleteUser(String userId);
}

interface AdminControl{
    void banUser(String userId, String reason);
    void promoteUser(String userId, String role);
}

interface AuditLog{
    List<String> getLoginHistory(String userId);
    List<String> getActivityLog(String userId);    
}

class BasicUserService implements UserCrud{
    @Override
    public void createUser(String name, String email) {
        System.out.println("BasicUserService -> Creating user: " + name + " (" + email + ")");
    }

    @Override
    public String getUser(String userId) {
        System.out.println("BasicUserService -> Fetching user: " + userId);
        return "User-" + userId;
    }

    @Override
    public void updateUser(String userId, String newEmail) {
        System.out.println("BasicUserService -> Updating user " + userId + " email to " + newEmail);
    }

    @Override
    public void deleteUser(String userId) {
        System.out.println("BasicUserService -> Deleting user: " + userId);
    }
}

class AdminUserService implements UserCrud, AdminControl{
    @Override
    public void createUser(String name, String email) {
        System.out.println("AdminUserService -> Creating user: " + name + " (" + email + ")");
    }

    @Override
    public String getUser(String userId) {
        System.out.println("AdminUserService -> Fetching user: " + userId);
        return "User-" + userId;
    }

    @Override
    public void updateUser(String userId, String newEmail) {
        System.out.println("AdminUserService -> Updating user " + userId + " email to " + newEmail);
    }

    @Override
    public void deleteUser(String userId) {
        System.out.println("AdminUserService -> Deleting user: " + userId);
    }

    @Override
    public void banUser(String userId, String reason){
        System.out.println("AdminUserService -> Banning User " + userId + ": " + reason);
    }

    @Override
    public void promoteUser(String userId, String role){
        System.out.println("AdminUserService -> Promoting User " + userId + " to " + role);
    }
}

class FullUserService implements UserCrud, AdminControl, AuditLog{
    @Override
    public void createUser(String name, String email) {
        System.out.println("FullUserService -> Creating user: " + name + " (" + email + ")");
    }

    @Override
    public String getUser(String userId) {
        System.out.println("FullUserService -> Fetching user: " + userId);
        return "User-" + userId;
    }

    @Override
    public void updateUser(String userId, String newEmail) {
        System.out.println("FullUserService -> Updating user " + userId + " email to " + newEmail);
    }

    @Override
    public void deleteUser(String userId) {
        System.out.println("FullUserService -> Deleting user: " + userId);
    }

    @Override
    public void banUser(String userId, String reason){
        System.out.println("FullUserService -> Banning User " + userId + ": " + reason);
    }

    @Override
    public void promoteUser(String userId, String role){
        System.out.println("FullUserService -> Promoting User " + userId + " to " + role);
    }

    @Override
    public List<String> getLoginHistory(String userId) {
        List<String> history = Arrays.asList("2024-01-01", "2024-01-05");
        System.out.println("FullUserService -> Login history for " + userId + ": " + history);
        return history;
    }

    @Override
    public List<String> getActivityLog(String userId) {
        List<String> log = Arrays.asList("created_post", "updated_profile");
        System.out.println("FullUserService -> Activity log for " + userId + ": " + log);
        return log;
    }
}

public class NewUserServiceMain {
    public static void main(String[] args) {
        BasicUserService basic = new BasicUserService();
        basic.createUser("Alice", "alice@example.com");
        basic.getUser("u123");

        AdminUserService admin = new AdminUserService();
        admin.createUser("Bob", "bob@example.com");
        admin.banUser("u456", "spam");
        admin.promoteUser("u456", "admin");

        FullUserService full = new FullUserService();
        full.createUser("Carol", "carol@example.com");
        full.banUser("u789", "abuse");
        full.getLoginHistory("u789");
    }
}

// TODO: Create UserCrud, AdminControls, and AuditLog interfaces.
// TODO: Refactor BasicUserService to implement only UserCrud.
// TODO: Create an AdminUserService that implements UserCrud and AdminControls.
// TODO: Create a FullUserService that implements all three interfaces.