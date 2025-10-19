
import org.junit.Test;

public class MainClassTest {

    String class_string = "Нello, world";

    @Test
    public void testGetClassString() {
        String class_string = this.getClassString();

        if (class_string.contains("Hello") || class_string.contains("hello")) {
            System.out.println("Тест пройден: строка содержит подстроку 'hello' или 'Hello'");
        } else {
            System.out.println("Тест не пройден: строка не содержит 'hello' или 'Hello'");
        }
    }
    public String getClassString() {
        return class_string;

    }
}