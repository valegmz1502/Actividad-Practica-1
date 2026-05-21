import java.util.Scanner;

public class Ejercicio {

    public static double promedio(double temp[]){
        double suma = 0;
        for(int i = 0; i < temp.length; i++){
            
            suma=suma + temp[i];
 
        }
        double promedio = suma / temp.length;  
        return promedio;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        double temp[] = new double[7];

        
        for (int i = 0; i < temp.length; i++) {

            System.out.println("Ingrese temperatura  " + (i + 1));
            temp[i] = sc.nextDouble();
        }

        
        System.out.println("Temperaturas:");

        for (int i = 0; i < temp.length; i++) {
            System.out.println(temp[i]);
        }

        //promeido
        double promedio = promedio(temp);
        System.out.println("El promedio es: "+ promedio);

        //mayor
        double mayor = 0;

        for (int i = 0; i < temp.length; i++) {
            if(temp[i] > mayor){
                mayor = temp[i];

            }          
        }
        System.out.println("La temperatura mayor es : " + mayor);

        //menor
        double menor = 0;
        for (int i = 0; i < temp.length; i++) {
            if(temp[i] < menor){
                menor = temp[i];
            }          
        }
        System.out.println("La temperatura menor es : " + menor);

        //mayor a 30

        int calor = 0;

        for (int i = 0; i < temp.length; i++) {

            if (temp[i] >= 30) {
                calor++;
            }
        }

        System.out.println("Dias calurosos: " + calor);

       //menos a 27
        int frio = 0;

        for (int i = 0; i < temp.length; i++) {

            if (temp[i] < 27) {
                frio++;
            }
        }

        System.out.println("Dias frios: " + frio);

        



                      
            
        }





}

