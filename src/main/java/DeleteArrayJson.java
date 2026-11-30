public class DeleteArrayJson {
    public static void main(String[] args){
    String arrayJson =
        "[{\"status\":\"success\",\"actualTimestamp\":1719329207.847539931,\"data\":{\"id\":\"ec96dcb0-c893-4600-9c20-923f3f9fbb4c\",\"file\":\"OpenFileRegistryError1419.xls\",\"status\":\"HAS_ERROR\",\"message\":\"Successful processing file: OpenFileRegistryError1419.xls\"}}]";
    arrayJson = arrayJson.substring(1,arrayJson.length()-1);
    System.out.println(arrayJson);
    }
}
