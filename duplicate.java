import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i!=j){
                    
                
                    if (arr[i] == arr[j] && j>i) {
                    System.out.print(arr[i] + " ");
                    break;
                    }
                    else if(arr[i]==arr[j] && j<i){
                    break;
                    }
                }
            }

            
        }
    }
}
