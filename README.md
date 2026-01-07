
# Online Cake Shop (JavaEE Servlet + JSP)

Generated project skeleton for the "Online Cake Shop" described in the Project Guide.

## How to run

1. Import the project into your IDE as a Maven project (NetBeans/Eclipse/IntelliJ).
2. Configure a MySQL database and run `sql/schema.sql` to create tables.
3. Update DB connection in `src/main/java/com/onlinecakeshop/util/DBUtil.java`.
4. Build and deploy to Tomcat (9+) or any Java EE servlet container:
   - `mvn package` -> deploy the WAR under `target/` to your container.
5. Open `http://localhost:8080/online-cake-shop/`

## What is included

- Basic models, DAOs, controllers (Servlets), JSP views, and SQL schema.
- This is a working skeleton; implement missing business logic and refine UI as needed.
