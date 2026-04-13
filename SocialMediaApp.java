import java.util.ArrayList;

// Step 1 & 2: Create Post Class and Store Likes/Comments
class Post {
    // Encapsulation (private fields)
    private String content;
    private int likeCount;
    private ArrayList<String> comments;

    // Constructor to initialize a new post
    public Post(String content) {
        this.content = content;
        this.likeCount = 0; // Starts with 0 likes
        this.comments = new ArrayList<>(); 
    }

    // Method to increment likes
    public void incrementLike() {
        likeCount++;
    }

    // Step 5: Add Comment Feature
    public void addComment(String comment) {
        comments.add(comment);
    }

    // Step 6: Display Feed (Post content, likes, and comments)
    public void displayPost() {
        System.out.println("Post: " + content);
        System.out.println("Likes: " + likeCount);
        System.out.println("Comments:");
        for (String comment : comments) {
            System.out.println("• " + comment);
        }
        System.out.println(); // Adding a blank line for readability between posts
    }
}

// Step 3: Create User Class
class User {
    private String userName;

    // Constructor to initialize a user
    public User(String userName) {
        this.userName = userName;
    }

    // Step 4: Implement likePost() Method
    public void likePost(Post post) {
        post.incrementLike();
    }

    // Helper method for users to add comments directly
    public void commentOnPost(Post post, String comment) {
        post.addComment(comment);
    }
}

// Step 7: Main Method (Testing)
public class SocialMediaApp {
    public static void main(String[] args) {
        System.out.println("Social Media Feed\n");

        // Create user objects
        User user1 = new User("Alice");
        User user2 = new User("Bob");
        User user3 = new User("Charlie");

        // Create post objects
        Post post1 = new Post("Hello World");
        Post post2 = new Post("Learning Java");

        // Allow users to like and comment on the first post
        user1.likePost(post1); 
        user2.likePost(post1); // Total 2 likes
        user3.commentOnPost(post1, "Nice post");
        user1.commentOnPost(post1, "Welcome");

        // Allow users to like and comment on the second post
        user1.likePost(post2);
        user2.likePost(post2);
        user3.likePost(post2); // Total 3 likes
        user2.commentOnPost(post2, "Great");
        user1.commentOnPost(post2, "Helpful content");

        // Display the feed containing all posts with their interactions
        post1.displayPost();
        post2.displayPost();
    }
}