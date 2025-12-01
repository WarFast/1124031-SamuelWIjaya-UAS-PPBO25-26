package Model;

public class fedora extends operatingsystem implements linux{

    public fedora(String name, Double version) {
        super(name, version);
    }
    @Override
    public String getBootInfo() {
        return "Booting";
    }
    @Override
    public String desktopEnvironmentName(){
        return "KDE Plasma";
    }
}
