package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestChangeCollection {

	private static Group group;
	
	@BeforeAll
	public static void initialSetup() throws SQLException {
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
	}
	
	@Test
	void testChangeGroupToExsistingGroup() throws SQLException {
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		group = groups.get(1);
		assertTrue(GroupManager.changeCollection(group.getName()));
		assertEquals(group, GroupManager.getCurrentGroup());
	}
	
	@Test
	void testChangeGroupToInvalidGroupName() throws SQLException {
		assertFalse(GroupManager.changeCollection("Invalid group name"));
	}

}
