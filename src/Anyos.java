import java.util.Scanner;

public class Anyos {
    public static void main(String[] args) throws Exception {
        final String MSG_BISIESTO = "Bisiesto";
        final String MSG_NO_BISIESTO = "No bisiesto";
        final String PETICION_ANYO = "Introduzca un anyo: ";
        boolean bisiesto = false;
        int anyo; 

        Scanner sc = new Scanner(System.in);
        System.out.print(PETICION_ANYO);
        anyo = Integer.valueOf(sc.nextLine());

        if(anyo % 4 == 0){
            if(anyo % 100 == 0){

                if (anyo % 400 == 0){
                    bisiesto = true;
                }
            }
            else{
                bisiesto = true;
            }
        }


        System.out.println(bisiesto ? MSG_BISIESTO : MSG_NO_BISIESTO);

    }
}
