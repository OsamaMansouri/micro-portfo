#!/bin/bash
set -e

# Créer les bases de données si elles n'existent pas
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE DATABASE portfolio_portfolio_db;
EOSQL

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE DATABASE portfolio_leads_db;
EOSQL

# Donner les permissions
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    GRANT ALL PRIVILEGES ON DATABASE portfolio_portfolio_db TO $POSTGRES_USER;
    GRANT ALL PRIVILEGES ON DATABASE portfolio_leads_db TO $POSTGRES_USER;
EOSQL

# Se connecter à chaque base et donner les permissions sur le schéma
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "portfolio_portfolio_db" <<-EOSQL
    GRANT ALL PRIVILEGES ON SCHEMA public TO $POSTGRES_USER;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO $POSTGRES_USER;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO $POSTGRES_USER;
EOSQL

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "portfolio_leads_db" <<-EOSQL
    GRANT ALL PRIVILEGES ON SCHEMA public TO $POSTGRES_USER;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO $POSTGRES_USER;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO $POSTGRES_USER;
EOSQL

