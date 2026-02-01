INSERT INTO customers (id, uuid, first_name, last_name, email, phone, tax_number, company_name, city, street,
                       street_number, zip_code, created_by, creation_date)
VALUES (1, '550e8400-e29b-41d4-a716-446655440001', 'Jan', 'Kowalski', 'j.kowalski@gmail.com', '+48600100200', NULL,
        NULL, 'Warszawa', 'Marszałkowska', '10', '00-001', 'System', NOW()),
       (2, '550e8400-e29b-41d4-a716-446655440002', 'Adam', 'Nowak', 'a.nowak@firma.pl', '+48500200300', '5250001122',
        'Nowak Tech Sp. z o.o.', 'Kraków', 'Pawia', '5', '31-154', 'System', NOW()),
       (3, '550e8400-e29b-41d4-a716-446655440003', 'Marta', 'Zielińska', 'marta.z@interia.pl', '+48700300400', NULL,
        NULL, 'Wrocław', 'Świdnicka', '12/4', '50-068', 'System', NOW()),
       (4, '550e8400-e29b-41d4-a716-446655440004', 'Piotr', 'Wiśniewski', 'biuro@soft-dev.com', '+48660440550',
        '8971002030', 'SoftDev Solutions', 'Gdańsk', 'Grunwaldzka', '102', '80-244', 'System', NOW()),
       (5, '550e8400-e29b-41d4-a716-446655440005', 'Anna', 'Wójcik', 'a.wojcik@gmail.com', '+48880550660', NULL, NULL,
        'Poznań', 'Półwiejska', '21', '61-885', 'System', NOW()),
       (6, '550e8400-e29b-41d4-a716-446655440006', 'Robert', 'Lewandowski', 'rl9@football.pl', '+48999111222',
        '1234567890', 'RL9 Management', 'Warszawa', 'Złota', '44', '00-120', 'System', NOW()),
       (7, '550e8400-e29b-41d4-a716-446655440007', 'Katarzyna', 'Mazur', 'k.mazur@onet.pl', '+48512332112', NULL, NULL,
        'Lublin', 'Lipowa', '2', '20-020', 'System', NOW()),
       (8, '550e8400-e29b-41d4-a716-446655440008', 'Tomasz', 'Kaczmarek', 'kontakt@bud-max.pl', '+48601601601',
        '7770008899', 'BUD-MAX Kaczmarek', 'Łódź', 'Piotrkowska', '150', '90-001', 'System', NOW()),
       (9, '550e8400-e29b-41d4-a716-446655440009', 'Małgorzata', 'Król', 'm.krol@wp.pl', '+48505505505', NULL, NULL,
        'Katowice', 'Mariacka', '8', '40-014', 'System', NOW()),
       (10, '550e8400-e29b-41d4-a716-446655440010', 'Łukasz', 'Szymański', 'l.szymanski@tech.com', '+48777888999',
        '6760001122', 'Szymanski IT', 'Szczecin', 'Wojska Polskiego', '1', '70-470', 'System', NOW());

SELECT setval('customers_seq', 51, true);