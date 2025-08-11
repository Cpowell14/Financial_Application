-- Author: Carter Powell

-- 1. A query to retrieve the major fields for every person
	
    select p.personId, p.brokerType, p.brokerCode, p.firstName, p.lastName, a.street, a.city, s.abbreviation as 'state', c.title as 'country', e.email
		from Person p left join Address a on a.addressId = p.addressId 
		left join State s on s.stateId = a.stateId left join Country c on c.countryId = a.countryId
		left join Email e on e.personId = p.personId;
    
-- 2. A query to retrieve the email(s) of a given person

	select e.email from Email e join Person p on p.personId = e.personId where p.personId = 2;

-- 3. A query to add an email to a specific person

	insert into Email(personId, emailId, email) values (2, 12, 'cuelit@yahoo.com');

-- 4. A query to change the email address of a given email record

	update Email set email = 'fakeEmail@outlook.com' where emailId = 12;

-- 5. A query (or series of queries) to remove a given person record

		delete from PortfolioManager where personId = 10;
		delete from PortfolioBeneficiary where personId = 10;
		delete from PortfolioOwner where personId = 10;
		delete from Email where personId = 10;
		delete from Person where personId = 10;

-- 6. A query to create a person record

		insert into Person(personId, brokerType, brokerCode, firstName, lastName, addressId) values (10, 'J', 'SEC750', 'Carroll', 'Eddie', 10);

-- 7. A query to get all the assets in a particular portfolio

		select pa. portfolioId, pa.assetId, a.assetCode, a.label from PortfolioAsset pa join Asset a on a.assetId = pa.assetId where pa.portfolioId = 6;

-- 8. A query to get all the assets of a particular person

	select pa.portfolioId, pa.assetId, a.assetCode, a.label, p.portfolioCode from Asset a 
		join PortfolioAsset pa on a.assetId = pa.assetId 
		join Portfolio p on pa.portfolioId = p.portfolioId 
		join PortfolioOwner po on p.ownerId = po.ownerId group by po.personId = 2;

-- 9. A query to create a new asset record

	insert into Deposit(depositId, assetId, apr, totalBalance) values (6, 10, 1.06, 55000.00);

-- 10. A query to create a new portfolio record

	insert into Portfolio(portfolioId, portfolioCode, beneficiaryId, managerId, ownerId) values (11, 'RGB049', 1, 2, 3);

-- 11. A query to associate a particular asset with a particular portfolio

	insert into PortfolioAsset(portfolioAssetId, assetId, portfolioId) values (12, 9, 11);

-- 12. A query to find the total number of portfolios owned by each person

	select p.firstName, p.lastName, count(por.portfolioId ) as 'Portfolios Owned' from Person p 
	left join PortfolioOwner po on p.personId = po.personId 
    join Portfolio por on por.ownerId = po.ownerId group by p.personId;

-- 13. A query to find the total number of portfolios managed by each person

	select p.firstName, p.lastName, count(po.portfolioId ) as 'Portfolios Managed' from Person p 
	left join PortfolioManager pm on p.personId = pm.personId 
    join Portfolio po on po.managerId = pm.managerId group by p.personId;

-- 14. A query to find the total value of all stocks in each portfolio (hint: you can take an aggregate of a mathematical expression)

	select p.portfolioId, p.portfolioCode, sum(s.price * s.numberOfShares) as 'Total Value' from Stock s 
    join PortfolioAsset pa on pa.assetId = s.assetID join Portfolio p on pa.portfolioId = p.portfolioId 
    group by s.assetId;

-- 15. A query to detect an invalid distribution of private investment assets (that is, a query to add up the stake percentage of each such asset and return a list of investments whose percentage exceeds 100%)

	select a.assetId, a.label, a.assetCode, i.percentOwn from Investment i join Asset a 
	on i.assetId = a.assetId where i.percentOwn > 100;
	