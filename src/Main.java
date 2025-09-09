public class Main {
    public static void main(String[] args) {
        String[] songs = {"rodeo dr","mon amour","underground kings",
                "wants and needs","back on"};
        System.out.println(getSong(songs,incrementPlayCount(2)));
        System.out.println(getSong(songs,3));
        System.out.println(getSong(songs,4));
    }
    public static String getSong(String[] songs, int index) {
            if (index > 4 || index < 0) {
               return "Invalid index";
            } else {
                return songs[index];
        }
    }
    public static int incrementPlayCount(int playCount){
        return playCount++;
    }
}