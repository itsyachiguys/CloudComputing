package practical08;


import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.*;



public class GlobalBroker extends SimEntity {



public GlobalBroker(String name)
{
super(name);
}



@Override
public void startEntity()
{


System.out.println(
getName()+" Started"
);


// send event to itself

send(
getId(),
1.0,
100
);


}



@Override
public void processEvent(SimEvent ev)
{


System.out.println(
"Global Broker creating Datacenter Broker..."
);



try{


DatacenterBroker broker =
DynamicBroker.createBroker();



System.out.println(
"New Broker Created : "
+broker.getName()
);



}

catch(Exception e)
{

e.printStackTrace();

}



}



@Override
public void shutdownEntity()
{


System.out.println(
getName()+" Shutdown"
);


}


}