USE developer_collab_db;
INSERT INTO team_member (name, email, role) VALUES
('Aadhi D', 'aadhi@example.com', 'Project Lead'),
('Arun Kumar', 'arun@example.com', 'Backend Developer'),
('Vignesh', 'vignesh@example.com', 'Frontend Developer'),
('Karthik', 'karthik@example.com', 'Tester');
INSERT INTO project (project_name, description, status) VALUES
('Placement Tracker', 'Campus placement management system', 'IN_PROGRESS'),
('Expense Tracker API', 'Personal expense management API', 'COMPLETED'),
('Real-Time Chat App', 'WebSocket based chat application', 'IN_PROGRESS');
INSERT INTO task (title, assigned_to, status, priority) VALUES
('Create Login Module', 'Arun Kumar', 'COMPLETED', 'HIGH'),
('Develop Dashboard', 'Vignesh', 'IN_PROGRESS', 'HIGH'),
('Implement Task Management', 'Aadhi D', 'IN_PROGRESS', 'MEDIUM'),
('Testing and Bug Fixing', 'Karthik', 'PENDING', 'LOW');
