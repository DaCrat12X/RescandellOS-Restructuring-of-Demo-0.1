import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Agent128 {
   int sizeOver = 1080;
    int lengthOld = 0;

   public int SIZE(){
       return sizeOver;
   }

   public int BUFFER_(int sizeNew){
       sizeOver = sizeNew;
       return sizeOver;
   }

   public boolean IfSizeOver(){
       for (Map.Entry<Types,ConcurrentHashMap<String,Object>> allMemories : MEM128.sector.entrySet()) {
           lengthOld += allMemories.getValue().size();
          // System.out.println("Initialize:"+allMemories.getKey()+":"+lengthOld);
       }
       System.out.println("The initialize is finish!");
       lengthOld = 0;

       return lengthOld == sizeOver;
   }
}