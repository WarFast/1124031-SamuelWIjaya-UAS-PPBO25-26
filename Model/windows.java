package Model;

public class windows extends operatingsystem{

    public windows(String name, Double version) {
        super(name, version);
    }
    @Override
    public String getBootInfo() {
        return "Booting" ;
    }
    
}
