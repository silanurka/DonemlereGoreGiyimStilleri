package core;

import Donemler.*;//Donemler paketinin içindeki TÜM class’ları al demek.
import model.GiyimStili;
import exception.GecersizSecimException;

public class StilSecici {

    public static GiyimStili stilGetir(int secim) {

        switch (secim) {
            case 1: return new Yetmisler();
            case 2: return new Seksenler();
            case 3: return new Doksanlar();
            case 4: return new IkiBinler();
            default: throw new GecersizSecimException();
        }
    }
}
