public class Alarm {
    String alarmId;

    Alarm(String alarmId) {
        this.alarmId = alarmId;
    }
    public void triggerAlarm(int waterLevel) {
        System.out.println("Alarm " + alarmId + " : "+(waterLevel >=50 ? "On" : "Off"));
    }
}

class Display{
    public void showWaterLevel(int waterLevel) {
        System.out.println("Current Water Level: " + waterLevel + "%");
    }
}

class SMSManager{
    public void sendSMS(int waterLevel) {
        System.out.println("SMS Alert: Water level is at " + waterLevel + "%");
    }
}


class ControlPanel{
    private Alarm alarm;
    private Display display;
    private SMSManager smsManager;
    private int waterLevel;
    public void putAlarm(Alarm alarm) {
        this.alarm = alarm;
    }
}
