public class Bit{
    public static void oddOrEven(int n){
        int Bitmarks = 1;
        if((n & Bitmarks) == 0){
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }

    public static int Getbit(int n,int i){
        int Bitmarks = 1<<i;
        if((n & Bitmarks) == 0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int Setbit(int n,int i){
        int Bitmarks = 1<<i;
        return n | Bitmarks;
    }

    public static int ClearBit(int n,int i){
    int Bitmarks = ~(1<<i);
    return n & Bitmarks;
}
    public static int updateIthBit(int n,int i,int newBit){
        if(newBit == 0){
            return ClearBit(n, i);

        }else{
            return Setbit(n, i);
        }
    }
    
    public static int clearIBits(int n,int i){
    int Bitmarks = (~0)<<i;
    return n  & Bitmarks;
    }

    public static boolean isPoweroftwo(int n){
        return (n&(n-1)) == 0;
    }

    public static int countsetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    public static int fastExpo(int a,int n){
        int ans = 1;
        while(n>0){
            if((n & 1) != 0){
                ans = ans * a;
            }
            a = a* a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String args[]){
        System.out.println(2^2);
    }
}