Aula 1 - 10/02

set serveroutput on -- habilita o servidor de saída de dados

begin
    dbms_output.put_line('Bom dia');
end;

-- concatenando texto com números || pipe pipe
begin
    dbms_output.put_line('Novo salário R$ '|| 1212 * 1.25);
end;

declare
    v_sal_min number(10,2) := 1518;
    v_sal_reaj number(10,2);
begin
    v_sal_reaj := v_sal_min * 1.25;
    dbms_output.put_line('Novo salário R$ '|| v_sal_reaj);
end;

--Criar um bloco PL-SQL para calcular o valor em REAIS de 45 dólares, 
--sendo que o valor do câmbio a ser considerado é de R$????.

set VERIFY off -- desabilita a verificação da vm

declare
    v_dolar number(10,2) := &valor_cotacao;
    v_real v_dolar%type;
begin
    v_real := v_dolar * 45;
    dbms_output.put_line('Cotação dólar - 14/02/2025 US$ '||v_dolar);
    dbms_output.put_line('Converção de US$45 para R$ '||v_real);
end;

--Criar um bloco pl com entrada de dados em tempo de execução (variavel
--de substituição) para um valor em real ser convertido em dólar.

--declarando as variaveis de memória
declare
--recebe a cotação atual do dólar
    v_dolar number(10,2) := &valor_cotacao;
--recebe o motante em real
    v_real v_dolar%type := &valor_real;
--responsável pelo processamento
    v_resul v_dolar%type;
begin
--iniciando o programa
--realizando o processamento
    v_resul := v_real / v_dolar;
--exibindo os resultados
    dbms_output.put_line('Cotação dólar - 14/02/2025 US$ '||v_dolar);
    dbms_output.put_line('Total em Real R$ '||v_real);
    dbms_output.put_line('Valor convertido para US$ '||v_resul);
--encerrando o programa
end;

Criar um bloco PL-SQL para calcular o valor das parcelas de uma compra de um carro,
nas seguintes condições: 
OBSERVAÇÃO: 
1 - Parcelas para aquisição em 10 pagamentos. 
2 - O valor da compra deverá ser informado em tempo de execução. 
3 – O valor total dos juros é de 3% e deverá ser aplicado sobre o montante 
financiado 
4 – No final informar o valor de cada parcela.

declare
    v_bem number(10,2) := &valor_do_carro;
    v_parc v_bem%type := (v_bem * 1.03)/10;
begin
    dbms_output.put_line('Valor do veículo - R$ '||v_bem);
    dbms_output.put_line('Valor das prestações - R$ '||v_parc);
end;

Criar um bloco PL-SQL para calcular o valor de cada parcela de uma compra de um
carro, nas seguintes condições:
- Parcelas para aquisição em 6 pagamentos. 
- Parcelas para aquisição em 12 pagamentos. 
- Parcelas para aquisição em 18 pagamentos. 
OBSERVAÇÃO: 
1 – Deverá ser dada uma entrada de 20% do valor da compra. 
2 – Deverá ser aplicada uma taxa juros, no saldo restante, nas seguintes 
condições: 
3 – No final informar o valor das parcelas para as 3 formas de pagamento, 
com o Valor de aquisição de 10.000.
A – Pagamento em 6 parcelas: 10%. 
B – Pagamento em 12 parcelas: 15%. 
C – Pagamento em 18 parcelas: 20%. 


*********** Aula 2 - 21/02/25

set serveroutput on
set verify off

declare    
	v_carro number(10,2) := &valor_bem * 0.8;    
	v_presta v_carro%type;    
begin   
	v_presta := (v_carro * 1.1) / 6;    
	dbms_output.put_line('Valor da prestação em 6x: '||v_presta); 
    v_presta := (v_carro * 1.15) / 12;    
	dbms_output.put_line('Valor da prestação em 12x: '||v_presta);
    v_presta := (v_carro * 1.2) / 18;   
	dbms_output.put_line('Valor da prestação em 18x: '||v_presta);
end;

declare 
    v_sx char(1) := '&sexo';
begin
    if v_sx = 'F' or v_sx = 'f' then
        dbms_output.put_line('Feminino');
    elsif v_sx = 'M' or v_sx = 'm' then
        dbms_output.put_line('Masculino');
    else
        dbms_output.put_line('outros');
    end if;
end;

declare 
    v_sx char(1) := upper('&sexo');
begin
    if v_sx = 'F' then
        dbms_output.put_line('Feminino');
    elsif v_sx = 'M' then
        dbms_output.put_line('Masculino');
    else
        dbms_output.put_line('outros');
    end if;
end;

Atualizar o exercício anterior (prestações) solicitando a entrada da 
prestação e exibindo apenas o valor da prestação escolhida. Caso seja
informada uma prestação fora da existente informe: 
Número de prestações inválida.

