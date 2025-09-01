package com.example.profiles;

public class ProfileService {

    // Create a minimal profile
    public UserProfile createMinimal(String id, String email) {
        return new UserProfile.Builder(id, email).build();
    }


    public UserProfile withDisplayName(UserProfile profile, String displayName) {
        return new UserProfile.Builder(profile.getId(), profile.getEmail())
                .phone(profile.getPhone())
                .address(profile.getAddress())
                .marketingOptIn(profile.isMarketingOptIn())
                .twitter(profile.getTwitter())
                .github(profile.getGithub())
                .displayName(displayName)
                .build();
    }
}
