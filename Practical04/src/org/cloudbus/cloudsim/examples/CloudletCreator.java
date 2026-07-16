package org.cloudbus.cloudsim.examples;

import org.cloudbus.cloudsim.*;
import java.util.*;

public class CloudletCreator {


public static List<Cloudlet> createCloudlets(int brokerId)
{

List<Cloudlet> list = new ArrayList<>();


long length = 40000;
long fileSize = 300;
long outputSize = 300;


UtilizationModel utilization =
new UtilizationModelFull();


// Cloudlet 0

Cloudlet c1 =
new Cloudlet(
0,
length,
1,
fileSize,
outputSize,
utilization,
utilization,
utilization
);

c1.setUserId(brokerId);


// Assign Cloudlet 0 to VM 0
c1.setVmId(0);




// Cloudlet 1

Cloudlet c2 =
new Cloudlet(
1,
length,
1,
fileSize,
outputSize,
utilization,
utilization,
utilization
);


c2.setUserId(brokerId);


// Assign Cloudlet 1 to VM 1
c2.setVmId(1);



list.add(c1);
list.add(c2);


return list;


}

}