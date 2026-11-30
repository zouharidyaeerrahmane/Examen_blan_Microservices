#!/bin/sh
set -eu
case "$DB_PASSWORD" in ''|*[!a-zA-Z0-9]*) echo 'DB_PASSWORD must be nonempty alphanumeric' >&2; exit 1;; esac
mysql -uroot -p"$MYSQL_ROOT_PASSWORD" <<SQL
CREATE DATABASE IF NOT EXISTS customers_db;
CREATE DATABASE IF NOT EXISTS inventory_db;
CREATE DATABASE IF NOT EXISTS orders_db;
CREATE USER IF NOT EXISTS 'customer_app'@'%' IDENTIFIED BY '$DB_PASSWORD';
CREATE USER IF NOT EXISTS 'inventory_app'@'%' IDENTIFIED BY '$DB_PASSWORD';
CREATE USER IF NOT EXISTS 'order_app'@'%' IDENTIFIED BY '$DB_PASSWORD';
GRANT ALL PRIVILEGES ON customers_db.* TO 'customer_app'@'%';
GRANT ALL PRIVILEGES ON inventory_db.* TO 'inventory_app'@'%';
GRANT ALL PRIVILEGES ON orders_db.* TO 'order_app'@'%';
SQL
