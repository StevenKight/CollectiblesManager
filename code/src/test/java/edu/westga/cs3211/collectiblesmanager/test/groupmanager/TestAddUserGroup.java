package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestAddUserGroup {

	private static ArrayList<String> groupNames;
	private static int groupsBefore;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Anja", "Remshagen");
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		groupsBefore = groups.size();
	}
	
	@BeforeEach
	public void setupEach() throws SQLException{
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		groupsBefore = groups.size();
		
		groupNames = new ArrayList<String>();
	}
	
	@AfterEach
	public void removeAdded() throws SQLException {
		for (String groupName : groupNames) {
			GroupManager.removeUserGroup(groupName);
		}
	}
	
	@Test
	void testOneGroup() throws SQLException {
		GroupManager.addUserGroup("Test Group");
		groupNames.add("Test Group");
		
		assertEquals(groupsBefore + 1, GroupManager.getUserGroups().size());
	}
	
	@Test
	void testMulitpleGroup() throws SQLException {
		GroupManager.addUserGroup("Test Group One");
		GroupManager.addUserGroup("Test Group Two");
		GroupManager.addUserGroup("Test Group Three");
		groupNames.add("Test Group One");
		groupNames.add("Test Group Two");
		groupNames.add("Test Group Three");
		
		assertEquals(groupsBefore + 3, GroupManager.getUserGroups().size());
	}
	
	@Test
	void testGroupAlreadyExists() throws SQLException {
		GroupManager.addUserGroup("Test Group");
		groupNames.add("Test Group");
		
		assertFalse(GroupManager.addUserGroup("Test Group"));
	}

}
