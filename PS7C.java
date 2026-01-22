import java.util.ArrayList;
public class PS7C {
    public static void main (String[] args) {
        int n = 10;
        int even = 200;
    }
    public static void goldbach(int even) {
        int numone = 0;
        int numtwo = 0;
        boolean found = false;
        ArrayList<Integer> lst = primes(even);
        while (found !=true) {
            for (int first = lst.size()-1; first>=0; first--) {//start with largest
                for (int second = 0; second<lst.size(); second++) {
                    if (lst.get(first)+lst.get(second)==even) {
                        numone = lst.get(first);
                        numtwo = lst.get(second);
                        found = true;
                    }
                }
            }
        }
        System.out.println(even + " = " + numone + " + " + numtwo);
    }
    public static ArrayList<Integer> primes(int n){
        ArrayList<Integer> lst = new ArrayList();
        for (int i= 2; i<=n; i++) {
            lst.add(i);
        }
        System.out.println(lst);
        int index = 0;
        //remove multiples of p greater than p
        while (index<lst.size()) {
            int p = lst.get(index); 
            for (int i = lst.size()-1; i>=0; i--) {
                if (lst.get(i) %p == 0 && lst.get(i)>p) {
                    lst.remove( lst.indexOf( lst.get(i) ));
                }
            }
            index++;
        
        }
        return lst;
    }
    public static ArrayList<Integer> bigInt (ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> lst = new ArrayList();
        int i = a.size() -1;
        int j = b.size() -1;
        int leftover = 0;
        while (i>=0 || j>=0) {
            int sum = leftover;
            if (i>=0) {
                sum += a.get(i);
                i--;
            } 
            if (i>=0) {
                sum += b.get(j);
                j--;
            }
            lst.add(0, sum%10);
            leftover = sum/10;
        }
        if (leftover>0) {
            lst.add(0, leftover);
        }
        return lst;
    }
}