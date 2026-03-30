-- Xóa dữ liệu cũ theo thứ tự đúng (bảng liên kết trước)
DELETE FROM account_role;
DELETE FROM account;
DELETE FROM role;

-- 1. Chèn dữ liệu vào bảng role
INSERT INTO role (id, name) VALUES (1, 'ROLE_ADMIN'), (2, 'ROLE_USER');

-- 2. Chèn dữ liệu vào bảng account (Mật khẩu: 123456)
INSERT INTO account (id, login_name, password) VALUES 
(1, 'admin', '$2a$12$S38D55tb/r/ag3pLeFZDlOanMvZGptDj62C8dkvjBYDEPXeCqfnu.'),
(2, 'user1', '$2a$12$PmWJzd71bJeakxElvab9LdnMUPUHL3h0UqiqM7rjHd9B32mDxY7y');

-- 3. Gán quyền cho tài khoản
INSERT INTO account_role (account_id, role_id) VALUES 
(1, 1), -- admin có quyền ROLE_ADMIN
(2, 2); -- user1 có quyền ROLE_USER
