package Model;

public abstract class idevicecontroller {
    private String name;
    private double version;
    public idevicecontroller (String name, Double version){
        this.name = name;
        this.version = version;
    }
    public double getVersion (){
        return version;
    }
    public abstract String print();
}
