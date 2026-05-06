
public class direction {
    public static void main(String[] args) {
        String dir = "WNEEENESENNN";
        int x=0, y=0;
        for(int i=0; i<dir.length();i++){
            if(dir.charAt(i) == 'N'){
                y++;
            }else if(dir.charAt(i) == 'E'){
                x++;
            }else if(dir.charAt(i) == 'S'){
                y--;
            }else if(dir.charAt(i) == 'W'){
                x--;
            }
        }
        int len =(int) Math.sqrt((x*x) + (y*y));
        System.out.println("Heres the length: "+len);
    }
}
