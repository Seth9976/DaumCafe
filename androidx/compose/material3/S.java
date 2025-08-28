package androidx.compose.material3;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;

public abstract class s {
    public static final WeakHashMap a;

    static {
        s.a = new WeakHashMap();
    }

    public static final String toLocalString(int v, int v1, int v2, boolean z) {
        String s = v1 + '.' + v2 + '.' + z + '.' + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap0 = s.a;
        Object object0 = weakHashMap0.get(s);
        if(object0 == null) {
            object0 = NumberFormat.getIntegerInstance();
            ((NumberFormat)object0).setGroupingUsed(z);
            ((NumberFormat)object0).setMinimumIntegerDigits(v1);
            ((NumberFormat)object0).setMaximumIntegerDigits(v2);
            weakHashMap0.put(s, object0);
        }
        return ((NumberFormat)object0).format(v);
    }

    public static String toLocalString$default(int v, int v1, int v2, boolean z, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v1 = 1;
        }
        if((v3 & 2) != 0) {
            v2 = 40;
        }
        if((v3 & 4) != 0) {
            z = false;
        }
        return s.toLocalString(v, v1, v2, z);
    }
}

