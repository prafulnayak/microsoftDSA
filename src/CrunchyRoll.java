import model.AccountLog;

import java.util.*;

public class CrunchyRoll {
    static Map<String, String> getUnique(List<StreamUser> userData) {
        HashMap<String, String> map = new HashMap<>();
        userData.forEach(user -> {
            if (!map.containsKey(user.userId)) {
                map.put(user.userId, user.userName);
            }
        });
        return map;
    }

    /*
    Question 2 (Core Task — Target: 15 mins)
Problem:
To prevent account sharing abuses, the team needs to flag users who start streams on more than M distinct devices within any K-second window.

Given logs formatted as [timestamp (Int), user_id (String), device_id (String)], return a list of user_ids that triggered this threshold condition at least once.

Constraints & Details:
M=2 (Flag if user accessed >2, i.e. 3 or more distinct devices in window K).
K=300 seconds (5 minutes).
Sample Input:
kotlin


val logs = listOf(
    Log(100, "user_1", "device_A"),
    Log(150, "user_1", "device_B"),
    Log(200, "user_2", "device_X"),
    Log(350, "user_1", "device_C"), // user_1 accessed device_A (100), device_B (150), device_C (350). Time diff 350-100 = 250s <= 300s. Count = 3 devices (> 2). FLAG!
    Log(500, "user_2", "device_Y")
)
Expected Output:
kotlin


listOf("user_1")
     */

    static List<String> flagAccountSharingUsers(List<AccountLog> logs, int maxAllowedDevices, int windowSeconds) {
        HashMap<String, List<AccountLog>> userLogs = new HashMap<>();
        List<String> flaggeduser = new ArrayList<>();
        for(AccountLog log: logs){
            userLogs.put(log.userId, logs);
        }

        for(Map.Entry<String, List<AccountLog>> userL: userLogs.entrySet()){

            String userId = userL.getKey();
            List<AccountLog> accountLogs = userL.getValue();
            accountLogs.sort(Comparator.comparing(a->a.timestamp));
            int left =0;
            boolean isFlagged = false;
            HashMap<String, Integer> deviceFreqMap = new HashMap<>();
            for(int right = 0; right<accountLogs.size(); right++){
                deviceFreqMap.put(accountLogs.get(right).deviceId, deviceFreqMap.getOrDefault(right, 0)+1);
                while(accountLogs.get(right).timestamp - accountLogs.get(left).timestamp > windowSeconds){

                    String leftDeviceId = accountLogs.get(left).deviceId;
                    Integer count = deviceFreqMap.get(leftDeviceId);
                    if(count ==1){
                        deviceFreqMap.remove(leftDeviceId);
                    } else {
                        deviceFreqMap.put(leftDeviceId, count -1);
                    }
                    left++;
                }

                if(deviceFreqMap.size() > maxAllowedDevices){
                    isFlagged = true;
                    break;
                }

            }
            if(isFlagged){
                flaggeduser.add(userId);
            }
        }
        return flaggeduser;
    }
}


