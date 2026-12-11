package model;

public class AccountLog
{
    public int timestamp;
    public String userId;
    public String deviceId;
    public AccountLog(int timestamp, String userId, String deviceId) {
        this.timestamp = timestamp;
        this.userId = userId;
        this.deviceId = deviceId;
    }
}

