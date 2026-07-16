package practical06;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import java.util.*;

public class CloudSimExample {


public static void main(String[] args) {


try{


int num_user = 2;

Calendar calendar = Calendar.getInstance();

boolean trace_flag = false;


// Initialize CloudSim

CloudSim.init(
num_user,
calendar,
trace_flag
);


// Create two datacenters

DatacenterCreator.createDatacenter("Datacenter_1");

DatacenterCreator.createDatacenter("Datacenter_2");



// Create two users

DatacenterBroker broker1 =
BrokerCreator.createBroker("User_1");


DatacenterBroker broker2 =
BrokerCreator.createBroker("User_2");



// Create VMs

List<Vm> vmList1 =
VMCreator.createVMs(
broker1.getId(),
0
);


List<Vm> vmList2 =
VMCreator.createVMs(
broker2.getId(),
1
);



// Create cloudlets

List<Cloudlet> cloudlet1 =
CloudletCreator.createCloudlets(
broker1.getId(),
0
);


List<Cloudlet> cloudlet2 =
CloudletCreator.createCloudlets(
broker2.getId(),
1
);



// Submit

broker1.submitVmList(vmList1);

broker1.submitCloudletList(cloudlet1);



broker2.submitVmList(vmList2);

broker2.submitCloudletList(cloudlet2);



// Start simulation

CloudSim.startSimulation();



CloudSim.stopSimulation();



printResult(
broker1.getCloudletReceivedList()
);


printResult(
broker2.getCloudletReceivedList()
);


}


catch(Exception e)
{
e.printStackTrace();
}


}



public static void printResult(
List<Cloudlet> list)
{


for(Cloudlet c:list)
{


System.out.println(
"Cloudlet ID: "
+c.getCloudletId()
+"  User: "
+c.getUserId()
+"  VM: "
+c.getVmId()
+"  Time: "
+c.getActualCPUTime()
);


}


}


}