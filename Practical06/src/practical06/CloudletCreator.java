package practical06;


import org.cloudbus.cloudsim.*;
import java.util.*;


public class CloudletCreator {



public static List<Cloudlet> createCloudlets(
int brokerId,
int id)
{


List<Cloudlet> list =
new ArrayList<>();


UtilizationModel utilization =
new UtilizationModelFull();



Cloudlet cloudlet =
new Cloudlet(
id,
40000,
1,
300,
300,
utilization,
utilization,
utilization
);



cloudlet.setUserId(brokerId);


cloudlet.setVmId(id);



list.add(cloudlet);



return list;


}


}