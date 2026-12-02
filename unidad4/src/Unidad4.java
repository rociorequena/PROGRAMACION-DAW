import java.util.Scanner;

public class Unidad4{
    public static void main(String[] args) {
        //Creación de vector de enteros
        // int[] numeros={4,7,3,9}; // Es lo mismo que int array[];
        // //Puedo acceder a posiciones desde 0 a su longitud
        // numeros[0]=3;//Array[4] dará fallo

        // //Puedo recorrer su contenido e imprimirlo. Fijaros que empieza en 0 y termina en longitud
        // System.out.println("Vector inicial: ");
        // for(int i=0;i<4;i++){
        //     System.out.print(numeros[i]+", ");
        // }
        // System.out.println();
        // //Y si quiero cambiar el contenido?
        // System.out.println("Vector RESULTADO: ");
        // for(int i=0;i<numeros.length;i++){//Fíjate que es mejor recorrerlo según el tamaño del vector
        //     numeros[i]=(int) (Math.random()*(10)+1);
        //     System.out.print(numeros[i]+", ");
        // }
        // System.out.println();
        
        // /**
        //  * Sólo pueden ser vectores de tipos básicos como int, double?? 
        //  * NO, también se pueden vectores de objetos
        // */
        // Persona p1= new Persona("David",33);
        // Persona p2= new Persona("María",25);
        // p1.setPareja(p2);
        // //Vector personas que tiene dos valores nulos y que se asignará la referencia a los dos anteriores
        // Persona[] personas={null,null};
        // personas[0]=p1;
        // personas[1]=p2;
        // //Mostrar contenido de p1
        // p1.infoPersona();
        // p2.infoPersona();

        // //USO de un vector como parámetro de una función
        // int[] numeros={4,7,3,9}; // Es lo mismo que int array[];
        // int[] resultado=null;
        // resultado=multiplica2(numeros);
        // //Sacar resultado
        // System.out.print("Resultado: ");
        // for(int i=0;i<resultado.length;i++){
        //     System.out.print(resultado[i]+", ");
        // }
        // System.out.println();
 
        // //Salida cuando se usa el propio parámetro dentro de la función
        // multiplica2bis(numeros);
        // //Sacar resultado
        // System.out.print("Resultado: ");
        // for(int i=0;i<numeros.length;i++){
        //     System.out.print(numeros[i]+", ");
        // }
        // System.out.println();


        // int valor=5;
        // mutliplica3(valor);
        // System.out.println(valor);

        // //USO DE MATRICES
        // String[][] comidas = {
        //     {"Avena", "Cereal", "Huevo", "Yogur", "Fruta", "Pan tostado con aguacate", "Hotcakes"},
        //     {"Pollo", "Sándwich", "Verduras", "Atún", "Bistec", "Champiñones"},
        //     {"Frijoles", "Quesadillas", "Estofado", "Picadillo", "Lasaña", "Ensalada", "Pizza"}
        // };
        // String[] b = comidas[1];
        // System.out.println(comidas[1][2]);
        // System.out.println(b[2]);

        // //RECORRER una matriz
        // //DE ARRIBA ABAJO Y DE IZQUIERDA DERECHA
        // //Recorrer filas
        // for(int i=0;i<comidas.length;i++){
        //     //Recorrer columnas
        //     for(int j=0;j<comidas[i].length;j++){
        //         System.out.print(comidas[i][j]+"- ");
        //     }
        //     System.out.println();
        // }

        // //PRÁCTICA
        // int[] practica={4,5,1,8,5};
        // // int[] copia={0,0,0,0,0};
        // // int[] copia2=null;
        // // copia2=copiaVector(practica);

        // //ACTIVIDAD: Función que devuelve la posición donde está el número en un vector
        // System.out.println(buscaNumero(practica, 4));
        // System.out.println(buscaNumero(practica, 7));
        // System.out.println(buscaNumero(practica, 5));
        // System.out.println(buscaNumero2(practica, 5));



        //ACTIVIDAD HORARIO
        // String[][] horario={
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        //     {"BASES DE DATOS","LMSGI","PROGRAMACIÓN","Digitalización","Entornos Desarrollo"},
        // };
        // imprimeHorario(horario);

        // //ACTIVIDAD SUMAR MATRICES y mostar el resultado
        // int[][] resultado=null;
        // //Refuerzo visual de la forma matriz, NO HAY POR QUÉ HACERLO ASÍ, PUEDE SER SEGUIDA
        // int[][] a={ {2,0,1},
        //             {3,0,0},
        //             {5,1,1} };
        // int[][] b={{1,0,1},{1,2,1},{1,1,0} };
        // resultado=sumaMatrices(a, b);
        // for(int i=0;i<resultado.length;i++){
        //     for(int j=0;j<resultado[i].length;j++){
        //         System.out.print(resultado[i][j]+", ");
        //     }
        //     System.out.println();
        // }

        //EXPLICACIONES SOBRE ACTIVIDADES CON VECTOR Y MATRICES (diapositiva 8)
        //Leer datos en un vector de notas y mostrar el resultado
        // double[] notas={0,0,0,0,0,0,0,0,0,0};
        // leerDatosVector(notas);
        // for(int i =0;i<notas.length;i++){
        //     System.out.print(notas[i]);
        // }
        // System.out.println();
        //Calcular la media de un vector de notas
        // double[] notas={8,5,7,9.5,3,2,-3,4,1.2,7.5};
        // mediaVector(notas);

        //Estructura de vectores y matriz del ejercicio 2 (esquema)
        // String[] localidades={"Albox","Huércal-Overa","Vera","Pulpí"};
        // double[][] temperaturas={
        //     {22,18.5,30},
        //     {},
        //     {},
        //     {}
        // };
        // //Para mostrar cada población
        // for(int i=0;i<temperaturas.length;i++){//Recorrer localidades
        //     for(int j=0;j<temperaturas[i].length;j++){//Recorrer sus temperaturas
        //         System.out.print(temperaturas[i][j]+"|");
        //     }
        //     System.out.println();
        // }


        //PROUCTO DE 2 MATRICES
        int[][] a={{1,2},{3,1}};
        int[][] b={{0,1,3},{2,1,4}};
        int[][] c={{0,0,0},{0,0,0}};

        /**
        * ¿Cómo sería el producto para la coordenada C[i][j]?
        * Ten en cuenta que i son las filas de A y j las columnas de B
        * C[0][0]=A[0][0]*B[0][0] + A[0][1]*B[1][0] 
        * C[0][1]=A[0][0]*B[0][1] + A[0][1]*B[1][1]
        * C[1][0]=A[1][0]*B[0][0] + A[1][1]*B[1][0]
        * C[1][1]=A[1][0]*B[0][1] + A[1][1]*B[1][1]
        * Fíjate en el patrón i,j,k: C[i][j]=A[i][0]*B[0][j] + A[i][1]*B[1][k]
        * con k=0,1 que son las filas de A
        */
        for (int i = 0; i < a.length; i++) {//Recorrer las filas de A
            for (int j = 0; j < b[i].length; j++) {//Recorrer las columnas de B
                for (int k = 0; k < a[i].length; k++) {//Recorrer las filas de A
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        //Mostrar el resultado de C
        for (int i=0;i<c.length;i++){
            for(int j=0;j<c[i].length;j++){
                System.out.print(c[i][j]+",");
            }
            System.out.println();
        }


    }
    public static int buscaNumero(int[] vector, int numero){
        int encontrado=-1;
        for(int i=0;i<vector.length;i++){
            if(vector[i]==numero) encontrado=i;
        }
        return encontrado;
    }
    //Opción 2 hacer que sólo saque la primera vez que encuentra el número con ejemplo {4,5,1,8,5}
    public static int buscaNumero2(int[] vector, int numero){
        int encontrado=-1;
        boolean salida=false;
        // int i=0;
        // while(!salida){
        //     if(vector[i]==numero){ 
        //         encontrado=i;
        //         salida=true;
        //     }
        //     i++;
        // }
        // for(int i=0;i<vector.length && !salida;i++){
        //     if(vector[i]==numero){ 
        //         encontrado=i;
        //         salida=true;
        //     }
        // }
        for(int i=0;i<vector.length;i++){
            if(vector[i]==numero){ 
                encontrado=i;
                break;
            }
        }
        return encontrado;
    }

    //Función para imprimir el horario
    public static void imprimeHorario(String[][] horario){
        //Elegir el día (Scanner o valor de 0 a 4 que se corresponde de lunes a viernes)
        int dia=3;
        //Aquí habría un switch que según el día imprime cada columna
        System.out.println("IMPRIMIR LAS ASIGNATURAS DEL DÍA "+dia);
        for(int i=0;i<6;i++){
            System.out.println(horario[i][dia]);
        }
    }

    public static int[][] sumaMatrices(int[][] a, int[][] b){
        int[][]c={  {0,0,0},
                    {0,0,0},
                    {0,0,0},};
        //Realiza en c la suma de a y b
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                c[i][j]=a[i][j]+b[i][j];
            }
        }
        return c;
    }
    //Función para multiplicar por 2 cada valor en la posición del vector
    public static int[] multiplica2(int[] vector){
        int[] salida={0,0,0,0};
        for(int i=0;i<vector.length;i++){
            salida[i]=2*vector[i];
        }
        return salida;
    }
    //¡OJO! con esto si se hace sobre el vector como parámetro!!!
    public static void multiplica2bis(int[] vector){
        
        for(int i=0;i<vector.length;i++){
            vector[i]=3*vector[i];
        }
    }
    //Explicación de lo que pasa cuando se pasa un vector frente a un parámetro "normal"
    public static void mutliplica3(int valor){
        valor=3*valor;
    }

    public static int[] copiaVector(int[] vector){
        int[] copia={0,0,0,0,0};
        for(int i=0;i<vector.length;i++){
            copia[i]=vector[i];
        }
        return copia;
    }
    public static void leerDatosVector(double[] notas){
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<notas.length;i++){
            //LEER POR TECLADO EL VALOR
            System.out.print("Introduce un valor en la posición "+i+": ");
            notas[i]=sc.nextDouble();
        }
    }

    public static void mediaVector(double[] notas){
        double maximo=0,minimo=0;
        for(int i=0;i<notas.length;i++){
            if(i==0){//Valor inicial para máximo y mínimo
                maximo=notas[i];
                minimo=notas[i];
            }
            else{
                if(notas[i]>maximo){
                    maximo=notas[i];
                }
                if(notas[i]<minimo){
                    minimo=notas[i];
                }
                
            }
        }
        //Mostrar el mínimo y máximo
        System.out.println("El máximo es: "+maximo+" y el minomo: "+minimo);
    }
}