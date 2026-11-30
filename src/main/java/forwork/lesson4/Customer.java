package forwork.lesson4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Customer implements Comparable<Customer>{
    public static void main(String[] args){
        List<Customer> cList = new ArrayList<Customer>();
    Customer customer = new Customer("Павлов","Родион","Евгеньевич",523455678,41832111);
    Customer customer1 = new Customer("Павленко","Кондрат","Евгеньевич",723455678,41832112);
    Customer customer2 = new Customer("Смирнов","Себастьян","Евгеньевич",126455678,418323111);
    Customer customer3 = new Customer("Григорович","Родион","Федорович",523454678,41832211);
    Customer customer4 = new Customer("Наливайкин","Артамон","Фролович",223455678,41832331);
        cList.add(customer);
        cList.add(customer1);
        cList.add(customer2);
        cList.add(customer3);
        cList.add(customer4);
     Collections.sort(cList, new Comparator<Customer>() {

         @Override
         public int compare(Customer o1, Customer o2) {
             return o1.getLastName().compareTo(o2.getLastName());
         }
     });
        System.out.println("Имя покупателя с самой длинной фамилией "+cList.get(0).firstName+" "+cList.get(0).lastName);

       for (Customer c: cList)
       {
           if(c.getMiddleName()=="Евгеньевич")
               System.out.println("Покупатель с отчеством Евгеньевич "+c.getFirstName() +" "+c.getMiddleName()+" "+c.getLastName());
       }

        for (Customer c: cList)
        {
            int number = c.getCardNumber();
            String stringNumber = String.valueOf(number).substring(0,1);
            if(stringNumber.equals("5"))
            {System.out.println("С первой цифрой номера кредитки 5 "+c.getFirstName() +" "+c.getMiddleName()+" "+c.getLastName()+" "+c.getCardNumber());}
        }
    }
    String lastName;
    String firstName;
    String middleName;
    int cardNumber;
    int accountNumber;

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    Customer(String lastName, String firstName, String middleName, int cardNumber, int accountNumber)
    {
        this.lastName=lastName;
        this.firstName=firstName;
        this.middleName=middleName;
        this.cardNumber=cardNumber;
        this.accountNumber=accountNumber;
    }

    @Override
    public int compareTo(Customer o) {
        return this.getLastName().length() - o.getLastName().length();
    }


}
