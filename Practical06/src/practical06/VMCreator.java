package practical06;


import org.cloudbus.cloudsim.*;
import java.util.*;


public class VMCreator {


public static List<Vm> createVMs(
int brokerId,
int id)
{


List<Vm> list =
new ArrayList<>();


Vm vm =
new Vm(
id,
brokerId,
1000,
1,
2048,
1000,
10000,
"Xen",
new CloudletSchedulerTimeShared()
);



list.add(vm);



return list;


}

}