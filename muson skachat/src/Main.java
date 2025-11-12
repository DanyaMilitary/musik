import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SaveImage si = new SaveImage();
        System.out.println("Скачать трек? 52 – конечно брат");
        if(sc.nextInt()==52){
            System.out.println("Назови меня, господин!");
            String nameFle = sc.next();
            if(nameFle.isEmpty()){
                nameFle = si.savePathEx;
            }
            System.out.println("Пример ссылочки:\t"+si.fileURLEx);
            System.out.println("Ссылочку закинь мне пж: ");
            String url = sc.next();
            si.downloadImage(url, nameFle);
        }
    }
}