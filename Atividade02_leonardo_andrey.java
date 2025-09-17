/*;
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade02_leonardo_andrey;

import java.util.Scanner;
import java.lang.Math;

/**
 *
 * @author Aluno
 */
public class Atividade02_leonardo_andrey {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        double raio , area, circunf;;
        System.out.print("Digite o valor do raio do circulo:");
        raio = entrada.nextDouble();
        
        area = Math.PI*(Math.pow(raio,2));
        circunf = 2*Math.PI*raio;
        
        System.out.println("Resultado da area:"+area);
        
        System.out.println("Resultado da circunferencia"+circunf);
        
     
        //questao 2
        double imc, peso, altura;
         System.out.print("Digite seu peso atual:");
        peso = entrada.nextDouble();
        
         System.out.print("Digite sua altura:");
        altura = entrada.nextDouble();
        
        imc = peso/(altura*altura);
        System.out.print(imc);
        
        //questao 3
        
        double hipotenusa, cateto1, cateto2;
        System.out.print("Digite o valor do cateto 1:");
        cateto1 = entrada.nextDouble();
           System.out.print("Digite o valor do cateto 2:");
        cateto2 = entrada.nextDouble();
        hipotenusa = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
        System.out.println("A hipotenusa é: " + hipotenusa);
       
        entrada.close();
       
       
//        double vreal,vdolar,calc,inteiros,trocos;
//        vreal = entrada.nextDouble();
//        vdolar = entrada.nextDouble();
//        calc = vreal/vdolar;
//        inteiros = Math.floor(calc);
//        trocos = (calc - inteiros) * vdolar;
//       
      
      
        
        //questao 5
        
//        int n,j1,j2,s;
//        n = entrada.nextInt();
//        j1 = entrada.nextInt();
//        j2 = entrada.nextInt();
//        s = (j1+j2)/n;
//        System.out.println("A média é:" + s);
//        System.out.println(Math.max(j1,j2));
//        System.out.println(Math.min(j1,j2));
        
//       
//          double graus, sen, cos, tan, rad;
//          graus = entrada.nextDouble();
//          rad = Math.toRadians(graus);
//          sen = Math.sin(rad);
//          cos = Math.cos(rad);
//          tan = Math.tan(rad);
//  
//          
//          
  
    }
}

