package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_sameObject_returns_true() {
        Team t = Developer.getTeam();
        Team t1 = t;
        assertTrue(t.equals(t1), "Team should equal another Team set equal to Team");
    }

    @Test
    public void equals_differentType_returns_false() {
        Team t = Developer.getTeam();
        assertFalse(t.equals("not a team"), "Team shouldn't equal a different type object");
    }

    @Test
    public void equals_nullObject_returns_false() {
        Team t = Developer.getTeam();
        assertFalse(t.equals(null), "Team shouldn't equal a null object");
    }

    @Test
    public void equals_differentName_returns_false() {
        Team t = Developer.getTeam();
        Team t1 = new Team("f25-02");
        t1.addMember("NATHAN TUAN");
        t1.addMember("WILLIAM");
        t1.addMember("NIC XAVIER");
        t1.addMember("YI");
        t1.addMember("JOHN JAMES");
        t1.addMember("NOAH ZACHARY");
        assertFalse(t.equals(t1), "Teams with different names shouldn't be equal");
    }

    @Test
    public void equals_differentMembers_returns_false() {
        Team t = Developer.getTeam();
        Team t1 = new Team("f25-01");
        t1.addMember("Ryan C.");
        assertFalse(t.equals(t1), "Teams with different members shouldn't be equal");
    }

    @Test
    public void equals_sameTeam_returns_true() {
        Team t = Developer.getTeam();
        assertTrue(t.equals(t), "Team should be equal to itself");
    }

    @Test
    public void hashCode_returns_equal() {
        Team t = new Team("f25-01");
        t.addMember("Ryan C.");

        int result = t.hashCode();
        int expectedResult = -169349321;
        assertEquals(expectedResult, result);
    }

}
