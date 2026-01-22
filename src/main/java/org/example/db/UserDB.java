package org.example.db;

import org.example.models.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UserDB {
    // Liste pour simuler la table des utilisateurs en base de données
    private static final List<User> userList = new ArrayList<>();

    // Bloc statique pour initialiser la liste avec quelques utilisateurs
    static {
        userList.add(new User("Manda", "Abega", "Admin", "admin@example.com", "password123"));
        userList.add(new User("John", "Doe", "Teacher", "john.doe@example.com", "password456"));
        userList.add(new User("Jane", "Smith", "Student", "jane.smith@example.com", "password789"));
    }

    /**
     * Retourne une copie non modifiable de la liste des utilisateurs.
     * @return Une liste d'utilisateurs.
     */
    public static List<User> getAllUsers() {
        return Collections.unmodifiableList(userList);
    }

    /**
     * Ajoute un nouvel utilisateur à la liste.
     * @param user L'utilisateur à ajouter.
     */
    public static void addUser(User user) {
        userList.add(user);
    }

    /**
     * Trouve un utilisateur par son email.
     * @param email L'email de l'utilisateur à trouver.
     * @return Un Optional contenant l'utilisateur s'il est trouvé, sinon un Optional vide.
     */
    public static Optional<User> findUserByEmail(String email) {
        return userList.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    /**
     * Met à jour les informations d'un utilisateur.
     * @param updatedUser L'utilisateur avec les informations mises à jour.
     */
    public static void updateUser(User updatedUser) {
        findUserByEmail(updatedUser.getEmail()).ifPresent(user -> {
            user.setNom(updatedUser.getNom());
            user.setPrenom(updatedUser.getPrenom());
            user.setGrade(updatedUser.getGrade());
            user.setPassword(updatedUser.getPassword());
        });
    }

    /**
     * Supprime un utilisateur par son email.
     * @param email L'email de l'utilisateur à supprimer.
     */
    public static void deleteUser(String email) {
        userList.removeIf(user -> user.getEmail().equalsIgnoreCase(email));
    }
}
