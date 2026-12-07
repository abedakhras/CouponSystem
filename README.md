# Coupon System

Final project for the **Advanced Java** course: a coupon management system built in core Java with JDBC and an Apache Derby database.

## Overview

The system has three types of clients, each with its own facade:

| Client | Facade | What it can do |
|---|---|---|
| Administrator | `AdminFacade` | Create, update, remove and list companies and customers |
| Company | `CompanyFacade` | Create, update, remove and list its coupons, filter by type |
| Customer | `CustomerFacade` | Purchase coupons, list purchased coupons by type or price |

Clients log in through the singleton `CouponSystem.login(name, password, clientType)`, which returns the matching facade.
A background thread (`DialyCouponExpirationTask`) runs daily and removes expired coupons.

## Architecture

```
src/
├── Beans/                      # Data objects: Company, Customer, Coupon, join beans
├── Enums/                      # ClientType, CouponType
├── daoInterfaces/              # DAO interfaces
├── dbdao/                      # JDBC implementations of the DAOs
├── db/ConnectionPool.java      # Singleton JDBC connection pool
├── facade/                     # Admin / Company / Customer facades
├── CouponSystem/               # Singleton entry point (login + daily task)
├── DialyCouponExpirationTask/  # Daily expired-coupon cleanup thread
├── CouponsExceptipn/           # CouponSystemException
└── *Tester.java                # Test/demo programs
```

Design patterns used: **Singleton** (CouponSystem, ConnectionPool), **DAO**, **Facade**.

## Tech stack

- Java SE 7+
- JDBC
- Apache Derby (network server) – `derbyclient.jar`
- Eclipse project files included

## Running

1. Start the Derby network server on `localhost:1527` and create the database `CouponSystemDB`.
2. Add `derbyclient.jar` to the project's build path (update the path in `.classpath` to match your machine).
3. Run `Tester.java` (or `AdminFacadeTester`, `CompanyFacadeTester`, `CustomerFacadeTester`).

## Author

Abed Elbasset Abed Elqader
