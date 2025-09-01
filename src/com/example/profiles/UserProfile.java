package com.example.profiles;

/**
 * Mutable and confusing. Multiple constructors + setters.
 */
public class UserProfile {
    private final String id;
    private final String email;
    private final String phone;
    private final String displayName;
    private final String address;
    private final boolean marketingOptIn;
    private final String twitter;
    private final String github;

    // Full constructor (used by builders or services)
    public UserProfile(String id,
            String email,
            String phone,
            String displayName,
            String address,
            boolean marketingOptIn,
            String twitter,
            String github) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.displayName = displayName;
        this.address = address;
        this.marketingOptIn = marketingOptIn;
        this.twitter = twitter;
        this.github = github;
    }

    // Convenience constructors to preserve existing call sites while keeping
    // immutability
    public UserProfile(String id, String email) {
        this(id, email, null, null, null, false, null, null);
    }

    public UserProfile(String id, String email, String phone) {
        this(id, email, phone, null, null, false, null, null);
    }

    // getters
    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAddress() {
        return address;
    }

    public boolean isMarketingOptIn() {
        return marketingOptIn;
    }

    public String getTwitter() {
        return twitter;
    }

    public String getGithub() {
        return github;
    }

    // Builder API
    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(String id, String email) {
        return new Builder().id(id).email(email);
    }

    public Builder toBuilder() {
        return Builder.from(this);
    }

    public static final class Builder {
        private String id;
        private String email;
        private String phone;
        private String displayName;
        private String address;
        private boolean marketingOptIn;
        private String twitter;
        private String github;

        public Builder() {
        }

        public static Builder from(UserProfile p) {
            Builder b = new Builder();
            b.id = p.id;
            b.email = p.email;
            b.phone = p.phone;
            b.displayName = p.displayName;
            b.address = p.address;
            b.marketingOptIn = p.marketingOptIn;
            b.twitter = p.twitter;
            b.github = p.github;
            return b;
        }

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder marketingOptIn(boolean marketingOptIn) {
            this.marketingOptIn = marketingOptIn;
            return this;
        }

        public Builder twitter(String twitter) {
            this.twitter = twitter;
            return this;
        }

        public Builder github(String github) {
            this.github = github;
            return this;
        }

        public UserProfile build() {
            // centralized validation
            Validation.requireNonBlank(id, "id");
            Validation.requireEmail(email);
            return new UserProfile(id, email, phone, displayName, address, marketingOptIn, twitter, github);
        }
    }
}
