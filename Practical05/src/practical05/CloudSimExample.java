package practical05;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import java.util.*;

public class CloudSimExample {

public static void main(String[] args) {

try {

int num_user = 1;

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



// Create broker

DatacenterBroker broker =
BrokerCreator.createBroker();


int brokerId = broker.getId();



// Create VMs

List<Vm> vmList =
VMCreator.createVMs(brokerId);


// Create cloudlets

List<Cloudlet> cloudletList =
CloudletCreator.createCloudlets(brokerId);



broker.submitVmList(vmList);

broker.submitCloudletList(cloudletList);



// Start simulation

CloudSim.startSimulation();



List<Cloudlet> result =
broker.getCloudletReceivedList();


CloudSim.stopSimulation();



System.out.println(
"\nCloudlet Execution Result"
);


System.out.println(
"ID\tSTATUS\tVM ID\tTime"
);



for(Cloudlet c : result)
{

System.out.println(
c.getCloudletId()
+"\tSUCCESS\t"
+c.getVmId()
+"\t"
+c.getActualCPUTime()
);

}


}

catch(Exception e)
{
e.printStackTrace();
}


}

}