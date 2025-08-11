
start transaction;

#Drops tables to ensure no duplicate tables

drop table if exists PortfolioAsset;
drop table if exists Stock;
drop table if exists Deposit;
drop table if exists Investment;
drop table if exists Asset;
drop table if exists Portfolio;
drop table if exists PortfolioOwner;
drop table if exists PortfolioBeneficiary;
drop table if exists PortfolioManager;
drop table if exists Email;
drop table if exists Person;
drop table if exists Address;
drop table if exists Country;
drop table if exists State;

create table Country (
	countryId int not null primary key auto_increment,
	title varchar(255) not null
)engine=InnoDB,collate=latin1_general_cs;

#Creates Country data
insert into Country(countryId, title) values (1, 'USA');
insert into Country(countryId, title) values (2, 'Canada');
insert into Country(countryId, title) values (3, 'Mexico');

create table State (
	stateId int not null primary key auto_increment,
	abbreviation varchar(255) not null
)engine=InnoDB,collate=latin1_general_cs;

#Create State data
insert into State(stateId, abbreviation) values (1, 'CT');
insert into State(stateId, abbreviation) values (2, 'MN');
insert into State(stateId, abbreviation) values (3, 'GA');
insert into State(stateId, abbreviation) values (4, 'TX');
insert into State(stateId, abbreviation) values (5, 'CA');
insert into State(stateId, abbreviation) values (6, 'WI');
insert into State(stateId, abbreviation) values (7, 'ND');
insert into State(stateId, abbreviation) values (8, 'SC');

