package androidx.core.os;

import F0.g;
import java.util.Locale;

public abstract class n {
    public static final Locale[] a;

    static {
        n.a = new Locale[]{new Locale("en", "XA"), new Locale("ar", "XB")};
    }

    public static Locale a(String s) {
        return Locale.forLanguageTag(s);
    }

    public static boolean b(Locale locale0, Locale locale1) {
        if(locale0.equals(locale1)) {
            return true;
        }
        if(!locale0.getLanguage().equals(locale1.getLanguage())) {
            return false;
        }
        Locale[] arr_locale = n.a;
        for(int v = 0; v < arr_locale.length; ++v) {
            if(arr_locale[v].equals(locale0)) {
                return false;
            }
        }
        for(int v1 = 0; v1 < arr_locale.length; ++v1) {
            if(arr_locale[v1].equals(locale1)) {
                return false;
            }
        }
        String s = g.maximizeAndGetScript(locale0);
        if(s.isEmpty()) {
            String s1 = locale0.getCountry();
            return s1.isEmpty() || s1.equals(locale1.getCountry());
        }
        return s.equals(g.maximizeAndGetScript(locale1));
    }
}

