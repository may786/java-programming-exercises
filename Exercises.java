import java.util.*;
public class Exercises{
 static Map<String,Integer> wordCounts(String s){Map<String,Integer> m=new TreeMap<>();for(String w:s.toLowerCase(Locale.ROOT).split("[^a-z0-9]+"))if(!w.isBlank())m.merge(w,1,Integer::sum);return m;}
 static boolean palindrome(String s){String t=s.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]","");return t.equals(new StringBuilder(t).reverse().toString());}
 static int maxSubarray(int[] a){if(a.length==0)throw new IllegalArgumentException();int best=a[0],current=a[0];for(int i=1;i<a.length;i++){current=Math.max(a[i],current+a[i]);best=Math.max(best,current);}return best;}
 static int binarySearch(int[] a,int target){int l=0,h=a.length-1;while(l<=h){int m=l+(h-l)/2;if(a[m]==target)return m;if(a[m]<target)l=m+1;else h=m-1;}return -1;}
 static List<Integer> primes(int n){List<Integer> out=new ArrayList<>();for(int k=2;k<=n;k++){boolean p=true;for(int j=2;j<=k/j;j++)if(k%j==0){p=false;break;}if(p)out.add(k);}return out;}
 static List<String> dedupe(List<String> names){return new ArrayList<>(new LinkedHashSet<>(names));}
 static Map<String,Long> totals(List<Order> rows){Map<String,Long> out=new TreeMap<>();for(var o:rows)out.merge(o.customer(),o.cents(),Math::addExact);return out;}
 record Order(String customer,long cents){}
 static String reverseWords(String text){var list=Arrays.asList(text.trim().split("\s+"));Collections.reverse(list);return String.join(" ",list);}
 static void check(Object a,Object b){if(!Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
 public static void main(String[] args){
 check(wordCounts("red red BLUE"),Map.of("red",2,"blue",1));check(palindrome("Never odd or even"),true);
 check(maxSubarray(new int[]{-3,4,-1,2}),5);check(binarySearch(new int[]{1,5,7},5),1);check(binarySearch(new int[]{},1),-1);
 check(primes(10),List.of(2,3,5,7));check(dedupe(List.of("A","A","B")),List.of("A","B"));
 check(totals(List.of(new Order("A",2),new Order("A",3))),Map.of("A",5L));check(reverseWords("one two three"),"three two one");
 System.out.println("9 checks passed");
 }
}