declare    
	v_carro number(10,2) := &valor_bem * 0.8;    
	v_presta v_carro%type := &n_presta;
begin   
    if v_presta = 6 then
        v_presta := (v_carro * 1.1) / 6;    
        dbms_output.put_line('Valor da prestação em 6x: '||v_presta); 
    elsif v_presta = 12 then
        v_presta := (v_carro * 1.15) / 12;    
        dbms_output.put_line('Valor da prestação em 12x: '||v_presta);
    elsif v_presta = 18 then
        v_presta := (v_carro * 1.2) / 18;   
        dbms_output.put_line('Valor da prestação em 18x: '||v_presta);
    else 
        dbms_output.put_line('Número de prestações inválida');
    end if;
end;




Exercício: Verificador de Idade para Votação
Escreva um programa em PlSql que verifique se uma pessoa é maior de idade e 
se ela pode votar. O programa deve seguir as seguintes regras:

Uma pessoa é maior de idade se tiver 18 anos ou mais.
O voto é obrigatório para pessoas com idade entre 18 e 70 anos.
O voto é facultativo para pessoas com idade abaixo de 18 anos ou acima de 70 anos.
Requisitos do exercício:
Solicitar ao usuário que informe sua idade.
O programa deve verificar se a pessoa é maior de idade.
Com base na idade, o programa deve informar:
Se a pessoa pode votar.
Se o voto é obrigatório ou facultativo.
Caso a pessoa tenha menos de 18 anos, deve informar que a pessoa não pode votar.
Exemplo de saída:
Idade: 16
Resultado: Você não pode votar.
Idade: 25
Resultado: O voto é obrigatório.
Idade: 75
Resultado: O voto é facultativo.

***********AULA 3 - 28/02
set serveroutput on
set verify off

select * from boletim1;
update boletim1 set media = null, situacao = null;
desc boletim1

declare
    v_disc varchar(10) := '&Disciplina';
    v_cp1 number(4,2);
    v_cp2 v_cp1%type;
    v_cp3 v_cp1%type;
    v_media v_cp1%type;
    v_situa varchar(20);
begin
    select cp1, cp2, cp3 into v_cp1, v_cp2, v_cp3
    from boletim1 where disciplina = v_disc;
    v_media := (v_cp1 + v_cp2 + v_cp3) / 3;
    if v_media >= 7 then
        v_situa := 'Aprovado';
    elsif v_media >= 5 and v_media < 7 then
        v_situa := 'Exame';
    else
        v_situa := 'Reprovado';
    end if;
    update boletim1 set media = v_media, situacao = v_situa
    where disciplina = v_disc;
    --dbms_output.put_line(v_disc||' - '||v_cp1||' - '||v_cp2||' - '||v_cp3);
    --dbms_output.put_line(v_media||' - '||v_situa);
end;

select * from boletim1;

Aula 4 - 11/03

CP1 - 18/03

set serveroutput on
set verify off

DECLARE 
    v_tabuada number(2) := &tabuada;
	V_CONTADOR NUMBER(2):= 0; 
BEGIN 
LOOP 	
DBMS_OUTPUT.PUT_LINE(V_CONTADOR||' X '||v_tabuada||' = '||v_contador * v_tabuada); 
	V_CONTADOR := V_CONTADOR + 1; 
	EXIT WHEN V_CONTADOR > 10; 
END LOOP; 
END;

DECLARE 
    v_tabuada number(3) := &tabuada;
    V_CONTADOR NUMBER(2):= 0; 
BEGIN 
WHILE V_CONTADOR <= 10 LOOP
DBMS_OUTPUT.PUT_LINE(V_CONTADOR||' X '||v_tabuada||' = '||v_contador * v_tabuada); 
V_CONTADOR := V_CONTADOR + 1; 
END LOOP; 
END;

DECLARE
    V_TABUADA NUMBER(3) := &tabuada;
BEGIN 
    FOR V_CONTADOR IN 0..10 LOOP 	
DBMS_OUTPUT.PUT_LINE(V_CONTADOR||' X '||v_tabuada||' = '||v_contador * v_tabuada); 
    end loop;
END;

Pares e ímpares

declare
    inicio number(3) := &inicio;
    fim inicio%type  := &fim;
    c_par inicio%type := 0;
    c_impar inicio%type := 0;
begin
    for conta in inicio..fim loop
        if mod(conta,2) = 0 then
            c_par := c_par + 1;
        else
            c_impar := c_impar + 1;
        end if;
    end loop;
dbms_output.put_line('Total Pares: '||c_par||' - Total ímpares: '||c_impar);
end;
    
Aula - 08/04/25

set serveroutput on
set verify off
create table teste_exc (codigo number(2) primary key);
insert into teste_exc values (1);

Exception - tratamento de erros - pré definida

DECLARE
	...
