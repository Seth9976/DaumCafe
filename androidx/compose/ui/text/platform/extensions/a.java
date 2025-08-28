package androidx.compose.ui.text.platform.extensions;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import f0.e;
import f0.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.i0;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object localeSpan(g g0) {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(g0, 10));
        for(Object object0: g0) {
            arrayList0.add(((e)object0).getPlatformLocale());
        }
        Locale[] arr_locale = (Locale[])arrayList0.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList(((Locale[])Arrays.copyOf(arr_locale, arr_locale.length))));
    }

    public final void setTextLocales(AndroidTextPaint androidTextPaint0, g g0) {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(g0, 10));
        for(Object object0: g0) {
            arrayList0.add(((e)object0).getPlatformLocale());
        }
        Locale[] arr_locale = (Locale[])arrayList0.toArray(new Locale[0]);
        androidTextPaint0.setTextLocales(new LocaleList(((Locale[])Arrays.copyOf(arr_locale, arr_locale.length))));
    }
}

