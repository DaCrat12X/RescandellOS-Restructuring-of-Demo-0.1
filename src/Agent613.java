import java.io.*;

public class Agent613 {
        public String create(String text,Types types) {
            try {
                String address = OSMain.kernelOS.mem.LOAD_(types, "Agent613/" + text);

                File createFile = new File(Kernel.system.getPath("src", "Agent613", address + ".lnp").toString()).getAbsoluteFile();
                BufferedWriter writer = new BufferedWriter(new FileWriter(createFile));
                writer.write(text);
                writer.close();

                return "Save in:"+address;
            } catch (Exception err) {
                return err.getMessage();
            }
        }

    public boolean del(String text,Types types){
        try {
           Object get = OSMain.kernelOS.mem.GET_(text,types);

            File createFile = new File(Kernel.system.getPath("src", "Agent613", text + "." + types.name().indexOf(0)).toString()).getAbsoluteFile();
            OSMain.kernelOS.mem.deleteData(text,get, types);

            return createFile.delete();
        } catch (Exception err) {
            return false;
        }
    }

    public String read(String nameFile) {
        try {
            String text;

            File createFile = new File(Kernel.system.getPath("src", "Agent613", nameFile).toString()).getAbsoluteFile();
            BufferedReader reader = new BufferedReader(new FileReader(createFile));
            text = reader.readLine();
            reader.close();

            return text;
        } catch (Exception err) {
            return err.getMessage();
        }
    }
}
