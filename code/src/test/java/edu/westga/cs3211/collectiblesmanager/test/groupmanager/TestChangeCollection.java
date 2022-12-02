package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestChangeCollection {

	private static Group group;
	@Test
	void testChangeGroupToExsistingGroup() throws SQLException {
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
		
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		group = groups.get(1);
		assertTrue(GroupManager.changeCollection(group.getName()));
	}
	
	@Test
	void testChangeGroupToInvalidGroupName() throws SQLException {
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
		
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		group = groups.get(1);
		assertFalse(GroupManager.changeCollection("Invalid group name"));
	}

}
