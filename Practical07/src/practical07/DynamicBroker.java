package practical07;


import org.cloudbus.cloudsim.*;



public class DynamicBroker {



public static DatacenterBroker createBroker()
{


DatacenterBroker broker=null;



try
{

broker =
new DatacenterBroker(
"Dynamic_Broker"
);


}

catch(Exception e)
{
}



return broker;



}



}