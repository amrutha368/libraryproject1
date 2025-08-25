# LibraryPortal (Tomcat 10 + PostgreSQL)

A minimal Java/Jakarta Servlet app to add/list books using PostgreSQL.

## Build
```bash
mvn package
```
produces `target/LibraryPortal-1.0-SNAPSHOT.war`.

## Configure DB
Edit `src/main/resources/db.properties` before building (or override file inside WAR).
Default:
```
db.url=jdbc:postgresql://localhost:5432/librarydb
db.user=libuser
db.password=libpass
```

## PostgreSQL schema
Run `db/schema.sql` on your database. The servlet also auto-creates the table if missing.

## Deploy to Tomcat
Copy the WAR to Tomcat `webapps` and ensure PostgreSQL JDBC driver is available (either in WAR or Tomcat/lib). Then start Tomcat and visit:
```
http://localhost:8080/LibraryPortal-1.0-SNAPSHOT/
```
