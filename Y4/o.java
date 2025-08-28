package y4;

import android.text.TextUtils;
import java.util.regex.Pattern;

public abstract class o {
    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    // 去混淆评级： 低(20)
    public static String emptyToNull(String s) {
        return TextUtils.isEmpty(s) ? null : s;
    }

    public static boolean isEmptyOrWhitespace(String s) {
        return s == null || s.trim().isEmpty();
    }
}

