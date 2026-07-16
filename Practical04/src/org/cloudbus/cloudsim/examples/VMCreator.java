package org.cloudbus.cloudsim.examples;


import org.cloudbus.cloudsim.*;
import java.util.*;


public class VMCreator {


public static List<Vm> createVMs(int brokerId)
{


List<Vm> vmList =
new ArrayList<>();


// VM 1 - Higher MIPS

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


// VM 2 - Lower MIPS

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



vmList.add(vm1);
vmList.add(vm2);


return vmList;

}

}