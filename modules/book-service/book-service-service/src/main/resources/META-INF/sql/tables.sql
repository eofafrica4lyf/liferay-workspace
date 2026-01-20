create table BOOK_Book (
	uuid_ VARCHAR(75) null,
	bookId LONG not null primary key,
	title VARCHAR(75) null,
	author VARCHAR(75) null,
	isbn VARCHAR(75) null,
	price DOUBLE
);

create table comemmanuelbookservice_Book (
	uuid_ VARCHAR(75) null,
	bookId LONG not null primary key,
	title VARCHAR(75) null,
	author VARCHAR(75) null,
	isbn VARCHAR(75) null,
	price DOUBLE
);