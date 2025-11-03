package Homework1;

public class Masina {
    String model;
    String colour;
    int engineCapacity;


    public Masina(){
        this.model = " ";
        this.colour = " ";
        this.engineCapacity = 0;
    }
    public Masina(String model, String colour, int engineCapacity) {
        this.model=model;
        this.colour=colour;
        this.engineCapacity=engineCapacity;

    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    void start(){
        System.out.println("Masina "+model+ " de culoare " +colour+" cu capacitatea motorului "+engineCapacity+" s-a pornit" );
    }

    void stop(){
        System.out.println("Masina "+model+ " s-a oprit");
    }
}
