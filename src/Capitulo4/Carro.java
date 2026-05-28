package Capitulo4;

public class Carro extends  Motor {

    private Motor motor;


    public Carro(int potencia) {
        super(potencia);
        this.motor = motor;
    }

    public void funcionar() {

        if (motor != null) {
            motor.ligar();
            System.out.println("O carro está funcionando.");
        } else {
            System.out.println("O carro não funciona sem motor.");
        }
    }
}

