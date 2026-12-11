package com.example.user;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {

    /** Ключ параметра «позиция» (для передачи между Activity) */
    public final static String POSITION = "position";

    /** «Ключ» списка логинов/паролей в Firebase */
    public final static String USERS_SIGN_IN_INFO = "UsersSignInInfo";

    /** «Ключ» списка профилей в Firebase */
    public final static String USERS_PROFILE_INFO = "UsersProfileInfo";

    /** Ключ пароля */
    public final static String PASSWORD = "password";

    /** Ключ id профиля */
    public final static String PROFILE_ID = "profileId";

    /** Ключ имени пользователя */
    public final static String NAME = "name";

    /** Ключ возраста */
    public final static String AGE = "age";

    /** Ключ статуса */
    public final static String STATE = "state";

    /** Текущий id профиля (заполняется после успешного входа) */
    public static String profileId;

    /** Список пользователей */
    public static List<User> users = new ArrayList<>();

    // --- ВАЖНО: Добавляем конструктор из ПЗ16_4 ---
    public UserStaticInfo() {
        if (users.size() == 0) {
            AddUsersInList();
        }
    }

    private void AddUsersInList() {
        users.add(new User("Иван", "Я устал", 19, 0));
        users.add(new User("Пётр", "На связи", 22, 1));
        users.add(new User("Анна", "Отошла", 20, 2));
    }
}