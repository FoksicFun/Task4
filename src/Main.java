import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        //1.1 Лямбда для Printable
        System.out.println("1.1 Лямбда для Printable");
        Printable printer = () -> System.out.println("Лямбда");
        printer.print();

        //1.2 Проверка пустой строки
        System.out.println("\n1.2 Проверка пустой строки");
        String str1 = "Hello";
        String str2 = "";
        String str3 = null;

        Predicate<String> isNotNull = s -> s != null;
        Predicate<String> isNotEmpty = s -> !s.isEmpty();
        Predicate<String> isValid = isNotNull.and(isNotEmpty);

        System.out.println("str1 isValid: " + isValid.test(str1));
        System.out.println("str2 isValid: " + isValid.test(str2));
        System.out.println("str3 isValid: " + isValid.test(str3));

        //1.3 Проверка строки: начинается с J/N, заканчивается на A
        System.out.println("\n1.3 Проверка строки");
        String[] testStrings = {"Java", "Node.js", "Ninja", "Python", null};

        Predicate<String> startsWithJorN = s -> s != null && (s.startsWith("J") || s.startsWith("N"));
        Predicate<String> endsWithA = s -> s != null && s.endsWith("A");
        Predicate<String> fullCheck = startsWithJorN.and(endsWithA);

        for (String s : testStrings) {
            System.out.println("\"" + s + "\": " + fullCheck.test(s));
        }
    }
}