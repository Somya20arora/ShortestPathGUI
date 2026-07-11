public class practisedemo {
  /* // RECURSION PRINTING NAME 
   static void show(int num){
        if (num==0){
        return;
        }
        System.out.println("Somya" );
        show(num - 1);
        //After fall
        System.out.println("Arora" );
    }
    public static void main(String[] args) {
        show(5 );
}}
*/

  /*   // FACTORIAL 
     static void computeFact(int num, int result){
        if(num==1){
            System.out.println(result);
            return;
        }
        
        computeFact(num-1, result*num);
    }
        public static void main(String[] args) {
            computeFact(5, 1);
        }
        */

        // Questions MUST TRY
      /*   //Sum of n numbers 
        static void sum0FN(intn, int sum)
      */

      /*   // FACTORIAL RECURSION
        static int fact(int num){
            if(num==1){
                return 1;
            }
            int result = fact(num-1 );
            return result * num;
        }
        public static void main(String[] args) {
            //fact(5,1)
            System.out.println(fact(5));
        }

        //MAX ELEMENT IN ARRAY
        // 1st METHOD int based
        static int max(int arr[], int index){
            if(index == arr.length){
                return Integer.MIN_VALUE;
            }
       int maxValue = max(arr, index+ 1);
       if(arr[index]>maxValue){
        maxValue = arr[index];
       }
        return maxValue;
        }
         // 2nd METHOD void based
        static void max(int arr[], int index, int maxValue){
            if(arr.length == index){
                System.out.println(maxValue);
                return;
            }
            if(arr[index]>maxValue){
                maxValue = arr[index];
            }
         max(arr, index+1 , maxValue);
        }

        public static void main(String[] args) {
            int arr[] = { 90,1,5,10,16,18};
            max(arr,index 0 , maxValue 0 );
            System.out.println(max(arr, index 0));
        }*/

        static void tree(int num){
            if (num<=0){
                return;
            }
            System.out.println("Pre Call " + num);
            tree(num - 1);
            System.out.println("Mid Call" + num);
            tree(num-2);
            System.out.println("Post Call" + num);
        }      
          public static void main(String[] args) {
            tree(3);
        }
    }     


    

