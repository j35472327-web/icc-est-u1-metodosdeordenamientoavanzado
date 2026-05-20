public class Merge {
    public void mergeSort(int[] array) {

        //Caso base
        if (array.length <= 1){
            return;
        }
        //Mitad del arreglo
        int mid = array.length /2;

        // Subarreglo izquierda
        int [] left = new int[mid];

        //Subarreglo derecho
        int [] ring = new int[array.length -mid];

        //Copiar datos al arreglo izquierdo
        for (int i = 0; i < mid; i++){}
        
        //Copiar datos al arreglo derecho 
        for (int i = mid; i < array.length; i++){} 

        //Llamadas recursivas 
        mergeSort(left);
        mergeSort(ring);
          
            


        

    }
    
}
