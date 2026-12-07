import java.util.Scanner;

public class SortowanieLiczb {

    private static final int ROZMIAR = 10;

    static void sortujMalejaco(int[] dane) {
        boolean zamieniono;
        int koniec = dane.length - 1;
        do {
            zamieniono = false;
            for (int i = 0; i < koniec; i++) {
                if (dane[i] < dane[i + 1]) {
                    int pomocnicza = dane[i];
                    dane[i] = dane[i + 1];
                    dane[i + 1] = pomocnicza;
                    zamieniono = true;
                }
            }
            koniec--;
        } while (zamieniono);
    }

    static void drukuj(int[] dane) {
        StringBuilder sb = new StringBuilder();
        for (int liczba : dane) {
            sb.append(liczba).append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        int[] liczby = new int[ROZMIAR];

        try (Scanner wejscie = new Scanner(System.in)) {
            System.out.println("Podaj " + ROZMIAR + " liczb:");
            for (int i = 0; i < liczby.length; i++) {
                liczby[i] = wejscie.nextInt();
            }
        }

        sortujMalejaco(liczby);
        drukuj(liczby);
    }
}