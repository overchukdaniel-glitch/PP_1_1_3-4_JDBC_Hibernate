package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Проверяем соединение с базой данных
        Util.getConnection();
        System.out.println("Соединение с базой данных установлено успешно!");

        UserDao userDao = new UserDaoJDBCImpl();

        // Создаем таблицу
        userDao.createUsersTable();
        System.out.println("Таблица users создана успешно!");

        // Добавляем 4 пользователей
        userDao.saveUser("Name1", "LastName1", (byte) 20);
        System.out.println("User с именем Name1 добавлен в базу данных");

        userDao.saveUser("Name2", "LastName2", (byte) 25);
        System.out.println("User с именем Name2 добавлен в базу данных");

        userDao.saveUser("Name3", "LastName3", (byte) 31);
        System.out.println("User с именем Name3 добавлен в базу данных");

        userDao.saveUser("Name4", "LastName4", (byte) 38);
        System.out.println("User с именем Name4 добавлен в базу данных");

        // Удаляем пользователя по id
        userDao.removeUserById(1);
        System.out.println("User с id=1 удален из базы данных");

        // Получаем всех пользователей и выводим их
        List<User> users = userDao.getAllUsers();
        System.out.println("\nВсе пользователи в базе данных:");
        for (User user : users) {
            System.out.println(user);
        }

        // Очищаем таблицу
        userDao.cleanUsersTable();
        System.out.println("Таблица users очищена!");

        // Удаляем таблицу
        userDao.dropUsersTable();
        System.out.println("Таблица users удалена!");
    }
}