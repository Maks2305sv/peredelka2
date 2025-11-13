public interface Sharable {
    int maxProfiles();

    void addMembers(String userId);

    void removeMember(String userId);

}

