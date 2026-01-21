public class Chapter6{
    public static void main(String[] arg){
       String k =ppap("I have a scholar, I have a AP.") ;
       System.out.println(k);
       System.out.println(isPalindrome("Amy, must I jujitsu my ma"));
       System.out.println(pigLatin("car"));
        
        
        
    }
    
    public static String ppap(String str){
        String a = "";
        String b = "";
        for (int i=9; !(str.substring(i,i+1).equals(","));i++){
            String s = str.substring(i,i+1);
            a = a+s;   
        }
        
        int num = a.length();
        for (int i=19+num; !(str.substring(i,i+1).equals("."));i++){
            String s = str.substring(i,i+1);
            b = b+s;   
        }
        

        return "Uh! "+ b+ " " + a + ".";
        
    
        
    }
    
    public static boolean isPalindrome(String str){
        String string = "";
        String back = "";
        String nonLetter = ",.:;()[]{}!@#$%^&* "; 
        for (int i = 0; i < str.length();i++){
            String a = str.substring(i,i+1);
            if (nonLetter.contains(a)) continue;
            else string = string + a; 
        }
        
        string = string.toLowerCase();
        
        
        
        for (int i = string.length(); i >= 1;i--){
            String s = string.substring(i-1,i);
            if (nonLetter.contains(s)) continue;
            else back = back + s;                        
        }
        back = back.toLowerCase();
        
        
        return string.equals(back);
    
    
    
    }
    
    public static String convertToBinary(int num){
        String s = "";
        int remainder;
        String result = "";
        
        if(num ==0) return "0";
        
        else{
            while (num > 0){
            remainder = num%2;
            result = remainder + result;
            num = num/2;
            
            
        }

            return result;
        }

        
        
        
    }
    
    public static String translate(String msg){
    if (msg.length()<2) return msg;
    
    else{
        int i = msg.length();
        msg = msg.substring(1,i) + msg.substring(0,1) + "ay";
        return msg;
    }
    }

    public static String pigLatin(String msg){
        String result = "";
        String str = "";
        if (msg.length()<2) return msg;
        
        else{
            for (int i = 0; i < msg.length();i++){
                String s = msg.substring(i,i+1);
                if (s.equals(" ")) {
                    str = translate(str);
                    result = result + str + s;
                    str = "";
                
                
                }
                else str = str + s;  
                
                
            }
            
            if (!str.equals("")) return result + translate(str);
            
            else return result;
            
        }
        
        
        
        
    }
}