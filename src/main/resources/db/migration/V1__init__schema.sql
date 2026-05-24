-- PostgreSQL uses BIGSERIAL for auto-incrementing IDs

-- 1. Events table to manage inventory and pricing
CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    event_date TIMESTAMP NOT NULL,
    total_seats INTEGER NOT NULL,
    available_seats INTEGER NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    version INTEGER DEFAULT 0 -- For optimistic locking
);

-- 2. Updated Bookings table with foreign key to events
CREATE TABLE IF NOT EXISTS bookings (
    id BIGSERIAL PRIMARY KEY,
    user_id VARCHAR(255) NOT NULL,
    event_id BIGINT NOT NULL REFERENCES events(id),
    seat_number VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    booking_date TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    version INTEGER DEFAULT 0
);

-- 3. Payments table to track asynchronous payment workflows
CREATE TABLE IF NOT EXISTS payments (
    id BIGSERIAL PRIMARY KEY,
    booking_id BIGINT NOT NULL REFERENCES bookings(id),
    transaction_id VARCHAR(255) UNIQUE,
    payment_status VARCHAR(50) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_date TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance
CREATE INDEX IF NOT EXISTS idx_user_booking ON bookings(user_id);
CREATE INDEX IF NOT EXISTS idx_event_booking ON bookings(event_id);
CREATE INDEX IF NOT EXISTS idx_payment_booking ON payments(booking_id);