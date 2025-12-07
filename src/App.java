public class App {
    public static void main(String[] args) throws Exception {
        // 1. Array de Índices (Tal cual tu imagen)
        int[] indice = new int[10];
        for (int i = 0; i < indice.length; i++) {
            indice[i] = i;
            System.out.print(indice[i] + "\t");
        }
        System.out.println();

        // 2. Array Main con aleatorios 0-200 (Tal cual tu imagen)
        int[] main = new int[10];
        for (int i = 0; i < main.length; i++) {
            main[i] = (int)(Math.random() * 201); // *201 para incluir el 200
            System.out.print(main[i] + "\t");
        }
        System.out.println("\n");

        // 3. SEPARACIÓN (Aquí expandimos tu lógica)
        // Necesitamos guardar los pequeños y grandes por separado primero
        int[] menores = new int[10];
        int[] mayores = new int[10];
        int contMenor = 0;
        int contMayor = 0;

        for (int i = 0; i < main.length; i++) {
            // Tu lógica de if:
            if (main[i] <= 100) {
                menores[contMenor] = main[i];
                contMenor++;
            } else {
                mayores[contMayor] = main[i];
                contMayor++;
            }
        }

        // 4. MEZCLA en el array 'fin' (Alternando)
        int[] fin = new int[10];
        int iMenor = 0; // índice para recorrer el array de menores
        int iMayor = 0; // índice para recorrer el array de mayores

        for (int i = 0; i < fin.length; i++) {
            
            // Si i es par (0, 2, 4...) intentamos poner un menor
            if (i % 2 == 0) {
                // Verificamos si quedan menores
                if (iMenor < contMenor) {
                    fin[i] = menores[iMenor];
                    iMenor++;
                } else {
                    // Si se acabaron los menores, ponemos mayor
                    fin[i] = mayores[iMayor];
                    iMayor++;
                }
            } 
            // Si i es impar (1, 3, 5...) intentamos poner un mayor
            else {
                // Verificamos si quedan mayores
                if (iMayor < contMayor) {
                    fin[i] = mayores[iMayor];
                    iMayor++;
                } else {
                    // Si se acabaron los mayores, ponemos menor
                    fin[i] = menores[iMenor];
                    iMenor++;
                }
            }
        }

        // 5. Mostrar resultado final
        System.out.println("Array ordenado (Menor - Mayor - Menor...):");
        // Mostramos índices de nuevo para que quede bonito
        for (int i = 0; i < 10; i++) System.out.print(i + "\t");
        System.out.println();
        // Mostramos el array fin
        for (int i = 0; i < fin.length; i++) {
            System.out.print(fin[i] + "\t");
        }
    }
}
