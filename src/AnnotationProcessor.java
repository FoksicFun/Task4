import java.lang.reflect.Method;

public class AnnotationProcessor {

    public static void processAnnotations(Class<?> clazz) {
        //1. Проверяем сам класс на наличие аннотации
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx deprecated = clazz.getAnnotation(DeprecatedEx.class);
            System.out.println("Класс '" + clazz.getSimpleName() + "' устарел – альтернатива: '" + deprecated.message() + "'");
        }

        //2. Проверяем все методы класса
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx deprecated = method.getAnnotation(DeprecatedEx.class);
                System.out.println("Метод '" + method.getName() + "' устарел – альтернатива: '" + deprecated.message() + "'");
            }
        }
    }
}