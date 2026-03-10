
public class gendertest{
    public static void main(String[] args){
  

    char gender='m';
    String genderString;

    switch(gender){
        case'M','m' :genderString = "Male";break;
        case'F' :genderString = "Female";break;
        default : genderString ="LBTQ+";break;
    }
   System.out.println(genderString);

    }
}