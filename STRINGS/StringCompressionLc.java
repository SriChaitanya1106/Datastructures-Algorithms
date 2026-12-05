package STRINGS;

public class StringCompressionLc {
    public static int compress(char[] chars) {
        int idx = 0;
        for(int i = 0; i < chars.length; i++){
            int count = 0;
            char ch = chars[i];
            while(i < chars.length && chars[i] == ch){
                count++;
                i++;
            }
            if(count == 1){
                chars[idx++] = ch;
            }else{
                chars[idx++] = ch;
                String str = String.valueOf(count);
                for(char dig : str.toCharArray()){
                    chars[idx++] = dig;
                }
            }
            i--;
        }
        return idx;
    }
    public static void main(String[] args) {
        char[] chars = {'a','a','b','b','c','c','c'};
        System.out.println(compress(chars));
    }
}
