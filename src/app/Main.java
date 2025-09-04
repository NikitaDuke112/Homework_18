package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository(new ArrayList<>());
        repository.addUser(new User(1, "Nikita", "nikita@example.com"));
        repository.addUser(new User(2, "Ivan", "ivan@example.com"));
        repository.addUser(new User(2, "Max", "max@example.com"));

        showUserById(repository, 2);
        showUserByEmail(repository, "nikita@example.com");
        showAllUsers(repository);

    }

    private static void showUserById(UserRepository repo, int id) {
        Optional<User> userList = repo.findUserById(id);

        userList.ifPresentOrElse(
                user -> System.out.println("Find user: " + user),
                () -> System.out.println("User with id " + id + " didn't exist.")
        );
    }

    public static void showUserByEmail(UserRepository repo, String email) {
        Optional<User> userOpt = repo.findUserByEmail(email);

        userOpt.ifPresentOrElse(
                user -> System.out.println("Find user: " + user),
                () -> System.out.println("User with email " + email + " didn't exist.")
        );
    }

    public static void showAllUsers(UserRepository repo) {
        Optional<List<User>> usersOpt = repo.findAllUsers();

        usersOpt.ifPresentOrElse(
                users -> System.out.println("Count users: " + users.size()),
                () -> System.out.println("Empty list users.")
        );
    }

}