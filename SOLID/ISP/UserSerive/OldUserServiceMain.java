import java.util.List;

// Before: Fat interface bundles three unrelated sets of operations
interface UserService {
    // CRUD operations
    void createUser(String name, String email);
    String getUser(String userId);
    void updateUser(String userId, String newEmail);
    void deleteUser(String userId);

    // Admin operations
    void banUser(String userId, String reason);
    void promoteUser(String userId, String role);

    // Audit operations
    List<String> getLoginHistory(String userId);
    List<String> getActivityLog(String userId);
}

class BasicUserService implements UserService {
    @Override
    public void createUser(String name, String email) {
        System.out.println("Creating user: " + name + " (" + email + ")");
    }

    @Override
    public String getUser(String userId) {
        System.out.println("Fetching user: " + userId);
        return "User-" + userId;
    }

    @Override
    public void updateUser(String userId, String newEmail) {
        System.out.println("Updating user " + userId + " email to " + newEmail);
    }

    @Override
    public void deleteUser(String userId) {
        System.out.println("Deleting user: " + userId);
    }

    // Methods this service should not need:
    @Override
    public void banUser(String userId, String reason) {
        throw new UnsupportedOperationException("Not an admin service.");
    }

    @Override
    public void promoteUser(String userId, String role) {
        throw new UnsupportedOperationException("Not an admin service.");
    }

    @Override
    public List<String> getLoginHistory(String userId) {
        throw new UnsupportedOperationException("No audit capability.");
    }

    @Override
    public List<String> getActivityLog(String userId) {
        throw new UnsupportedOperationException("No audit capability.");
    }
}

public class OldUserServiceMain {
    public static void main(String[] args) {
        BasicUserService svc = new BasicUserService();
        svc.createUser("Alice", "alice@example.com");
        svc.getUser("u123");
    }
}

// TODO: Create UserCrud, AdminControls, and AuditLog interfaces.
// TODO: Refactor BasicUserService to implement only UserCrud.
// TODO: Create an AdminUserService that implements UserCrud and AdminControls.
// TODO: Create a FullUserService that implements all three interfaces.