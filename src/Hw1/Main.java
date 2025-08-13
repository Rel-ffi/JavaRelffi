package Hw1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

         ArrayList<User> users = new ArrayList<>();
        for (int i = 1; i <= 5 ; i++) {
            users.add(new User(i,i,"some body", "some title"));
        }
        for (User user : users) {
            System.out.println(user);
        }

        System.out.println("----------------------");

        ArrayList<Comment> comments = new ArrayList<>();
        for (int i = 1; i < 5; i++) {
            comments.add(new Comment(i,i,"some name", "some email", "some body"));
        }
        for (Comment comment : comments) {
            System.out.println(comment);
        }


    }
}