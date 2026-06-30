CREATE TABLE room (
    id SERIAL PRIMARY KEY,
    room_type VARCHAR,
    price INTEGER,
    capacity INTEGER,
    status VARCHAR
);