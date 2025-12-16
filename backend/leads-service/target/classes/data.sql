-- Insert demo leads data
-- Note: Leads are created via contact form, but we add some demo data for testing

INSERT INTO leads (name, email, phone, message, source, status, created_at, updated_at)
SELECT 'John Doe', 'john.doe@example.com', '+1234567890', 'I am interested in your portfolio services. Can we schedule a call?', 'website', 'NEW', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM leads WHERE email = 'john.doe@example.com');

INSERT INTO leads (name, email, phone, message, source, status, created_at, updated_at)
SELECT 'Jane Smith', 'jane.smith@example.com', '+9876543210', 'Looking for a full-stack developer for our startup project.', 'website', 'CONTACTED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM leads WHERE email = 'jane.smith@example.com');

INSERT INTO leads (name, email, phone, message, source, status, created_at, updated_at)
SELECT 'Mike Johnson', 'mike.j@example.com', '+1122334455', 'We need help with microservices architecture. Your portfolio looks impressive!', 'website', 'QUALIFIED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM leads WHERE email = 'mike.j@example.com');

INSERT INTO leads (name, email, phone, message, source, status, created_at, updated_at)
SELECT 'Sarah Williams', 'sarah.w@example.com', NULL, 'Interested in DevOps consulting services for our cloud migration.', 'website', 'NEW', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM leads WHERE email = 'sarah.w@example.com');

INSERT INTO leads (name, email, phone, message, source, status, created_at, updated_at)
SELECT 'David Brown', 'david.brown@example.com', '+5566778899', 'Need help with Spring Boot microservices implementation.', 'website', 'CONTACTED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM leads WHERE email = 'david.brown@example.com');

