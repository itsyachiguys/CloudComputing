package org.cloudbus.cloudsim.examples;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import java.util.*;
//CloudSim.init(...);



public class CloudSimExample {

    public static void main(String[] args) {

        try {

            // Initialize CloudSim
            int num_user = 1;
            Calendar calendar = Calendar.getInstance();
            boolean trace_flag = false;

            CloudSim.init(num_user, calendar, trace_flag);
            // Create Datacenter
            DatacenterCreator.createDatacenter("Datacenter_1");



            // Create Broker
            DatacenterBroker broker =
                    BrokerCreator.createBroker();

            int brokerId = broker.getId();


            // Create VMs with different MIPS
            List<Vm> vmList =
                    VMCreator.createVMs(brokerId);


            // Create Cloudlets
            List<Cloudlet> cloudletList =
                    CloudletCreator.createCloudlets(brokerId);


            broker.submitVmList(vmList);
            broker.submitCloudletList(cloudletList);


            // Start Simulation
            CloudSim.startSimulation();


            List<Cloudlet> result =
                    broker.getCloudletReceivedList();


            CloudSim.stopSimulation();


            printResult(result);


        } catch(NullPointerException e) {
        }

    }


    public static void printResult(List<Cloudlet> list){

        System.out.println("\nCloudlet Execution Result");

        System.out.println(
        "ID\tSTATUS\tVM ID\tTime");


        for(Cloudlet cloudlet : list){

            System.out.println(
            cloudlet.getCloudletId()
            + "\tSUCCESS"
            + "\t"
            + cloudlet.getVmId()
            + "\t"
            + cloudlet.getActualCPUTime());

        }
    }
}