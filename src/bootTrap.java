public class bootTrap {
    public static Agent128 agent128() {
        return agent128;
    }

    private static Agent128 agent128 = new Agent128();

    public static Agent613 getAgent613() {
        return agent613;
    }

    private static Agent613 agent613 = new Agent613();

    public static Agent258 getAgent258() {
        return agent258;
    }

    private static Agent258 agent258 = new Agent258();
    private static MEM128 memory = new MEM128();

    public static AES aes = new AES();

    public AES getAes() {
        return aes;
    }

    public static void keyGive(String key){
        aes.init(key);
    }

    public static void initMEM(MEM128 mem){
        memory = mem;
    }

    public static MEM128 getMemory() {
        return memory;
    }
}
