package F0;

import android.text.TextUtils;
import java.util.Locale;

public abstract class u {
    public static int getLayoutDirectionFromLocale(Locale locale0) {
        return TextUtils.getLayoutDirectionFromLocale(locale0);
    }

    public static String htmlEncode(String s) {
        return TextUtils.htmlEncode(s);
    }
}

