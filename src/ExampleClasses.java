@DeprecatedEx(message = "Используйте NewUserService вместо этого")
class OldUserService {

    @DeprecatedEx(message = "Вызовите createUserV2() вместо этого")
    public void createUser(String name) {
        System.out.println("Создание пользователя: " + name);
    }

    public void deleteUser(String id) {
        System.out.println("Удаление пользователя: " + id);
    }

    @DeprecatedEx(message = "Используйте findUserById()")
    private User findUser(String id) {
        return new User(id);
    }
}

@DeprecatedEx(message = "Заменён на ModernOrderService")
class LegacyOrderService {

    public void createOrder() {
        System.out.println("Создание заказа...");
    }
}

class User {
    private String id;
    public User(String id) { this.id = id; }
    public String getId() { return id; }
}