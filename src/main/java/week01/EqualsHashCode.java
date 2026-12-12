package week01;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EqualsHashCode {

    /*
     * String s1 = "java";             // stored in the String Pool
     * String s2 = "java";             // reuses the same object from the pool
     * String s3 = new String("java"); // new object, outside the pool
     * System.out.println(s1 == s2);      // true
     * System.out.println(s1 == s3);      // false
     * System.out.println(s1.equals(s3)); // true
     */


    public static class User {

        private final int id;
        private final String name;

        public User(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            User other = (User) o;
            return id == other.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);   // same fields as equals()
        }

    }

    public static class UserWithoutEquals {

        private final int id;
        private final String name;

        public UserWithoutEquals(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }


    public static void main(String[] args) {

        Set<User> set = new HashSet<>();

        set.add(new User(1, "Anna"));
        set.add(new User(1, "Anna"));

        System.out.println(set.size()); // 1

        Set<UserWithoutEquals> withoutEquals = new HashSet<>();
        withoutEquals.add(new UserWithoutEquals(1, "Anna"));
        withoutEquals.add(new UserWithoutEquals(1, "Anna"));

        System.out.println(withoutEquals.size()); // 2

        // User overrides equals() and hashCode(): HashSet first uses hashCode()
        // to find the bucket, then equals() to check if an equal object is already there.
        // Both users have id 1, so the second one is a duplicate and is not added -> 1.
        // UserWithoutEquals uses the default methods from Object, which compare
        // memory addresses: the two objects are different instances -> 2.

    }



}
