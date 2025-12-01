package Model;

public class ubuntu extends operatingsystem implements linux{

    public ubuntu(String name, Double version) {
        super(name, version);
    }
    @Override
    public String getBootInfo() {
        return "Booting";
    }
    @Override
    public String desktopEnvironmentName(){
        return "Gnome";
    }
}
