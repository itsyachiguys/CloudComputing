package practical07;


import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;

import java.util.*;



public class CloudSimExample {



public static void main(String[] args) {


try{


int num_user = 1;


Calendar calendar =
Calendar.getInstance();


boolean trace_flag=false;



CloudSim.init(
num_user,
calendar,
trace_flag
);



// Create datacenter

DatacenterCreator.createDatacenter(
"Datacenter_1"
);



// Start simulation

System.out.println(
"Starting Simulation"
);



CloudSim.startSimulation();



double pauseTime = 20.0;



if(!CloudSim.pauseSimulation((long) pauseTime)) {
}   else {
    System.out.println(
            "Simulation Paused at: "
                    +pauseTime
    );  }


// Dynamic entity creation

System.out.println(
"Creating Broker Dynamically..."
);



DatacenterBroker broker =
DynamicBroker.createBroker();



int brokerId =
broker.getId();



List<Vm> vmList =
new ArrayList<>();



Vm vm =
new Vm(
0,
brokerId,
1000,
1,
512,
1000,
10000,
"Xen",
new CloudletSchedulerTimeShared()
);



vmList.add(vm);



broker.submitVmList(vmList);




Cloudlet cloudlet =
new Cloudlet(
0,
40000,
1,
300,
300,
new UtilizationModelFull(),
new UtilizationModelFull(),
new UtilizationModelFull()
);



cloudlet.setUserId(
brokerId
);



cloudlet.setVmId(0);



List<Cloudlet> cloudlets =
new ArrayList<>();

cloudlets.add(cloudlet);



broker.submitCloudletList(
cloudlets
);



// Resume simulation


CloudSim.resumeSimulation();



System.out.println(
"Simulation Resumed"
);



CloudSim.stopSimulation();



System.out.println(
"Simulation Finished"
);



}



catch(NullPointerException e)
{
}



}

}