import java.util.Scanner;

public class Anyos {
    public static void main(String[] args) throws Exception {
        final String MSG_BISIESTO = "Bisiesto";
        final String MSG_NO_BISIESTO = "No bisiesto";
        final String PETICION_ANYO = "Introduzca un anyo: ";

        final int DIVISOR_4 = 4;
        final int DIVISOR_100 = 100;
        final int DIVISOR_400 = 400;

        boolean bisiesto = false;
        int anyo; 

        Scanner sc = new Scanner(System.in);
        System.out.print(PETICION_ANYO);
        anyo = Integer.valueOf(sc.nextLine());

        /*if(anyo % DIVISOR_4 == 0){
            if(anyo % DIVISOR_100 != 0){

                if (anyo % DIVISOR_400 == 0){
                    bisiesto = true;
                }
            }
            else{
                bisiesto = true;
            }
        }*/
        if((anyo % 4 == 0 && anyo % 100 != 0) || (anyo % 400 == 0)){
            bisiesto = true;
        }

        System.out.println(bisiesto? MSG_BISIESTO:MSG_NO_BISIESTO);

    }
}