create table Address (
	addressId int not null primary key auto_increment,
    street varchar(255) not null,
    city varchar(255) not null,
    zipcode varchar(255),
    stateId int not null,
    countryId int not null,
    foreign key (stateId) references State(stateId),
    foreign key (countryId) references Country(countryId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates Address data
insert into Address(street, city, zipcode, stateId, countryId) values ('237 South Longbranch Ave', 'Middletown', 06457, 1, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (2, '915 W. Thatcher Rd', 'Burnsville', 55337, 2, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (3, '248 Howard Street', 'Hinesville', 31313, 3, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (4, '9716 Windall Street', 'Corpus Christi', 78418, 4, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (5, '206 Sheffield St', 'Banning', 92220, 5, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (6, '7091 Euclid Lane', 'De Pere', 54115, 6, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (7, '54 Birchpond Ave', 'Simpsonville', 29680, 8, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (8, '7843 Augusta Ave', 'Bismarck', 58501, 7, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (9, '90 Wild Rose St', 'Oconomowoc', 53066, 6, 1);
insert into Address(addressId, street, city, zipcode, stateId, countryId) values (10, '89 N. Walnut Ave', 'De Pere', 54115, 6, 1);

create table Person (
	personId int not null primary key auto_increment,
	brokerType varchar(255),
    personCode varchar(255),
	brokerCode varchar(255),
	firstName varchar(255) not null,
	lastName varchar(255) not null,
    addressId int not null,
    foreign key (addressId) references Address(addressId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates Person data
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (1, null, null, 'Olga', 'Lyons', 1);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (2, 'E', 'SEC200', 'Cruz', 'Rosalie', 2);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (3, 'J', 'SEC400', 'Barrett', 'Nathan', 3);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (4, 'E', 'SEC350', 'Owen', 'Grant', 4);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (5, null, null, 'Williamson', 'Jane', 5);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (6, 'J', 'SEC900', 'McDonald', 'Mae', 6);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (7, 'E', 'SEC890', 'Hamilton', 'Velma', 7);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (8, 'J', 'SEC265', 'Gibson', 'Everett', 8);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (9, null, null, 'Nelson', 'Nichole', 9);
insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (10, 'J', 'SEC750', 'Carroll', 'Eddie', 10);

create table Email (
	emailId int not null primary key auto_increment,
	email varchar(255) not null,
    personId int not null,
    foreign key (personId) references Person(personId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates Email data
insert into Email(personId, emailId, email) values (1, 1,'pgolle@yahoo.ca');
insert into Email(personId, emailId, email) values (1, 2,'xtang@outlook.com');
insert into Email(personId, emailId, email) values (2, 3,'fhirsch@mac.com');
insert into Email(personId, emailId, email) values (3, 4,'doormat@yahoo.com');
insert into Email(personId, emailId, email) values (4, 5,'graham@verizon.net');
insert into Email(personId, emailId, email) values (5, 6,'parrt@comcast.net');
insert into Email(personId, emailId, email) values (6, 7,'hampton@msn.com');
insert into Email(personId, emailId, email) values (7, 8,'pizza@att.net');
insert into Email(personId, emailId, email) values (7, 9,'thurston@me.com');
insert into Email(personId, emailId, email) values (8, 10,'jpflip@live.com');
insert into Email(personId, emailId, email) values (10, 11,'lbaxter@hotmail.com');

create table PortfolioOwner (
	ownerId int not null primary key auto_increment,
	personId int not null
)engine=InnoDB,collate=latin1_general_cs;

#Creates Owners for the Portfolios
insert into PortfolioOwner(ownerId, personId) values (1, 1);
insert into PortfolioOwner(ownerId, personId) values (2, 6);
insert into PortfolioOwner(ownerId, personId) values (3, 2);
insert into PortfolioOwner(ownerId, personId) values (4, 7);
insert into PortfolioOwner(ownerId, personId) values (5, 3);
insert into PortfolioOwner(ownerId, personId) values (6, 8);
insert into PortfolioOwner(ownerId, personId) values (7, 4);
insert into PortfolioOwner(ownerId, personId) values (8, 9);
insert into PortfolioOwner(ownerId, personId) values (9, 5);
insert into PortfolioOwner(ownerId, personId) values (10, 10);

create table PortfolioBeneficiary (
	beneficiaryId int not null primary key auto_increment,
	personId int not null
)engine=InnoDB,collate=latin1_general_cs;

#Creates Beneficiaries for the Portfolios
insert into PortfolioBeneficiary(beneficiaryId, personId) values (1, 9);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (2, 7);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (3, 5);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (4, 3);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (5, 1);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (6, 10);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (7, 8);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (8, 6);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (9, 4);
insert into PortfolioBeneficiary(beneficiaryId, personId) values (10, 2);

create table PortfolioManager (
	managerId int not null primary key auto_increment,
	personId int not null
)engine=InnoDB,collate=latin1_general_cs;

#Creates Managers for the Portfolios
insert into PortfolioManager(managerId, personId) values (1, 3);
insert into PortfolioManager(managerId, personId) values (2, 9);
insert into PortfolioManager(managerId, personId) values (3, 2);
insert into PortfolioManager(managerId, personId) values (4, 5);
insert into PortfolioManager(managerId, personId) values (5, 8);
insert into PortfolioManager(managerId, personId) values (6, 1);

create table Portfolio (
	portfolioId int not null primary key auto_increment,
    portfolioCode varchar(255) not null,
    beneficiaryId int,
    managerId int,
    ownerId int not null,
    foreign key (beneficiaryId) references PortfolioBeneficiary(beneficiaryId),
    foreign key (managerId) references PortfolioManager(managerId),
    foreign key (ownerId) references PortfolioOwner(ownerId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates Data for Portfolios
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (1, 'LMN002', 1, 2, 3);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (2, 'BOO123', 2, 3, 1);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (3, 'UPS778', 3, 2, 1);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (4, 'ATM234', 4, 3, 2);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (5, 'TSA650', 5, 6 ,2);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (6, 'FTW495', 4, 6, 2);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (7, 'ORD556', 5, 6, 4);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (8, 'WTD500', 1, 4, 5);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (9, 'AMD022', 5, 2, 1);
insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (10, 'MSI534', 2, 5, 6);

create table Asset (
	assetId int not null primary key auto_increment,
    assetCode varchar(255) not null,
    label varchar(255) not null
)engine=InnoDB,collate=latin1_general_cs;

#Enters and links Portfolios to Assets
insert into Asset(assetId, assetCode, label) values (1, 'GOO009', 'Savings Account');
insert into Asset(assetId, assetCode, label) values (2, 'DFA008', 'FilmDum');
insert into Asset(assetId, assetCode, label) values (3, 'SAW007', 'Savings Account');
insert into Asset(assetId, assetCode, label) values (4, 'LKA006', 'Microcirct');
insert into Asset(assetId, assetCode, label) values (5, 'NME005', 'Savings Account');
insert into Asset(assetId, assetCode, label) values (6, 'HGT004', 'Korruptness');
insert into Asset(assetId, assetCode, label) values (7, 'FPT003', '5-year CD');
insert into Asset(assetId, assetCode, label) values (8, 'JGH002', 'Scopeman');
insert into Asset(assetId, assetCode, label) values (9, 'PTI001', 'Cornlabs');
insert into Asset(assetId, assetCode, label) values (10, 'WQS000', 'Savings Account');
insert into Asset(assetId, assetCode, label) values (13, 'INS250', 'Burger Fund');

create table Stock (
	stockId int not null primary key auto_increment,
	assetId int not null,
	symbol varchar(255) not null,
	betaMeasure double not null,
	quarterlyDividend double not null,
	rateOfReturn double not null,
	price double not null,
    foreign key (assetId) references Asset(assetId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates mock Stock data
insert into Stock(stockId, assetId, quarterlyDividend, rateOfReturn, betaMeasure, symbol, price) values (1, 2, 0.0, 4.9, -0.25, 'FLDM', 200.50);
insert into Stock(stockId, assetId, quarterlyDividend, rateOfReturn, betaMeasure, symbol, price) values (2, 6, 100.0, 2.5, 0.15, 'KRPT', 150.00);

create table Deposit (
	depositId int not null primary key auto_increment,
	assetId int not null,
    apr double not null,
	foreign key (assetId) references Asset(assetId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates mock Deposit data
insert into Deposit(depositId, assetId, apr) values (1, 1, 1.01);
insert into Deposit(depositId, assetId, apr) values (2, 3, 1.03);
insert into Deposit(depositId, assetId, apr) values (3, 5, 1.05);
insert into Deposit(depositId, assetId, apr) values (4, 7, 4.50);
insert into Deposit(depositId, assetId, apr) values (5, 10, 1.02);

create table Investment (
	investmentId int not null primary key auto_increment,
    assetId int not null,
    quarterlyDividend double not null,
    omega double not null,
    rateOfReturn double not null,
    totalValue double not null,
    foreign key (assetId) references Asset(assetId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates mock Investment data
insert into Investment(investmentId, assetId, quarterlyDividend, rateOfReturn, omega, totalValue) values (1, 4, 5000.00, 0.50, 0.45, 100.00);
insert into Investment(investmentId, assetId, quarterlyDividend, rateOfReturn, omega, totalValue) values (2, 8, 1000.00, 0.25, 0.10, 100.00);
insert into Investment(investmentId, assetId, quarterlyDividend, rateOfReturn, omega, totalValue) values (3, 9, 10500.00, 1.50, 0.35, 200.00);
insert into Investment(investmentId, assetId, quarterlyDividend, rateOfReturn, omega, totalValue) values (4, 13, 100.00, 1.75, 0.67, 500.00);


create table PortfolioAsset (
portfolioAssetId int not null primary key auto_increment,
portfolioId int not null,
assetId int not null,
totalValue double,
foreign key (assetId) references Asset(assetId),
foreign key (portfolioId) references Portfolio(portfolioId)
)engine=InnoDB,collate=latin1_general_cs;

#Creates mock PortfolioAsset data
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (1, 1, 1, 10000.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (2, 2, 3, 500.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (3, 3, 2, 1000.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (4, 4, 5, 50.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (5, 5, 8, 50000.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (6, 6, 7, 2500.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (7, 7, 4, 45000.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (8, 8, 6, 2.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (9, 9, 10, 50.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (10, 10, 4, 35000.00);
insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId, totalValue) values (11, 13, 9, 1.00);


