import java.util.ArrayList;

public class SecurityLogger {

    private static SecurityLogger instance;

    private final ArrayList<String> logs;

    // [UAS] - Bukti Pemahaman
    // Constructor private agar Singleton hanya memiliki satu object

    private SecurityLogger() {

        logs = new ArrayList<>();

    }

    // [UAS] - Bukti Pemahaman
    // synchronized digunakan untuk mencegah Race Condition

    public static synchronized SecurityLogger getInstance() {

        if (instance == null) {

            instance = new SecurityLogger();

        }

        return instance;

    }

    public synchronized void catatLog(String aksi) {

        logs.add(aksi);

        System.out.println(
                "LOG SECURITY : "
                        + aksi
        );

    }

    public ArrayList<String> getLogs() {

        return logs;

    }
}