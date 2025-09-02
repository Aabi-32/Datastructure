package Strings;

public class LongestPrefix {
    public static void main(String[] args) {
        String[] strg1 = new String[] {"flower","flow","flight"};
        String[] strg2 = new String[] {"dog","double","down"};

        System.out.println(longestCommonPrefix(strg2));
    }
    public static  String longestCommonPrefix(String[] strs)
    {
        String prefix = strs[0];
        for (int i=1; i<strs.length; i++) {

            while(strs[i].indexOf(prefix) !=0) {

                prefix = prefix.substring(0,prefix.length()-1);

                if(prefix.isEmpty()) {
                    return "";
                }

            }


        }
        return prefix;
    }
}
