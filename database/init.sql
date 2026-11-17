-- Optional MySQL bootstrap. The database itself is created by the MySQL server using MYSQL_DATABASE.
-- Spring Data JPA creates/updates application tables in development (DDL_AUTO=update).
-- For controlled production releases, replace ddl-auto with validate and manage migrations explicitly.
CREATE DATABASE IF NOT EXISTS movie_booking CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
