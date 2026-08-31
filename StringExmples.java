public class StringExmples {
    public static void main(String[] args){
        String city="Mustang";
        switch(city){
            case "Kathmandu":
                System.out.println("Capital of Nepal");
                break;
            case "Pokhara":
                System.out.println("City of Lakes");
                break;
            case "Mustang":
                System.out.println("City of Offroading");
                break;
            default:
                System.out.println("Unknown City");
        }
        
    }
}