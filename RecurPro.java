public class RecurPro {
    // public static int tillingProblem(int n){
    //     if(n == 0 || n==1){
    //         return 1;
    //     }
    //     int fnm1 = tillingProblem(n-1);
    //     int fnm2 = tillingProblem(n-2);
    //     int fn = fnm1 + fnm2;
    //     return fn;
    // }

    public static void removeDuplicates(String str,int idx,StringBuilder newstr,boolean[] map){
        if(idx == str.length()){
            System.out.println(newstr);
            return;
        }
        char currchar = str.charAt(idx);
        if(map[currchar -'a'] == true){
            removeDuplicates(str, idx+1, newstr, map);
        }else{
            map[currchar -'a'] = true;
            removeDuplicates(str, idx+1, newstr.append(currchar), map);
        }
    }

    public static int friendsPairing(int n){
        if(n == 1|| n==2){
            return n;
        }

        int fnm1 = friendsPairing(n-1);
        int fnm2 = friendsPairing(n-2);
        int pairways = (n-1) * fnm2;

        int totalWays = fnm1 + pairways;
        return totalWays;
    }

    public static void printBinStringsOnes(int n,int lastPlace,String str){
        if(n == 0){
            System.out.println(str);
            return;
        }

        printBinStringsOnes(n-1, 0, str+"0");
        if(lastPlace == 0){
            printBinStringsOnes(n-1, 1, str+"1");
        }
    }

    public static void printBinStrings(int n,int lastPlace,String str){
        if(n == 0){
            System.out.println(str);
            return;
        }

        printBinStrings(n-1, 1, str+"1");
        if(lastPlace == 1){
            printBinStrings(n-1, 0, str+"0");
        }
    }

    public static void Occurrences(int arr[]){
        int key = 2;
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == key){
                System.out.print(i+ " ");
                found = true;
            }
        }
    }

    public static void allOccerence(int arr[],int key,int i){
        if(i == arr.length){
            return;
        }

        if(arr[i] == key){
            System.out.print(i+" ");
        }
        allOccerence(arr, key, i+1);
    }

    public static int length(String str){
        if(str.length() == 0){
            return 0;
        }

        return length(str.substring(1))+1;
    }
    public static void main(String args[]){
        String str = "abcde";
        System.out.println(length(str));
    }
}
