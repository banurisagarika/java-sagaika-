<<<<<<< HEAD
/* create an acc class name accno over the equals method if the name and balance are equal return true */

public class Account {
    String name;
    int accno;
    int balance;

    Account(String name, int accno,int balance){
        this.name = name;
        this.accno=accno;
        this.balance=balance;
    } 
}
@Override public boolean equals(Object obj){
    if((obj instanceof Account)&&this.balance==other.balance){
        return true;
    }
    return false;
}
class hi{
public static void main(String[] args){
    Account o1=new Account("ravi",1234,10000);
    Account o2=new Account("nipeksha",2345,10000);
    System.out.print(o1.equals(o2));

}
=======
/* create an acc class name accno over the equals method if the name and balance are equal return true */

public class Account {
    String name;
    int accno;
    int balance;

    Account(String name, int accno,int balance){
        this.name = name;
        this.accno=accno;
        this.balance=balance;
    } 
}
@Override public boolean equals(Object obj){
    if((obj instanceof Account)&&this.balance==other.balance){
        return true;
    }
    return false;
}
class hi{
public static void main(String[] args){
    Account o1=new Account("ravi",1234,10000);
    Account o2=new Account("nipeksha",2345,10000);
    System.out.print(o1.equals(o2));

}
>>>>>>> dc7f64ece5270f56c70e9f2c2c7edbd856c70585
}