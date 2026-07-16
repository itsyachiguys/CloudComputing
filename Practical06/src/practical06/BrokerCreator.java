package practical06;


import org.cloudbus.cloudsim.*;


public class BrokerCreator {



public static DatacenterBroker createBroker(String name)
{


DatacenterBroker broker=null;


try{


broker =
new DatacenterBroker(name);


}

catch(Exception e)
{
e.printStackTrace();
}



return broker;


}

}