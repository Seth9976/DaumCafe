package net.daum.android.cafe.util;

import android.os.LocaleList;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale.Builder;
import java.util.Locale;
import java.util.Map;

public abstract class c0 {
    public static final Map a;

    static {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("iw", "he");
        hashMap0.put("ji", "yi");
        hashMap0.put("in", "id");
        hashMap0.put("tl", "fil");
        c0.a = Collections.unmodifiableMap(hashMap0);
    }

    public static String autoSelectLang(String s, String s1) {
        return c0.isKo() ? s : s1;
    }

    public static String getDefaultLocaleListString() {
        return c0.toLanguageTags(LocaleList.getDefault());
    }

    public static String getDefaultLocaleString() {
        return c0.toLanguageTag(Locale.getDefault());
    }

    public static String getUpdatedLanguageForChromium(String s) {
        String s1 = (String)c0.a.get(s);
        return s1 == null ? s : s1;
    }

    public static Locale getUpdatedLocaleForChromium(Locale locale0) {
        String s = locale0.getLanguage();
        String s1 = (String)c0.a.get(s);
        return s1 == null ? locale0 : new Locale.Builder().setLocale(locale0).setLanguage(s1).build();
    }

    public static boolean isKo() {
        return c0.getDefaultLocaleListString().toLowerCase().startsWith("ko");
    }

    public static String toLanguageTag(Locale locale0) {
        String s = c0.getUpdatedLanguageForChromium(locale0.getLanguage());
        String s1 = locale0.getCountry();
        if(s.equals("no") && s1.equals("NO") && locale0.getVariant().equals("NY")) {
            return "nn-NO";
        }
        return s1.isEmpty() ? s : s + "-" + s1;
    }

    public static String toLanguageTags(LocaleList localeList0) {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < localeList0.size(); ++v) {
            arrayList0.add(c0.toLanguageTag(c0.getUpdatedLocaleForChromium(localeList0.get(v))));
        }
        return TextUtils.join(",", arrayList0);
    }
}

