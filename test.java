import java.util.Scanner;

public class test{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //1- declare and initialize an array of String

        String[] Majors = {"cs", "cs-cs", "ce", "se",};
        String searchVal;
        System.out.println("please enter a major code ");
        searchVal = input.nextLine();

        int index = searchByValue(Majors, searchVal);
        if(index != -1){
            System.out.println("found at index " + index);
        }else{System.out.println("not found");}
    }

    public static int searchByValue(String[] cseMajors, String value){
        //i need to traverse the array to search
        for(int count = 0; count < cseMajors.length; count++){
            //check whether the value at the current index matches with my search 

            if(cseMajors[count].equals(value)){
                return count;

            }
            
        
    }
    return -1;
    }
}