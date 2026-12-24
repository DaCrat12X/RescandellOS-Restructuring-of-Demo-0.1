public class Agent258 {
    //Tasker manager

    //Load
    public String loadTask(Thread thLoad){
        int sizeWithTask = MEM128.SettingsMEM.size() + 1;
        String st = sizeWithTask + "ffT";

        MEM128.SettingsMEM.putIfAbsent(sizeWithTask + "ffT",thLoad);
        return st;
    }

    //Read
    public Thread readTask(String address){
        return MEM128.SettingsMEM.get(address);
    }

    //deleteTask
    public boolean deleteTask(String address, Thread task){
        return MEM128.SettingsMEM.remove(address,task);
    }
}
