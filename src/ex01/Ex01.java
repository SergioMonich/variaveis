/*
AUTOR...: SERGIO MONICH
DATA....: 13/08/2025
OBJETIVO: Praticar a declaração e inicialização de variáveis de tipos primitivos:
Declare e inicialize variáveis para cada um dos seguintes tipos primitivos: byte,
short, int, long, float, double, char, e boolean. Em seguida, imprima os valores
dessas variáveis no console.
*/

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex01;

/**
 *
 * @author felip
 */
public class Ex01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        byte idade = 44; //numero inteiro pequeno, quando se quer economizar memória em listas grandes de números pequenos
        short alunos = 25600; //numero inteiro médio, quando precisa de números maiores que byte mas ainda quer economizar memória
        int salarioAnual = 85000; //numero inteiro padrão, qualquer contagem ou número inteiro no dia a dia
        long populacaoBrasil = 200000000L; //numero inteiro longo (usa L no final)
        float precoAtacado = 9.99F; //numero com ponto decimal (precisão simples)(usa F no final)
        double constantePi = 3.14159265359; //numero com ponto decimal (precisão dupla)(padrão para números reais)
        char sexo = 'M'; //armazena um único caractere Unicode
        boolean estudante = true; //representa verdadeiro ou falso, usado em controle lógico e condições
        
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Alunos: " + alunos);
        System.out.println("Salario Anual: R$" + salarioAnual);
        System.out.println("Populacao do Brasil: " + populacaoBrasil);
        System.out.println("Preco atacado: R$" + precoAtacado);
        System.out.println("Pi: " + constantePi);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estudante: " + estudante);        
    }   
}
