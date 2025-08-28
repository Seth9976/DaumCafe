package androidx.compose.material3;

import java.util.Locale;

public interface d0 {
    String formatDate(Long arg1, Locale arg2, boolean arg3);

    static String formatDate$default(d0 d00, Long long0, Locale locale0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatDate");
        }
        if((v & 4) != 0) {
            z = false;
        }
        return ((e0)d00).formatDate(long0, locale0, z);
    }

    String formatMonthYear(Long arg1, Locale arg2);
}

