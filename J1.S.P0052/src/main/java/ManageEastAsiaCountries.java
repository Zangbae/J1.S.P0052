import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

import static java.util.Collections.*;

public class ManageEastAsiaCountries {
    ArrayList <EastAsiaCountries>ListEastAsiaCountries = new ArrayList();
    public void addCountryInformation(EastAsiaCountries country) throws Exception
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("code country: ");
        String countryCode = scanner.nextLine();
        System.out.println("name country: ");
        String nameCountry = scanner.nextLine();
        System.out.println("total country: ");
        float totalCountry = scanner.nextFloat();
        scanner.nextLine();
        System.out.println("EastAsia: ");
        String East = scanner.nextLine();
        country = new EastAsiaCountries(countryCode, nameCountry, totalCountry, East);
    }
    public void getRecentlyEnteredInformation() throws Exception{
        for(int i =0 ; i < ListEastAsiaCountries.size(); i++){
            EastAsiaCountries temp = ListEastAsiaCountries.get(i);
            temp.display();
        }
    }
    public void searchInformationByName(String name) throws Exception{
        for(int i = 0; i < ListEastAsiaCountries.size(); i++){
            EastAsiaCountries temp = ListEastAsiaCountries.get(i);
            if(temp.getCountryName().equalsIgnoreCase(name)){
                temp.display();
            }
        }
    }
    public void sortInformationByAscendingOrder(ArrayList<EastAsiaCountries> clone){
        Collections.sort(clone, (a,b)-> a.getCountryName().compareToIgnoreCase(b.countryName));
    }


}

