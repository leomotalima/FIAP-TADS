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



