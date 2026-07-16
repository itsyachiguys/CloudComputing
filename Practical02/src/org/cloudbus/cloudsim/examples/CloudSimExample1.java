package org.cloudbus.cloudsim.examples;

import java.text.DecimalFormat;
import java.util.*;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;

public class CloudSimExample1 {
    private static List<Cloudlet> cloudletList;
    private static List<Vm> vmlist;
    public static void main(String[] args) {
        Log.printLine("Starting CloudSimExample1...");
        try {
            int num_user = 1;
            Calendar calendar = Calendar.getInstance();
            boolean trace_flag = false;
            CloudSim.init(num_user, calendar, trace_flag);
            DatacenterBroker broker = createBroker();
            int brokerId = broker.getId();
            vmlist = new ArrayList<>();
            int vmid = 0;
            int mips = 1000;
            long size = 10000;
            int ram = 512;
            long bw = 1000;
            int pesNumber = 1;
            String vmm = "Xen";
            Vm vm = new Vm(
                    vmid,
                    brokerId,
                    mips,
                    pesNumber,
                    ram,
                    bw,
                    size,
                    vmm,
                    new CloudletSchedulerTimeShared());
            vmlist.add(vm);
            broker.submitVmList(vmlist);
            cloudletList = new ArrayList<>();
            int id = 0;
            long length = 400000;
            long fileSize = 300;
            long outputSize = 300;
            UtilizationModel utilizationModel = new UtilizationModelFull();
            Cloudlet cloudlet = new Cloudlet(
                    id,
                    length,
                    pesNumber,
                    fileSize,
                    outputSize,
                    utilizationModel,
                    utilizationModel,
                    utilizationModel);
            cloudlet.setUserId(brokerId);
            cloudlet.setVmId(vmid);
            cloudletList.add(cloudlet);
            broker.submitCloudletList(cloudletList);
            CloudSim.startSimulation();
            CloudSim.stopSimulation();
            List<Cloudlet> newList = broker.getCloudletReceivedList();
            printCloudletList(newList);
            Log.printLine("CloudSimExample1 finished!");
        } catch (NullPointerException e) {
            Log.printLine("Unwanted errors happen");
        }
    }
    
    
    private static DatacenterBroker createBroker() {
        DatacenterBroker broker = null;
        try {
            broker = new DatacenterBroker("Broker");
        } catch (Exception e) {
            return null;
        }
        return broker;
    }
    
    private static void printCloudletList(List<Cloudlet> list) {
        int size = list.size();
        Cloudlet cloudlet;
        String indent = "    ";
        Log.printLine();
        Log.printLine("========== OUTPUT ==========");
        Log.printLine(
                "Cloudlet ID"
                        + indent
                        + "STATUS"
                        + indent
                        + "Data center ID"
                        + indent
                        + "VM ID"
                        + indent
                        + "Time"
                        + indent
                        + "Start Time"
                        + indent
                        + "Finish Time");
        DecimalFormat dft = new DecimalFormat("###.##");
        for (int i = 0; i < size; i++) {
            cloudlet = list.get(i);
            Log.print(indent + cloudlet.getCloudletId() + indent + indent);
            if (cloudlet.getCloudletStatus() == Cloudlet.SUCCESS) {
                Log.print("SUCCESS");
                Log.printLine(
                        indent
                                + indent
                                + cloudlet.getResourceId()
                                + indent
                                + indent
                                + indent
                                + cloudlet.getVmId()
                                + indent
                                + indent
                                + dft.format(cloudlet.getActualCPUTime())
                                + indent
                                + indent
                                + dft.format(cloudlet.getExecStartTime())
                                + indent
                                + indent
                                + dft.format(cloudlet.getFinishTime()));
            }
        }
    }
}