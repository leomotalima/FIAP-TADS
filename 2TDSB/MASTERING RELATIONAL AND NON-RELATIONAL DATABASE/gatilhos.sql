Triggers ou gatilhos são blocos PL/SQL disparados automática e implicitamente 
sempre que ocorrer um evento associado a uma tabela (INSERT, UPDATE ou DELETE).
Observe a seguir algumas das principais aplicações para as triggers:

Manutenção de tabelas.

Implementação de níveis de segurança mais complexos.
Geração de valores de colunas.

A sintaxe básica para criação de uma trigger é a seguinte:

CREATE OR REPLACE TRIGGER NOME_TRIGGER
 {BEFORE | AFTER} {INSERT | UPDATE | DELETE} OF 
(NOME_COLUNA1, NOME_COLUNA2 ...)
 ON NOME_TABELA
 FOR EACH ROW
 REFERENCING OLD AS ANTIGO NEW AS NOVO
 WHEN <CONDIÇÃO>
DECLARE
 ...
BEGIN
 ...
END;

Tempo
Os tempos de uma trigger podem ser:
BEFORE - antes do evento
AFTER - depois do evento

Evento
Os eventos de uma trigger podem ser:
INSERT
UPDATE
DELETE

A cláusula REFERENCING está substituindo as áreas de memória OLD e NEW por 
ANTIGO e NOVO

drop table produto cascade constraints;

CREATE TABLE PRODUTO (CODIGO NUMBER(4),VALOR NUMBER(7,2));

begin
INSERT INTO produto VALUES (1001, 2.55);
INSERT INTO produto VALUES (1002, 3.25);
INSERT INTO produto VALUES (1003, 2.85);
end;

drop table VALOR_PRODUTO
CREATE TABLE VALOR_PRODUTO (
 CODIGO NUMBER(4),
 VALOR_ANTERIOR NUMBER(7,2),
 VALOR_NOVO NUMBER(7,2));
 
CREATE OR REPLACE TRIGGER VERIFICA_VALOR
BEFORE UPDATE
OF VALOR
ON PRODUTO
FOR EACH ROW
BEGIN
INSERT INTO VALOR_PRODUTO
VALUES
(:OLD.CODIGO, :OLD.VALOR, :NEW.VALOR);
END;

UPDATE PRODUTO SET VALOR = 3.45 WHERE CODIGO = 1003;

SELECT * FROM valor_produto;
SELECT * FROM produto;

Exercício:
Criar um tabela de senhas e uma de auditoria que grave as alterações das senhas,
com codigo do usuário que alteroua senha, a senha antiga,a senha nova e a data
de modificação;

Criar um gatilho que monitore a inserção de novos produtos na tabela produto.
