import java.util.Scanner;

public class CalculadoraDePares {
    
    
    public int somar(int x, int y) throws NaoParException{
        
        if(x % 2 != 0) { throw new NaoParException(x);}
        if(y % 2 != 0) { throw new NaoParException(y);}
        
        return x+y;     
    }



    public int substrair(int x, int y) {
        Scanner scanner = new Scanner(System.in);
        int result = 0;

        try {
            System.out.println("Insira um número par: ");
            x = scanner.nextInt();

            System.out.println("Insira um número par: ");
            y = scanner.nextInt();

            result = x - y;
        }
        catch (Exception e) {
            System.out.println("Insira apenas números pares" + e.getMessage());
        }
        return result;
    }
    public int multiplicar(int x, int y) {
        Scanner scanner = new Scanner(System.in);
        int result = 0;

        try {
            System.out.println("Insira um número par: ");
            x = scanner.nextInt();

            System.out.println("Insira um número par: ");
            y = scanner.nextInt();

            result = x * y;
        }
        catch (Exception e) {
            System.out.println("Insira apenas números pares.");
        }
        return result;
    }
    public int dividir(int x, int y)  throws NaoParException{
          
        if(x % 2 != 0) { throw new NaoParException(x);}
        if(y % 2 != 0) { throw new NaoParException(y);}
        
        return x/y; 
    }

    public static void main(String[] args) {
        CalculadoraDePares calculadora = new CalculadoraDePares();

        
        Scanner scanner = new Scanner(System.in);
        int result=0,x=0,y = 0;
        
        
        try {            
        System.out.println("Insira um número par: ");
        x = scanner.nextInt();

        System.out.println("Insira um número par: ");
        y = scanner.nextInt();

        
            calculadora.dividir(x, y);            
        }
        catch (NaoParException e) {
            System.out.println("Insira apenas números pares.");
        }


        try {            
            calculadora.somar(x, y);            
        }
        catch (NaoParException e) {
            System.out.println("Insira apenas números pares.");
        }

        try {            
            calculadora.somar(x, y);            
        }
        catch (NaoParException e) {
            System.out.println("Insira apenas números pares.");
        }




       // calculadora.somar(5, 8);

    }
}