BEGIN	
	...
	EXCEPTION
		WHEN NOME_DA_EXCEÇÃO THEN
		RELAÇÃO_DE_COMANDOS;
		WHEN NOME_DA_EXCEÇÃO THEN
		RELAÇÃO_DE_COMANDOS;
		...
END;

Exemplo
drop table aluno
create table aluno (ra number(1), nome varchar(20));
delete from aluno where ra = 4;
alter table aluno modify ra number(1) primary key;
insert into aluno values (1,'Marcel');
insert into aluno values (2,'Adriana');
insert into aluno values (3,'Samuel');
commit;

begin
    insert into aluno values (&ra, '&nome');
    exception
        when dup_val_on_index then
        dbms_output.put_line('Ra já existente');
end;


select * from aluno;

DECLARE
	V_RA ALUNO.RA%TYPE := &ra;
	V_NOME ALUNO.NOME%TYPE;
BEGIN
	SELECT NOME INTO V_NOME FROM ALUNO WHERE RA = V_RA;
	DBMS_OUTPUT.PUT_LINE(V_RA ||' - '|| V_NOME);
	EXCEPTION
		WHEN NO_DATA_FOUND THEN
			DBMS_OUTPUT.PUT_LINE ('Não há nenhum aluno com este RA');
		WHEN TOO_MANY_ROWS THEN
			DBMS_OUTPUT.PUT_LINE ('Há mais de um aluno com este RA');
END;

Personalizada

DECLARE
	NOME_DA_EXCEÇÃO EXCEPTION;
BEGIN
	...
	IF ... THEN
		RAISE NOME_DA_EXCEÇÃO;
	END IF;
	...
	EXCEPTION
		WHEN NOME_DA_EXCEÇÃO THEN
		RELAÇÃO_DE_COMANDOS
END;


DECLARE
	V_CONTA NUMBER(2);
	TURMA_CHEIA EXCEPTION;
BEGIN
	SELECT COUNT(RA) INTO V_CONTA FROM ALUNO;
	IF V_CONTA = 5 THEN 
		RAISE TURMA_CHEIA;
	ELSE 
		INSERT INTO ALUNO VALUES (&ra,'&nome');
	END IF;
	EXCEPTION
        WHEN TURMA_CHEIA THEN
		DBMS_OUTPUT.PUT_LINE('Não foi possível incluir: turma cheia');
END;

select * from aluno;
delete from aluno where ra = 4;

Aula - 29/04/25

set serveroutput on
set verify off

Funções

CREATE OR REPLACE FUNCTION nome_função (p1 in, p1 out, p1 in_out, p2...)
RETURN tipo_dados
IS
    variaveis locais
BEGIN
    programação    
 RETURN nome_função;
END;

IN (padrão): Passa um valor do ambiente chamador para function/procedure
e este valor não pode ser alterado dentro dela (passagem de parâmetro
por valor).

OUT: Passa um valor da function/procedure para o ambiente chamador
(passagem de parâmetro por referência).

IN OUT: Passa um valor do ambiente chamador para a function/procedure.
Esse valor pode ser alterado dentro da function/procedure e retornar 
com o valor atualizado para o ambiente chamador (passagem de parâmetro
por referência).

Chamada, passagem de parâmetros, saída de dados

SELECT nome_função(valor1,valorn) FROM dual;

Exemplo:
drop table funcionarios_tbl cascade constraints;
create table funcionarios_tbl
(primeiro_nome varchar(30),
 id number(2));
 
 insert into funcionarios_tbl values ('Marcel', 10);
 insert into funcionarios_tbl values ('Andrea', 20);
 insert into funcionarios_tbl values ('Samuel', 90);
 commit;

CREATE OR REPLACE FUNCTION primeiro_nome_func
RETURN VARCHAR
IS
  emp_name VARCHAR(20);
BEGIN
    SELECT primeiro_nome INTO emp_name  FROM funcionarios_tbl 
    WHERE ID = 90;
    RETURN emp_name;
END;

SELECT primeiro_nome_func FROM dual;

select * from funcionarios_tbl;

create or replace function teste_soma (p1 in number, p2 in number)
return number
is
soma number(4);
begin
    soma := p1 + p2;
    return soma;
end;

select teste_soma(10,15) from dual;

set serveroutput on
declare
    n1 number(4) := &valor1;
    -- usando a herança com%type - tipo + tamanho
    -- usando entrada de dados via teclado &
    n2 n1%type   := &valor2;
    re n1%type;
begin
    --chamando a função via variavel de memoria
    re := teste_soma(n1, n2);
    dbms_output.put_line(re);
end;

Criar uma função que analise dois valores numéricos inteiros 
e retorne o maior deles.

Criar uma tabela que represente:
Aluno
Disciplina
Notas_faltas

Preencher com dados, 3 alunos, as disciplinas do seu semestre, suas notas

Criar uma função para calcular a média de cada disciplina e mostrar em tela
Obs: seguir as regras da fiap para este cálculo