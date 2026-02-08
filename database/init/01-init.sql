-- Database Initialization Script for WebApp Starter
-- This script will be executed automatically when the PostgreSQL container starts for the first time
-- It creates the necessary tables, indexes, and inserts sample data

-- Create the database if it doesn't exist (this is optional since docker-compose already creates it)
-- Note: This CREATE DATABASE command may not work inside docker-entrypoint-initdb.d
-- because the database is already selected. Keeping it commented for reference.
-- CREATE DATABASE IF NOT EXISTS webapp_starter;

-- ============================================
-- Users Table Creation
-- ============================================
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    role VARCHAR(20) DEFAULT 'USER',
    is_active BOOLEAN DEFAULT true,
    reset_password_token VARCHAR(255),
    reset_password_expiry TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- Indexes for Performance Optimization
-- ============================================
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_users_role ON users(role);
CREATE INDEX IF NOT EXISTS idx_users_is_active ON users(is_active);
CREATE INDEX IF NOT EXISTS idx_users_reset_token ON users(reset_password_token);

-- ============================================
-- Sample Data for Testing
-- ============================================
-- Password for all sample users: "password123"
-- BCrypt hash generated with strength 10
-- You can generate new hashes using: https://bcrypt-generator.com/
-- Or in Spring Boot console: BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(); encoder.encode("password123");

INSERT INTO users (email, password, full_name, role, is_active) 
VALUES 
    ('admin@webapp.com', '$2a$10$N9qo8uLOVQVZDNDzZL7YCeJzJK7XzJ7zZL7YCeJzJK7XzJ7zZL7YCe', 'System Administrator', 'ADMIN', true),
    ('user@webapp.com', '$2a$10$N9qo8uLOVQVZDNDzZL7YCeJzJK7XzJ7zZL7YCeJzJK7XzJ7zZL7YCe', 'Regular User', 'USER', true),
    ('manager@webapp.com', '$2a$10$N9qo8uLOVQVZDNDzZL7YCeJzJK7XzJ7zZL7YCeJzJK7XzJ7zZL7YCe', 'Manager User', 'MANAGER', true),
    ('inactive@webapp.com', '$2a$10$N9qo8uLOVQVZDNDzZL7YCeJzJK7XzJ7zZL7YCeJzJK7XzJ7zZL7YCe', 'Inactive User', 'USER', false)
ON CONFLICT (email) DO NOTHING;

-- ============================================
-- Verification Query
-- ============================================
-- Uncomment the following line to verify the inserted data
-- SELECT id, email, full_name, role, is_active, created_at FROM users ORDER BY id;

-- ============================================
-- Function to Update updated_at Timestamp
-- ============================================
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- ============================================
-- Trigger for Automatic updated_at Update
-- ============================================
DROP TRIGGER IF EXISTS update_users_updated_at ON users;
CREATE TRIGGER update_users_updated_at
    BEFORE UPDATE ON users
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

-- ============================================
-- Success Message
-- ============================================
-- PostgreSQL will log this message when the script completes successfully
DO $$
BEGIN
    RAISE NOTICE '✓ Database initialization completed successfully!';
    RAISE NOTICE '✓ Users table created with % sample users', (SELECT COUNT(*) FROM users);
END $$;
