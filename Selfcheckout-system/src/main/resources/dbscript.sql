DROP USER SCO CASCADE;

CREATE USER SCO IDENTIFIED BY Changeme0;
ALTER USER SCO QUOTA UNLIMITED ON DATA;
ALTER USER SCO QUOTA UNLIMITED ON USERS;

GRANT CREATE SESSION TO SCO WITH ADMIN OPTION;
GRANT CONNECT TO SCO;
ALTER SESSION SET CURRENT_SCHEMA = SCO;

DROP TABLE Item cascade constraints;
DROP TABLE CustomerInfo cascade constraints;
DROP TABLE TransactionDetails cascade constraints;
DROP TABLE Transactions cascade constraints;

CREATE TABLE Item (
                      itemID varchar(2) PRIMARY KEY,
                      itemDesc varchar(20),
                      unitPrice number(5,2) );

CREATE TABLE CustomerInfo (
                              customerID varchar(2) PRIMARY KEY,
                              customerName varchar(30),
                              address varchar(20),
                              contactNumber int );

CREATE TABLE TransactionDetails (
                                    transactionNumber varchar(2) PRIMARY KEY,
                                    itemID varchar(2),
                                    quantity int);

CREATE TABLE Transactions(
                             transactionNumber varchar(2) primary key,
                             customerID varchar(2),
                             transactionDate date);


ALTER TABLE Transactions ADD CONSTRAINT fk_customerID FOREIGN KEY (customerID ) REFERENCES CustomerInfo(customerID );
ALTER TABLE TransactionDetails ADD CONSTRAINT fk_transactionNumber FOREIGN KEY (transactionNumber ) REFERENCES Transactions(transactionNumber );
ALTER TABLE TransactionDetails ADD CONSTRAINT fk_itemID FOREIGN KEY (itemID ) REFERENCES Item(itemID );

INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (01 , 'Coocoo Cola', 50.00);
INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (02 , 'Gardenya', 25.00);
INSERT INTO Item (itemID, itemDesc, unitPrice) VALUES (03 , 'Stick U', 60.00);

INSERT INTO CustomerInfo (customerID, customerName, address, contactNumber) VALUES (01, 'J. dela Cruz', 'Tagaytay', 09191112223);
INSERT INTO CustomerInfo (customerID, customerName, address, contactNumber) VALUES (02, 'A. Kenchum', 'Silang', 09991119219);
INSERT INTO CustomerInfo (customerID, customerName, address, contactNumber) VALUES (03, 'G. Viscon', 'Alfonso', null);

INSERT INTO ItemTransaction (transactionNumber, quantity, transactionDate) VALUES (01, '1', '04-11-2024');
INSERT INTO ItemTransaction (transactionNumber, quantity, transactionDate) VALUES (01, '2', '04-11-2024');
INSERT INTO ItemTransaction (transactionNumber, quantity, transactionDate) VALUES (02, '2', '04-11-2024');
INSERT INTO ItemTransaction (transactionNumber, quantity, transactionDate) VALUES (03, '1', '04-12-2024');
INSERT INTO ItemTransaction (transactionNumber, quantity, transactionDate) VALUES (04, '1', '04-12-2024');

commit;
