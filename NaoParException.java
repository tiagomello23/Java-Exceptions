public class NaoParException extends Exception{
    int number;

    NaoParException(int number) {
        this.number = number;
    }
    @Override
    public String toString() {
        return "Não foi inserido um número par. >:C";
    }
}