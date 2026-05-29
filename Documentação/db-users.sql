/*
 * Configuração de usuarios/grants
 */
-- permite de qualquer host (para testes)
CREATE USER IF NOT EXISTS 'financeiro'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON `aplicacoes-financeiras_db`.* TO 'financeiro'@'%';
FLUSH PRIVILEGES;

CREATE USER IF NOT EXISTS 'financeiro1'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON `aplicacoes-financeiras_db`.* TO 'financeiro1'@'%';
FLUSH PRIVILEGES;

CREATE USER IF NOT EXISTS 'financeiro2'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON `aplicacoes-financeiras_db`.* TO 'financeiro2'@'%';
FLUSH PRIVILEGES;

CREATE USER IF NOT EXISTS 'financeiro3'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON `aplicacoes-financeiras_db`.* TO 'financeiro3'@'%';
FLUSH PRIVILEGES;

CREATE USER IF NOT EXISTS 'financeiro4'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON `aplicacoes-financeiras_db`.* TO 'financeiro4'@'%';
FLUSH PRIVILEGES;