-- Bookings
INSERT INTO bookings (member_name, total_price, booking_status)
VALUES
    ('Priya Sharma', 96.00, 'PENDING'),
    ('Rahul Mehta', 180.00, 'CONFIRMED'),
    ('Ananya Iyer', 45.00, 'COMPLETED'),
    ('Vikram Singh', 80.00, 'CANCELLED'),
    ('Neha Kapoor', 56.00, 'PENDING');

-- Booking Items
INSERT INTO booking_item (booking_id, desk_id, hours)
VALUES
    (1, 1, 8),
    (2, 3, 4),
    (3, 7, 5),
    (4, 10, 1),
    (5, 2, 3);
