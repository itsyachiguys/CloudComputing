package practical08;


import org.cloudbus.cloudsim.*;



public class DynamicBroker {



public static DatacenterBroker createBroker()
{


DatacenterBroker broker=null;


try{


broker =
new DatacenterBroker(
"Runtime_Broker"
);


}

catch(Exception e)
{

e.printStackTrace();

}



return broker;


}



}