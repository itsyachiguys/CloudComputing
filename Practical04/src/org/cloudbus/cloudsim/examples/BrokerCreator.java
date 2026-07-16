package org.cloudbus.cloudsim.examples;


import org.cloudbus.cloudsim.*;


public class BrokerCreator {


public static DatacenterBroker createBroker()
{


DatacenterBroker broker=null;


try{

broker =
new DatacenterBroker("Broker");


}

catch(Exception e)
{
}


return broker;


}

}