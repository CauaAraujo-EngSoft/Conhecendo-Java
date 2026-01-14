package java_curso;

// public -> acessivel para todo lugar
// default -> quando eu não defino, ele segue esse daqui
// private -> acessivel apenas dentro da propria classe
// protected -> acessivel dentro do mesmo pacote 

public class Main2 {
    
    public static void test() {
        System.out.println("Teste");
    }
    public static void main(String[] args) {
        Carro meuCarro = new Sandero();
        Carro meuCarro2 = new Mobi();

        SerVivo meuSer = new Humano();
        meuSer.respirar();

        Carro meuErroFurado = null;


        try {
            meuErroFurado.acelerar();
        } catch (NullPointerException exception) {
            System.out.println("vende carro furado");
        }

        meuErroFurado.acelerar();
    }
}

