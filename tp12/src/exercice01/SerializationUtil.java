package exercice01;
import java.io.*;
import java.util.List;

/**
 * Utilitaires pour sérialiser / désérialiser une liste d'Employee.
 */
public class SerializationUtil {

    public static void serializeEmployees(String path, List<Employee> data) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(data);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Employee> deserializeEmployees(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (List<Employee>) ois.readObject();
        }
    }
}
