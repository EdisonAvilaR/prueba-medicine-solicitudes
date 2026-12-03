INSERT INTO medicine (name_medicine, type)
SELECT 'Losartán 50 mg', false
WHERE NOT EXISTS (SELECT 1 FROM medicine WHERE name_medicine = 'Losartán 50 mg');

INSERT INTO medicine (name_medicine, type)
SELECT 'Adalimumab 40 mg', true
WHERE NOT EXISTS (SELECT 1 FROM medicine WHERE name_medicine = 'Adalimumab 40 mg');

INSERT INTO medicine (name_medicine, type)
SELECT 'Metformina 850 mg', false
WHERE NOT EXISTS (SELECT 1 FROM medicine WHERE name_medicine = 'Metformina 850 mg');

INSERT INTO medicine (name_medicine, type)
SELECT 'Rivaroxabán 20 mg', true
WHERE NOT EXISTS (SELECT 1 FROM medicine WHERE name_medicine = 'Rivaroxabán 20 mg');