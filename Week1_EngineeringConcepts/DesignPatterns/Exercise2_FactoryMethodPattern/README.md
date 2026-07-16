# Exercise 2 – Factory Method Pattern

## Problem Statement
Define an interface for creating objects but let subclasses decide which class to instantiate. This decouples the creator from the concrete products.

## Design
- **Product**: `Notification` interface
- **Concrete Products**: `EmailNotification`, `SMSNotification`, `PushNotification`
- **Creator**: `NotificationFactory` (abstract, with template method `sendNotification`)
- **Concrete Creators**: `EmailNotificationFactory`, `SMSNotificationFactory`, `PushNotificationFactory`
- **Helper**: `NotificationFactoryProvider` – static factory/registry by channel name

## How to Run
```bash
cd Week1_EngineeringConcepts/DesignPatterns
mvn compile exec:java -Dexec.mainClass="com.cognizant.dn5.factory.NotificationFactoryDemo"
```

## How to Test
```bash
mvn test -Dtest=NotificationFactoryTest
```
