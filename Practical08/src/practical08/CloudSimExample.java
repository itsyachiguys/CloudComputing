package practical08;

import org.cloudbus.cloudsim.core.CloudSim;

import java.util.Calendar;


public class CloudSimExample {

public static void main(String[] args) {


System.out.println("MAIN STARTED");


try {


int num_user = 2;

Calendar calendar =
Calendar.getInstance();


boolean trace_flag = false;



CloudSim.init(
num_user,
calendar,
trace_flag
);



System.out.println("CloudSim Initialized");



// Create Datacenter

DatacenterCreator.createDatacenter(
"Datacenter_1"
);
// Create Global Broker


// Start simulation

System.out.println(
"Starting Simulation"
);


CloudSim.startSimulation();



CloudSim.stopSimulation();



System.out.println(
"Simulation Finished"
);


}

catch(Exception e){

e.printStackTrace();

}


}

}