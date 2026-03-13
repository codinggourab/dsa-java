package seraching;

public class SearchInString  {
    static void main() {
        String name = "Gourab";
        char target = 'k';
        System.out.println(searchStr(name, target));

    }

    static boolean searchStr(String name, char target){

        for(char c : name.toCharArray()){
            if(c == target){
                return true;
            }
        }
        return false;
    }
}
