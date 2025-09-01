import com.example.profiles.*;

public class TryIt {
    public static void main(String[] args) {
        ProfileService svc = new ProfileService();
        UserProfile p = svc.createMinimal("u1", "a@b.com");
        System.out.println("Before: " + p.getEmail());
        // can't mutate; create a modified copy instead
        UserProfile modified = p.toBuilder().email("evil@example.com").build();
        System.out.println("Original: " + p.getEmail());
        System.out.println("Modified: " + modified.getEmail());
        System.out.println("=> Original remains unchanged; object is immutable.");
    }
}
