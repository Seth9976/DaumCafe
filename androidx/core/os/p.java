package androidx.core.os;

import A6.a;
import android.os.Build.VERSION;
import android.os.LocaleList;
import java.util.Locale;

public final class p {
    public final r a;
    public static final p b;

    static {
        p.b = p.create(new Locale[0]);
    }

    public p(r r0) {
        super();
        this.a = r0;
    }

    public static p create(Locale[] arr_locale) {
        return p.wrap(o.a(arr_locale));
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof p && this.a.equals(((p)object0).a);
    }

    public static p forLanguageTags(String s) {
        if(s != null && !s.isEmpty()) {
            String[] arr_s = s.split(",", -1);
            Locale[] arr_locale = new Locale[arr_s.length];
            for(int v = 0; v < arr_s.length; ++v) {
                arr_locale[v] = n.a(arr_s[v]);
            }
            return p.create(arr_locale);
        }
        return p.getEmptyLocaleList();
    }

    public Locale get(int v) {
        return this.a.get(v);
    }

    public static p getAdjustedDefault() {
        return p.wrap(o.b());
    }

    public static p getDefault() {
        return p.wrap(o.c());
    }

    public static p getEmptyLocaleList() {
        return p.b;
    }

    public Locale getFirstMatch(String[] arr_s) {
        return this.a.getFirstMatch(arr_s);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public int indexOf(Locale locale0) {
        return this.a.indexOf(locale0);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public static boolean matchesLanguageAndScript(Locale locale0, Locale locale1) {
        return Build.VERSION.SDK_INT < 33 ? n.b(locale0, locale1) : a.B(locale0, locale1);
    }

    public int size() {
        return this.a.size();
    }

    public String toLanguageTags() {
        return this.a.toLanguageTags();
    }

    @Override
    public String toString() {
        return this.a.toString();
    }

    public Object unwrap() {
        return this.a.getLocaleList();
    }

    public static p wrap(LocaleList localeList0) {
        return new p(new r(localeList0));
    }

    @Deprecated
    public static p wrap(Object object0) {
        return p.wrap(((LocaleList)object0));
    }
}

