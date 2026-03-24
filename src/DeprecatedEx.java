import java.lang.annotation.*;

// Аннотация может применяться к классам и методам
@Target({ElementType.TYPE, ElementType.METHOD})
// Сохраняется во время выполнения (нужно для рефлексии)
@Retention(RetentionPolicy.RUNTIME)
public @interface DeprecatedEx {
    String message(); // Параметр аннотации — альтернатива
}