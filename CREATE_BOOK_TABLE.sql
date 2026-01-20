-- SQL script to create BOOK_Book table manually
-- Run this in your Liferay database

-- Create the table
create table BOOK_Book (
	uuid_ VARCHAR(75) null,
	bookId LONG not null primary key,
	title VARCHAR(75) null,
	author VARCHAR(75) null,
	isbn VARCHAR(75) null,
	price DOUBLE
);

-- Create index
create index IX_8EDEDF6F on BOOK_Book (uuid_);

-- Note: No sequences needed for this table (uses CounterLocalService)
