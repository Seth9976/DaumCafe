package e4;

import com.google.android.exoplayer2.ParserException;
import j4.E;
import j4.Y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class k {
    public static final Pattern a;

    static {
        k.a = Pattern.compile("^NOTE([ \t].*)?$");
    }

    public static Matcher findNextCueHeader(E e0) {
        String s;
    alab1:
        while(true) {
            do {
                s = e0.readLine();
                if(s == null) {
                    break alab1;
                }
                if(!k.a.matcher(s).matches()) {
                    goto label_6;
                }
            label_3:
                String s1 = e0.readLine();
            }
            while(s1 == null || s1.isEmpty());
            goto label_3;
        label_6:
            Matcher matcher0 = i.CUE_HEADER_PATTERN.matcher(s);
            if(matcher0.matches()) {
                return matcher0;
            }
        }
        return null;
    }

    public static boolean isWebvttHeaderLine(E e0) {
        String s = e0.readLine();
        return s != null && s.startsWith("WEBVTT");
    }

    public static float parsePercentage(String s) {
        if(!s.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        return Float.parseFloat(s.substring(0, s.length() - 1)) / 100.0f;
    }

    public static long parseTimestampUs(String s) {
        String[] arr_s = Y.splitAtFirst(s, "\\.");
        String[] arr_s1 = Y.split(arr_s[0], ":");
        long v1 = 0L;
        for(int v = 0; v < arr_s1.length; ++v) {
            v1 = v1 * 60L + Long.parseLong(arr_s1[v]);
        }
        return (arr_s.length == 2 ? v1 * 1000L + Long.parseLong(arr_s[1]) : v1 * 1000L) * 1000L;
    }

    public static void validateWebvttHeaderLine(E e0) {
        int v = e0.getPosition();
        if(k.isWebvttHeaderLine(e0)) {
            return;
        }
        e0.setPosition(v);
        throw new ParserException("Expected WEBVTT. Got " + e0.readLine());
    }
}

