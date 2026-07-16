package practical05;


import org.cloudbus.cloudsim.*;
import java.util.*;
import org.cloudbus.cloudsim.provisioners.BwProvisionerSimple;
import org.cloudbus.cloudsim.provisioners.PeProvisionerSimple;
import org.cloudbus.cloudsim.provisioners.RamProvisionerSimple;


public class DatacenterCreator {


public static Datacenter createDatacenter(String name)
{


List<Host> hostList =
new ArrayList<>();



// One host only

List<Pe> peList =
new ArrayList<>();


peList.add(
new Pe(
0,
new PeProvisionerSimple(1000)
)
);



Host host =
new Host(
0,
new RamProvisionerSimple(4096),
new BwProvisionerSimple(10000),
1000000,
peList,
new VmSchedulerTimeShared(peList)
);



hostList.add(host);



DatacenterCharacteristics characteristics =
new DatacenterCharacteristics(

"x86",
"Linux",
"Xen",
hostList,
10.0,
3.0,
0.05,
0.001,
0.0

);



Datacenter datacenter=null;


try
{

datacenter =
new Datacenter(
name,
characteristics,
new VmAllocationPolicySimple(hostList),
new LinkedList<>(),
0
);


}

catch(Exception e)
{
}



return datacenter;


}

}