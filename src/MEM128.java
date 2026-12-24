import java.util.concurrent.ConcurrentHashMap;

public class MEM128 {
    //AES
  static AES aes = new AES();

   //Agent128 [Over memory size]
    Agent128 agent128 = bootTrap.agent128();

    //SECTOR
    public static ConcurrentHashMap<Types, ConcurrentHashMap<String,Object>> sector = new ConcurrentHashMap<>();

    //Memory of OS (Wave)
  private static ConcurrentHashMap<String,Object> waveMEM = new ConcurrentHashMap<>(); //[length]ff[aesData] = Hello!

    //Memory of program and user (Field)
    private static ConcurrentHashMap<String,Object> FieldMEM = new ConcurrentHashMap<>(); //[length]ff[hashCode] = Hello!

    //Memory of proggrams
    public static ConcurrentHashMap<String,Thread> SettingsMEM = new ConcurrentHashMap<>(); //[length]ffT

    public Object GET_(String keyCode, Types memFound){
        return sector.get(memFound).get(keyCode);
    }

    //deleteTask
    public boolean deleteData(String address, Object dataSave,Types memType){
        return sector.get(memType).remove(address,dataSave);
    }

    static {
        try {
            initSector();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void initSector() throws Exception{
        sector.put(Types.Wave,waveMEM);
        sector.put(Types.Field,FieldMEM);
    }

    public String LOAD_(Types sectorOfMem, Object data){ //'_' означает то что метод может принимать переход между секторами памяти
        try {
            String finishKey = "REG DON'T IS TRUE";
            int CurrentLength;
            boolean isNull;

            //wave of aes
            String aesDataDecrypt = aes.encrypt((String) data);

            if (data != null) {
                if (sectorOfMem.equals(Types.Wave)) {
                     CurrentLength = waveMEM.size() + 1;

                    finishKey = CurrentLength + "FF" + aesDataDecrypt;
                } else if (sectorOfMem.equals(Types.Field)) {
                     CurrentLength = FieldMEM.size() + 1;
                    System.out.println(CurrentLength);

                    finishKey = CurrentLength + "FF" + data.hashCode();
                }

                isNull = sector.get(sectorOfMem).putIfAbsent(finishKey,data) != null;
                if (isNull) {
                    return "Unable to load into memory:Such data already exists";
                }

                boolean isSizeMEMOver = agent128.IfSizeOver();

                if (!isSizeMEMOver) {
                    return finishKey;
                } else {
                    return "BUFFER SIZE OVER.";
                }
            }
        } catch (Exception err) {
           throw new RuntimeException(err);
        }

        return null;
        }
}
