package com.example.profiles;

import java.util.Objects;

/**
 * Assembles profiles with scattered, inconsistent validation.
 */
public class ProfileService {

    // returns a fully built profile but mutates it afterwards (bug-friendly)
    public UserProfile createMinimal(String id, String email) {
        // delegate validation to Builder for consistency
        return UserProfile.builder()
                .id(id)
                .email(email)
                .build();
    }

    // Return a new UserProfile with updated displayName (immutable-friendly)
    public UserProfile updateDisplayName(UserProfile p, String displayName) {
        Objects.requireNonNull(p, "profile");
        if (displayName != null && displayName.length() > 100) {
            displayName = displayName.substring(0, 100);
        }
        return p.toBuilder().displayName(displayName).build();
    }
}
