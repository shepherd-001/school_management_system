-- 1. Insert classes
INSERT INTO classes (name, sections)
VALUES
  ('Primary 1', 'A,B,C'),
  ('Primary 2', 'A,B,C'),
  ('Primary 3', 'A,B,C')
ON CONFLICT (name) DO NOTHING;

-- 2. Insert 3 students
INSERT INTO users (name, email, role_id, created_dt, is_active, is_email_verified)
VALUES
  ('Alice Johnson', 'alice.johnson@student.com', 3, now(), true, true),
  ('Bob Smith', 'bob.smith@student.com', 3, now(), true, true),
  ('Charlie Brown', 'charlie.brown@student.com', 3, now(), true, true)
RETURNING id;

-- 3. Insert corresponding user_profiles
INSERT INTO user_profiles 
(user_id, gender, phone, dob, class_name, section_name, roll, current_address, permanent_address, father_name, mother_name, emergency_phone)
VALUES
  ((SELECT id FROM users WHERE email='alice.johnson@student.com'), 'Female', '08010000001', '2010-05-12', 'Primary 1', 'A', 1, '123 Main St', '123 Main St', 'Mark Johnson', 'Lisa Johnson', '08010000011'),
  ((SELECT id FROM users WHERE email='bob.smith@student.com'), 'Male', '08010000002', '2010-06-22', 'Primary 2', 'B', 2, '456 Oak St', '456 Oak St', 'John Smith', 'Mary Smith', '08010000012'),
  ((SELECT id FROM users WHERE email='charlie.brown@student.com'), 'Male', '08010000003', '2010-07-30', 'Primary 3', 'C', 3, '789 Pine St', '789 Pine St', 'Robert Brown', 'Anne Brown', '08010000013');
