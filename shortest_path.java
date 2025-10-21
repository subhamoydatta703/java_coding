
public class shortest_path {

    public static float shortPath(String path){
        int x=0, y=0;
        for(int i=0; i<path.length(); i++){
            char d =path.charAt(i);
            if(d=='E'){
                x++;
            }else if(d=='W'){
                x--;
            }else if(d=='N'){
                y++;
            }else{y--;}
        }int x2=(int)Math.pow(x, 2), y2=(int)Math.pow(y, 2);
        return (float)Math.sqrt(x2+y2);
    }
    public static void main(String[] args){
        String path = "WSSNNEEWNE";
        System.out.print(shortPath(path));
    }
}
