import java.util.*;

// Simulated Connection class
class Connection {
    private final Exception leakTrace = new Exception("Connection Leak Detected!");
    private boolean closed = false;

    public void close() {
        closed = true;
    }

    public boolean isClosed() {
        return closed;
    }

    public Exception getLeakTrace() {
        return leakTrace;
    }
}

// Leak detector class
public class LeakDetector {
    private static List<Connection> connections = new ArrayList<>();

    public static Connection openConnection() {
        Connection c = new Connection();
        connections.add(c);
        return c;
    }

    public static void checkLeaks() {
        for (Connection c : connections) {
            if (!c.isClosed()) {
                c.getLeakTrace().printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Connection c1 = openConnection(); // Not closed (leak)
        Connection c2 = openConnection();
        c2.close(); // Properly closed
        Connection c3 = openConnection(); // Not closed (leak)

        checkLeaks(); // This will print leak trace for c1 and c3
    }
}
