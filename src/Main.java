import User.*;
import UserTask2.*;
import Vehicle.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Address address = new Address("Kulas Light", "Apt. 556", "Gwenboroug", "92998-3874", new Geo("-37.3159","81.1496"));
        User user1 = new User(1, "Leanne Grahan}", "Bret", "Sincere@april.biz", address);
        System.out.println(user1);



        Vehicle bmw = new Vehicle(1,BRAND.BMW,new Characteristics("red", 250), 1024);
        System.out.println(bmw);


        ArrayList<Skill> userTask2Skills = new ArrayList<>();
        userTask2Skills.add(new Skill("java", 10));
        userTask2Skills.add(new Skill("js", 10));
        userTask2Skills.add(new Skill("c++", 10));
        UserTask2 userTask2 = new UserTask2(1,
                "vasya",
                "pumpkin",
                "asd@asd.com",
                31, GENDER.MALE,
                userTask2Skills,
                new Car(BRAND.BMW, 2003,240));
        System.out.println(userTask2);



        ArrayList<Post> Posts = new ArrayList<>();
        Posts.add(new Post(1,
                1,
                "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
                "quia et suscipit\\nsuscipit recusandae consequuntur expedita et cum\\nreprehenderit molestiae ut ut quas totam\\nnostrum rerum est autem sunt rem eveniet architecto"
        ));
        Posts.add(new Post(1,
                2,
                "qui est esse",
                "est rerum tempore vitae\\nsequi sint nihil reprehenderit dolor beatae ea dolores neque\\nfugiat blanditiis voluptate porro vel nihil molestiae ut reiciendis\\nqui aperiam non debitis possimus qui neque nisi nulla"
        ));

        ArrayList<Comment> Comments = new ArrayList<>();
        Comments.add(new Comment(1,
                1,
                "id labore ex et quam laborum",
                "Eliseo@gardner.biz",
                "laudantium enim quasi est quidem magnam voluptate ipsam eos\\ntempora quo necessitatibus\\ndolor quam autem quasi\\nreiciendis et nam sapiente accusantium"
        ));
        Comments.add(new Comment(2,
                7,
                "repellat consequatur praesentium vel minus molestias voluptatum",
                "Dallas@ole.me",
                "maiores sed dolores similique labore et inventore et\\nquasi temporibus esse sunt id et\\neos voluptatem aliquam\\naliquid ratione corporis molestiae mollitia quia et magnam dolor"
        ));

        for (Post post : Posts) {
            for (Comment comment : Comments) {
                if (post.getId() == comment.getPostId()) {
                    post.addComment(comment);
                }
            }
        }
        for (Post post : Posts) {
            System.out.println(post);
        }

        //System.out.println(Posts);




    }
}