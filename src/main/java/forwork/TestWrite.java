package forwork;

import java.io.File;

public class TestWrite {
    public static void main(String[] args){
      // StaxWriter configFile = new StaxWriter();
        RegistryXMLWriter writer = new RegistryXMLWriter();
     writer.setFile("src/main/java/forwork/files/registry.xml");
      //  configFile.setFile("src/main/java/forwork/files/config2.xml");
        try {
        writer.saveConfig();
        //    configFile.saveConfig();
        } catch (Exception e) {
            e.printStackTrace();
        }
        writer = null;
        System.gc();
      File file= new File("src/main/java/forwork/files/registry.xml");
        //  file.delete();
    }
}

