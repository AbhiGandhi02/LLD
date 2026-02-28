// Before: OrderService is tightly coupled to MySQLDatabase
class MySQLDatabase implements Database{
    @Override
    public void insert(String table, String data) {
        System.out.println("MySQL: Inserting into " + table + " -> " + data);
    }

    @Override
    public String query(String table, String id) {
        System.out.println("MySQL: Querying " + table + " for id " + id);
        return "{ id: " + id + ", item: 'Widget' }";
    }
}

class PostgresDatabase implements Database{
    @Override
    public void insert(String table, String data) {
        System.out.println("PostgresSQL: Inserting into " + table + " -> " + data);
    }

    @Override
    public String query(String table, String id) {
        System.out.println("MySQL: Querying " + table + " for id " + id);
        return "{ id: " + id + ", item: 'Widget' }";
    }
}

interface Database{
    void insert(String table, String data);
    String query(String table, String id);
}

class OrderService {
    private Database database;

    public OrderService(Database database) {
        this.database = database; // Direct dependency!
    }

    public void placeOrder(String orderId, String orderData) {
        System.out.println("Placing order: " + orderId);
        database.insert("orders", orderData);
        System.out.println("Order placed successfully.");
    }

    public String getOrder(String orderId) {
        return database.query("orders", orderId);
    }
}

// Usage
public class NewOrderServiceMain {
    public static void main(String[] args) {
        System.out.println("--- MySQL ---");
        OrderService service = new OrderService(new MySQLDatabase());
        service.placeOrder("ORD-001", "{ item: 'Widget', qty: 3 }");
        String order = service.getOrder("ORD-001");
        System.out.println("Order: " + order);

        System.out.println();

        System.out.println("--- PostgreSQL ---");
        OrderService service2 = new OrderService(new PostgresDatabase());
        service2.placeOrder("ORD-001", "{ item: 'Widget', qty: 3 }");
        String order2 = service2.getOrder("ORD-001");
        System.out.println("Order: " + order2);
    }
}

// TODO: Create a Database interface with insert() and query() methods.
// TODO: Make MySQLDatabase implement the interface.
// TODO: Create a PostgresDatabase that prints "PostgreSQL: ..." instead of "MySQL: ...".
// TODO: Refactor OrderService to accept a Database via its constructor.