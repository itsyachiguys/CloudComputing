package org.cloudbus.cloudsim.examples;

import java.text.DecimalFormat;
import java.util.*;

import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.provisioners.*;

public class CloudSimExample2 {

    private static List<Cloudlet> cloudletList;
    private static List<Vm> vmlist;

    public static void main(String[] args) {

        Log.printLine("Starting CloudSimExample2...");

        try {

            int num_user = 1;
            Calendar calendar = Calendar.getInstance();
            boolean trace_flag = false;

            CloudSim.init(num_user, calendar, trace_flag);

            Datacenter datacenter0 = createDatacenter("Datacenter_0");

            DatacenterBroker broker = createBroker();
            int brokerId = broker.getId();

            // Create 2 VMs
            vmlist = new ArrayList<Vm>();

            Vm vm1 = new Vm(
                    0,
                    brokerId,
                    250,
                    1,
                    512,
                    1000,
                    10000,
                    "Xen",
                    new CloudletSchedulerTimeShared());

            Vm vm2 = new Vm(
                    1,
                    brokerId,
                    250,
                    1,
                    512,
                    1000,
                    10000,
                    "Xen",
                    new CloudletSchedulerTimeShared());

            vmlist.add(vm1);
            vmlist.add(vm2);

            broker.submitVmList(vmlist);

            // Create 2 Cloudlets
            cloudletList = new ArrayList<Cloudlet>();

            UtilizationModel utilizationModel =
                    new UtilizationModelFull();

            Cloudlet cloudlet1 = new Cloudlet(
                    0,
                    250000,
                    1,
                    300,
                    300,
                    utilizationModel,
                    utilizationModel,
                    utilizationModel);

            Cloudlet cloudlet2 = new Cloudlet(
                    1,
                    250000,
                    1,
                    300,
                    300,
                    utilizationModel,
                    utilizationModel,
                    utilizationModel);

            cloudlet1.setUserId(brokerId);
            cloudlet2.setUserId(brokerId);

            cloudletList.add(cloudlet1);
            cloudletList.add(cloudlet2);

            broker.submitCloudletList(cloudletList);

            // Bind Cloudlets to VMs
            broker.bindCloudletToVm(
                    cloudlet1.getCloudletId(),
                    vm1.getId());

            broker.bindCloudletToVm(
                    cloudlet2.getCloudletId(),
                    vm2.getId());

            CloudSim.startSimulation();

            List<Cloudlet> newList =
                    broker.getCloudletReceivedList();

            CloudSim.stopSimulation();

            printCloudletList(newList);

            Log.printLine("CloudSimExample2 finished!");

        } catch (Exception e) {
            e.printStackTrace();
            Log.printLine("An error has occurred");
        }
    }

    private static Datacenter createDatacenter(String name) {

        List<Host> hostList = new ArrayList<Host>();

        List<Pe> peList = new ArrayList<Pe>();

        int mips = 1000;

        peList.add(
                new Pe(
                        0,
                        new PeProvisionerSimple(mips)));

        int hostId = 0;
        int ram = 2048;
        long storage = 1000000;
        int bw = 10000;

        hostList.add(
                new Host(
                        hostId,
                        new RamProvisionerSimple(ram),
                        new BwProvisionerSimple(bw),
                        storage,
                        peList,
                        new VmSchedulerTimeShared(peList)));

        String arch = "x86";
        String os = "Linux";
        String vmm = "Xen";

        double time_zone = 10.0;
        double cost = 3.0;
        double costPerMem = 0.05;
        double costPerStorage = 0.001;
        double costPerBw = 0.0;

        LinkedList<Storage> storageList =
                new LinkedList<Storage>();

        DatacenterCharacteristics characteristics =
                new DatacenterCharacteristics(
                        arch,
                        os,
                        vmm,
                        hostList,
                        time_zone,
                        cost,
                        costPerMem,
                        costPerStorage,
                        costPerBw);

        Datacenter datacenter = null;

        try {
            datacenter = new Datacenter(
                    name,
                    characteristics,
                    new VmAllocationPolicySimple(hostList),
                    storageList,
                    0);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return datacenter;
    }

    private static DatacenterBroker createBroker() {

        DatacenterBroker broker = null;

        try {
            broker = new DatacenterBroker("Broker");
        } catch (Exception e) {
            e.printStackTrace();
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

            Log.print(indent + cloudlet.getCloudletId()
                    + indent + indent);

            if (cloudlet.getCloudletStatus()
                    == Cloudlet.SUCCESS) {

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
                                + dft.format(
                                        cloudlet.getActualCPUTime())
                                + indent
                                + indent
                                + dft.format(
                                        cloudlet.getExecStartTime())
                                + indent
                                + indent
                                + dft.format(
                                        cloudlet.getFinishTime()));
            }
        }
    }
}