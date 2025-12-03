import java.util.Random;
import java.util.Scanner;

public class LogisticsProject {
    public static void main(String[] args) {
    //  Variables&Tools

        double ilkinQaliqDeyeri = 100000.0;
        int catdirilmaGecikmesi = 0;
        int anbarOptimalliqBali = 75;
        double gomrukTemizlenmeFaizi = 0.0;
        String logistikaMenecerAd = "";
        boolean yukBloklandi = false;

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        //

        System.out.println("  -------  LOGISTICS SYSTEM  ------ ");
        System.out.println("\nZəhmət olmasa adınızı qeyd edin : ");
        logistikaMenecerAd = sc.nextLine();

        //  1. Anbar statusu və ilkin təchizat planı

        System.out.println("\n--- 1. Anbar Statusu və İlkin Təchizat Planı ---");

        ilkinQaliqDeyeri = 90000.0 + (rand.nextDouble() * (120000.0- 90000.0));
        anbarOptimalliqBali = 60 + rand.nextInt(86-60);
        double ilkinSifarisXerci = 15000.0 + (rand.nextDouble() * (25000.0- 15000.0));

        if(anbarOptimalliqBali < 70 ) {
            System.out.println("\n ----- Anbar optimallıq balınız aşağıdır. ------");
        }

        //   --- 2. Əsas Təchizat Dalğalarının Simulyasiyası (4 Dalğa) ---


        System.out.println("\n --- 2. Əsas Təchizat Dalğalarının Simulyasiyası (4 Dalğa) ---");

        for (int i = 1; i <= 4; i++) {

            int yukMiqdari = 5 + rand.nextInt(15-5);
            ilkinQaliqDeyeri +=(yukMiqdari*8000);
            anbarOptimalliqBali -= (int) (yukMiqdari/2.0);
            int anbarXetasi = rand.nextInt(101);

            if(anbarXetasi<15) {
                ilkinQaliqDeyeri -=2000.0;

            }
            if(anbarOptimalliqBali<50){
                yukBloklandi = true;
                break;
            }
        }

        //     --- 3. Daşınma Yolu Planlanması və Quru Yol Xərcləri ---



        if(!yukBloklandi) {
            System.out.println("\n--- 3. Daşınma Yolu Planlanması və Quru Yol Xərcləri ---");
            System.out.println("\n Zəhmət olmasa Quru yol məsafəsini km ilə qeyd edin: ");
            int quruYolMesafesi = sc.nextInt();
            double quruYolXerci = (quruYolMesafesi*1.5);
            ilkinQaliqDeyeri -= quruYolXerci;

            if(quruYolMesafesi>5000) {
                catdirilmaGecikmesi +=5;
            }
        }




    }
}
