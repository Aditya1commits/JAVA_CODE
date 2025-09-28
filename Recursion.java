
public class Recursion {
    public static void PrintDec(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        PrintDec(n-1);
    }

    public static void PrintInc(int n){
        if(n == 1){
            System.out.print(n+" ");
            return;
        }
        PrintInc(n-1);
        System.out.print(n+" ");
    }

    public static int Factorial(int n){
        if(n==1){
            return 1;
        }
        int fnm1 = Factorial(n-1);
        int fn = n * fnm1;
        return fn;
    }

    public static int NnaturalN(int n){
        if(n == 1){
            return 1;
        }
        int fnm1 = NnaturalN(n-1);
        int fn = n + fnm1;
        return fn;
    }

    public static int fibonacci(int n){
        if(n == 0 || n == 1) {
            return n;
        } 
        int fn1 = fibonacci(n-1);
        int fn2 = fibonacci(n-2);
        int fn = fn1 + fn2;
        return fn;
    }

    public static boolean isSorted(int arr[],int i){
        if(i == arr.length-1){
            return true;
        }

        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    public static int firstOccerence(int arr[],int key,int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstOccerence(arr, key, i+1);
    }

    public static int lastOccerence(int arr[],int key,int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccerence(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    }

    public static int Power(int x,int n){
        if(n == 0){
            return 1;
        }
        return x * Power(x, n-1);
    }

    public static int optimizedPower(int a,int n){
        if(n== 0){
            return 1;
        }
        int halfPower = optimizedPower(a, n/2);
        int halfPowersq = halfPower * halfPower;
        if(n % 2 != 0){
            halfPowersq = a * halfPowersq;
        }
        return halfPowersq;
    }
    public static void main(String args[]){
        // int arr[] = {1,2,4,5,6,3,5,4};
        System.out.println(optimizedPower(2,10));
    }
}
