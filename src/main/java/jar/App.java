package jar;

import org.apache.commons.lang3.StringUtils;

public class App {
    public static void main(String[] args) {

        String name = "  Maven Demo  ";

        System.out.println("Is blank? " + StringUtils.isBlank(name));
        System.out.println("Trimmed: " + StringUtils.trim(name));
        System.out.println("Uppercase: " + StringUtils.upperCase(name));
    }
}
