package Controller;
import java.util.*;
import Model.*;
public class devicecontroller {
    ArrayList<operatingsystem> device = new ArrayList<operatingsystem>();
    public void tambahdevice(operatingsystem d){
        device.add(d);
    }
    public ArrayList<operatingsystem> getDaftarDevice(){
        return device;
    }
    public void tampilkanSemua(){
        if (device.size() == 0) {
            System.out.println("belum ada device");
            return;
        }
        for (int i = 0; i < device.size(); i++) {
            operatingsystem d = device.get(i);
            System.out.println("booting"+ d.getName() + "" + d.getVersion()); 
            if (d instanceof linux) {
                System.out.println(((linux)d).desktopEnvironmentName());
            }
        }
    }
    
}
