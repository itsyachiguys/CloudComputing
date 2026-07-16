package practical05;


import org.cloudbus.cloudsim.*;
import java.util.*;


public class VMCreator {


public static List<Vm> createVMs(int brokerId)
{


List<Vm> list =
new ArrayList<>();



Vm vm1 =
new Vm(
0,
brokerId,
1000,
1,
2048,
1000,
10000,
"Xen",
new CloudletSchedulerTimeShared()
);



Vm vm2 =
new Vm(
1,
brokerId,
500,
1,
2048,
1000,
10000,
"Xen",
new CloudletSchedulerTimeShared()
);



list.add(vm1);
list.add(vm2);



return list;


}

}