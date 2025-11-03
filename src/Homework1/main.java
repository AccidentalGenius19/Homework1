package Homework1;

public class main {
    public static void main(String[] args) {

        Masina skoda = new Masina();
        skoda.setColour("Alba");
        skoda.setModel("Skoda");
        skoda.setEngineCapacity(1600);

        Masina bmw = new Masina("BMW X5","neagra",2500);


        skoda.start();
        bmw.start();
        bmw.stop();
    }



}