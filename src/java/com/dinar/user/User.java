package com.dinar.user;

import java.util.Objects;
import java.util.UUID;

public class User {
    private UUID uuid;
    private String name;

    public User(UUID uuid, String name) {
        this.uuid = uuid;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(uuid, user.uuid) && Objects.equals(name, user.name);
    }

    @Override
    public String toString() {
        return "User{" +
                "uuid=" + uuid +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid, name);
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }
}
