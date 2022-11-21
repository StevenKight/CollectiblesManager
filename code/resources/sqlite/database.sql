PRAGMA foreign_keys=OFF;
BEGIN TRANSACTION;

CREATE TABLE Users (
	username VARCHAR(40) PRIMARY KEY,
    userPassword VARCHAR(40) NOT NULL
);
INSERT INTO Users VALUES('Steven','Kight');
INSERT INTO Users VALUES('Jonathan','Corley');
INSERT INTO Users VALUES('Garrett','Brenner');
INSERT INTO Users VALUES('Gavin','Coppola');
INSERT INTO Users VALUES('Anja','Remshagen');
INSERT INTO Users VALUES('testuser','test');

CREATE TABLE Collectible (
	ID INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(40),
	collName VARCHAR(40),
    collCondition VARCHAR(6) NOT NULL CHECK (collCondition IN ('Bad', 'Good', 'Mint')),
    collYear INTEGER,
    FOREIGN KEY (username) REFERENCES Users(username)
);
INSERT INTO Collectible VALUES(1,'Steven','Mewtwo','Mint',2017);
INSERT INTO Collectible VALUES(2,'Steven','Raichu','Good',2017);
INSERT INTO Collectible VALUES(3,'Steven','Pikachu','Good',2014);
INSERT INTO Collectible VALUES(4,'Jonathan','Pikachu','Good',2020);
INSERT INTO Collectible VALUES(5,'testuser','testItem','Good',2020);
INSERT INTO Collectible VALUES(6,'testuser','testItem2','Good',2020);
DELETE FROM sqlite_sequence;
INSERT INTO sqlite_sequence VALUES('Collectible',0);

CREATE TABLE UserGroups ( 
    username VARCHAR(40),
    groupName VARCHAR(40),
    ID INTEGER,
    FOREIGN KEY (username) REFERENCES Users(username),
    FOREIGN KEY (ID) REFERENCES Collectible(ID),
    PRIMARY KEY (username, groupName, ID)
);
INSERT INTO UserGroups VALUES('testuser','testGroup',5);
INSERT INTO usergroups VALUES ("testuser", "testGroup2", null);

COMMIT;
