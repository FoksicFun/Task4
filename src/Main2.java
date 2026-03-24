public class Main2 {
    public static void main(String[] args) {
        System.out.println("Проверка OldUserService");
        AnnotationProcessor.processAnnotations(OldUserService.class);

        System.out.println("\nПроверка LegacyOrderService");
        AnnotationProcessor.processAnnotations(LegacyOrderService.class);

        System.out.println("\nПроверка User (без аннотаций)");
        AnnotationProcessor.processAnnotations(User.class);
    }
}