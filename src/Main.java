import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws SismoInvalidoException{
        ArrayList<Sismos> lista=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese los datos");
        for(int i=0;i<3;i++) {
            try {
                System.out.println("Región:");
                String region = sc.next();
                System.out.println("Epicentro:");
                String epicentro = sc.next();
                if(region == null || epicentro == null) {
                    throw new SismoInvalidoException("Región o Epicentro mal ingresado");
                }
                System.out.println("Magnitud:");
                float magnitud;
                if (sc.hasNextFloat()) {
                    magnitud = sc.nextFloat();
                } else {
                    throw new SismoInvalidoException("Magnitud ingresada debe ser decimal");
                }
                Sismos sismo = new Sismos(region, epicentro, magnitud);
                lista.add(sismo);
                System.out.println("Sismo registrado");

            } catch (SismoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}