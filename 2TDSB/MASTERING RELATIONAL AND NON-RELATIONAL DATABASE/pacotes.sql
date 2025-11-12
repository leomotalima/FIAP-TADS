set serveroutput on
set verify off

CREATE OR REPLACE PACKAGE teste1 AS 
disciplina VARCHAR2(20) :='Mastering...';
unidade VARCHAR2(30) :='FIAP - Lins - Manhã';
END teste1;   

DECLARE
concatena VARCHAR2(100);
BEGIN
concatena := teste1.disciplina || ', on FIAP';
dbms_output.put_line(concatena);
END;

Criando o processo de cálculo de média usando packages
CREATE OR REPLACE PACKAGE pct_media 
AS 
nota1 number(3,1) := 10;
nota2 number(3,1) := 10;
nota3 number(3,1) := 10;
END pct_media;
DECLARE
    cal_media number(3,1);
BEGIN
    cal_media := (pct_media.nota1 + pct_media.nota2 + pct_media.nota3) / 3;
dbms_output.put_line(cal_media);
END;  
 
CREATE OR REPLACE PACKAGE pct_media1 as
FUNCTION calcular_media (n1 IN number, n2 in number, n3 in number) 
RETURN NUMBER;
END pct_media1;   
CREATE OR REPLACE PACKAGE BODY pct_media1 AS
    FUNCTION calcular_media (n1 IN number, n2 in number, n3 in number) 
    RETURN NUMBER
    IS
    v_media number:= 0;
    BEGIN
    v_media := (n1 + n2 + n3) / 3;
    RETURN v_media;
    END calcular_media;
END pct_media1;   
SELECT round(pct_media1.calcular_media(10,3,10),1) FROM dual;
SELECT round(pct_media1.calcular_media(&valor1,&valor2,&valor3),1) FROM dual;
 
 
drop table emp cascade constraints;
create table emp (empno number(3),
                  sal number(8,2));
insert into emp values (1,1000);  

CREATE OR REPLACE PACKAGE rh as
    FUNCTION descobrir_salario (p_id IN emp.empno%TYPE) 
        RETURN NUMBER;
    PROCEDURE reajuste(v_codigo_emp IN emp.empno%type,
                   v_porcentagem IN number DEFAULT 25);
END rh;   
CREATE OR REPLACE PACKAGE BODY rh AS
    FUNCTION descobrir_salario(p_id IN emp.empno%TYPE)
        RETURN NUMBER
        IS
            v_salario emp.sal%TYPE := 0;
        BEGIN
            SELECT sal INTO v_salario FROM emp WHERE empno = p_id;
            RETURN v_salario;
        END descobrir_salario;
    PROCEDURE reajuste(v_codigo_emp IN emp.empno%type,
                   v_porcentagem IN number DEFAULT 25)
    IS
    BEGIN
        UPDATE emp SET sal = sal + (sal *( v_porcentagem / 100 ) )
        where empno = v_codigo_emp;
    COMMIT;
    END reajuste;
END rh;

   DECLARE
    v_sal NUMBER(8,2);
BEGIN
    v_sal := rh.descobrir_salario(1);
    DBMS_OUTPUT.PUT_LINE(v_sal);
END;   
select * from emp;   
SELECT rh.descobrir_salario(1)FROM dual;
DECLARE
    v_sal NUMBER(8,2);
BEGIN
-- chamando a função
    v_sal := rh.descobrir_salario(1);
    DBMS_OUTPUT.PUT_LINE ('Salario atual - ' || v_sal);
--chamando o procedimento
    rh.reajuste(1);
    v_sal := rh.descobrir_salario(1);
    DBMS_OUTPUT.PUT_LINE ('Salario atualizado - ' || v_sal);
END;  

Exercício de aula

criar a tabela funcionario e a tabela cargo

Cargo >> id_cargo, nm_cargo, salario
Funcionario >> id_fun, nm_fun, dt_adm, fk_cargo
Dados>> Cargo >> 1, 'Prog Java', 12000
                 2, 'Qualidade', 8500
                 3, 'Arq Dados', 11500
        Funcionario >> 10, 'Ana Lúcia', '10-04-2000', 1
                       11, 'Roberto Carlos', '07-07-2007', 1
                       12, 'Julia Cassia', '22-12-2022', 2
                       13, 'Claudio Silva', 'Hoje', 2
                       14, 'Vanessa Glória', '15-10-2020', 3
Criar um pacote que liste os funcionários de cargo 'Programador Java'
Criar um pacote que mostre os funcionários com um aumento de 10% nos salários
Criar um pacote que junte os exercícios anteriores em um único pacote.
Não esqueça de criar os testes para visualizar os resultados dos pacotes criados.

