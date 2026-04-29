import java.util.*;
class Items{
    double profit;
    double weight;
    Items(double p,double w){
        profit=p;
        weight=w;
    }
}
class ItemValue implements Comparator<Items>{
    public int compare(Items a,Items b){
        double r1=a.profit/a.weight;
        double r2=b.profit/b.weight;
        if(r1<r2) return 1;
        else if(r1>r2) return -1;
        else return 0;
        
    }
}
public class knapsack1 {
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int W=sc.nextInt();
        Items[] it=new Items[n];
        int totalprofit=0;
        for(int i=0;i<n;i++){
            double profit=sc.nextInt();
            double weight=sc.nextInt();
            it[i]=new Items(profit,weight);
        }
        Arrays.sort(it,new ItemValue());
        for(int i=0;i<n;i++){
            if(it[i].weight<=W){
                W-=it[i].weight;
                totalprofit+=it[i].profit;
            }
            else if(W!=0){
                 totalprofit+=(W/it[i].weight )*it[i].profit;
                 W=0;
                 break;
            }
            else break;

        }
        System.out.println(totalprofit);        
sc.close();

    }
}
