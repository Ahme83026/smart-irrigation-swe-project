import controller.RegisterCropHandler;

public class Main {
    public static void main(String[] args) {
        RegisterCropHandler handler = new RegisterCropHandler();
        System.out.println("Skeleton runs: " + handler.registerCrop("cotton", "summer"));
    }
}