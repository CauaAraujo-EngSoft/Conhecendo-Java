//import java.util.ArrayList;
//import java.security.cert.CertStore;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
 /* -------   TIPOS DE DADOS PRIMITIVOS  -------
     // numeros interos = 100, 234345, 25567, 8901234;
        byte => 8 bits => -128 a 127
        short => 16 bits => -32.768 a 32.767
        int => 32 bits => -2.147.483.648 a 2.147.483.647
        long => 64 bits => -9.223.372.036.854.775808 a 9.223.372.036.854.775.807
        // numeros decimais = 1.2, 3.4, 5.6, 7.8, 9.0
        // 5.50
        float => 32 bits => precisão simples
        double => 64 bits => precisão dupla

        String => representar palavras e frases
        char => representar caracteres individuais => a, b, c
        char meuChar = 'a'; Certo 
        meuChar = 'Cauã'; Errado

        boolean => true ou false
        

        byte b = 100;
        short s = 10000;
        int i = 100000;
        long l = 100000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        String str = "Cauã";
        boolean bool = true;

        String[] nomesArr = new String[10];

        nomesArr[0] = "Cauã";
        nomesArr[1] = "Isadora";
        nomesArr[2] = "Ana";
        nomesArr[8] = "João";

/* //   -------   CONDICIONAIS  -------
        if(str.isBlank()) {
            System.out.println("Verdadeiro");
        } else if (str == "Cauã"){
            System.out.println("Cauã");
        }
        else {
            System.out.println("Falso");
        }

        System.out.println(colecaoDeInteiros.length);

   // -------     VETORES     -------
        //                         0  1  2  3  4
        int[] colecaoDeInteiros = {1, 2, 3, 4, 5};
  
        nomesArr[0] = "Cauã";
        nomesArr[1] = "Isadora";
}

// -------  ArrayList (Adicionar e remover elementos)  -------
    
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Cauã");
        nomes.add("Isadora");
        nomes.add("Ana");
        nomes.add("João");

/*        System.out.println(nomes.get(0));

        nomes.remove(0);
        nomes.remove("Isadora");

        System.out.println(nomes.get(0));*/

//   ----   Loops (for, while)   -------

/*         for(int meuIterador = 0; meuIterador < nomesArr.length; meuIterador++) {
            System.out.println(nomesArr[meuIterador]);
        } 

        for (String nome : nomes) {
            System.out.println(nome);
        }

        int contador = 0;
        while(contador < 10) {
            System.out.println("Estou no while");
            contador++;
        } 

//  -------  Casting (Mudança de tipos)  -------
        double resultado = 0.0;
        int resultadoInt = (int) resultado;

        int meuInt = 10;
        double meuDouble = meuInt;

        String meuString = "10";
        int meuInt2 = Integer.parseInt(meuString);

        String minhaString = String.valueOf(meuInt2);*/
    }
}