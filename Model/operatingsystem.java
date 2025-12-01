package Model;

public abstract class operatingsystem {
    private String name;
    private double version;
    public operatingsystem (String name, Double version){
        this.name = name;
        this.version = version;
    }
    public String getName(){
        return name;
    }
    public double getVersion (){
        return version;
    }
    public abstract String getBootInfo();
}
