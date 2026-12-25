// Day 061 · Object Cloning, Copy Constructors and Shallow vs Deep Copy
// Copying an object graph: deep copy of a team with members
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.List;

class Member {
    String name;
    int tasksDone;
    Member(String n, int t) { name = n; tasksDone = t; }
    Member(Member other) { this(other.name, other.tasksDone); }       // copy constructor
    @Override public String toString() { return name + ":" + tasksDone; }
}

class Team {
    final String title;
    final List<Member> members = new ArrayList<>();
    Team(String title) { this.title = title; }
    Team(Team other) {                                                // deep copy
        this.title = other.title + " (copy)";
        for (Member m : other.members) members.add(new Member(m));
    }
}

public class Example3 {
    public static void main(String[] args) {
        Team t = new Team("Robotics");
        t.members.add(new Member("Zoya", 4));
        t.members.add(new Member("Arnav", 2));
        Team copy = new Team(t);
        t.members.get(0).tasksDone = 10;
        t.members.add(new Member("Bhavya", 1));
        System.out.println(t.title + " " + t.members);
        System.out.println(copy.title + " " + copy.members);
    }
}
