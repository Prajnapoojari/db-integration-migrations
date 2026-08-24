INSERT INTO departments (name) VALUES
    ('Engineering'),
    ('Marketing'),
    ('Finance');

INSERT INTO employees (name, email, salary, department_id) VALUES
    ('Asha Rao', 'asha.rao@example.com', 65000.00, (SELECT id FROM departments WHERE name = 'Engineering')),
    ('Vikram Shah', 'vikram.shah@example.com', 52000.00, (SELECT id FROM departments WHERE name = 'Marketing')),
    ('Priya Nair', 'priya.nair@example.com', 58000.00, (SELECT id FROM departments WHERE name = 'Finance')),
    ('Karan Patel', 'karan.patel@example.com', 71000.00, (SELECT id FROM departments WHERE name = 'Engineering'));
