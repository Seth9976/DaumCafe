package Zb;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.image.c;

public final class l implements a {
    public static final int $stable;
    public static final k Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        l.Companion = new k(null);
        Pattern pattern0 = Pattern.compile("https?://i\\d{1}\\.daumcdn\\.net/\\D+/(image)/(U\\d{2})/(\\w+)/(\\w{18})", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        l.PATTERN = pattern0;
    }

    public l(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(net.daum.android.cafe.image.l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = l.PATTERN.matcher(s);
        if(matcher0.find()) {
            if(l0.isOriginalOrImage()) {
                String s1 = matcher0.group(1);
                A.checkNotNullExpressionValue(s1, "group(...)");
                return N.replace$default(this.a, s1, "original", false, 4, null);
            }
            String s2 = Uri.encode(s);
            A.checkNotNullExpressionValue(s2, "encode(...)");
            return c.getThumbnailFarmUrl$default(c.INSTANCE, l0, s2, null, null, 12, null);
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        Matcher matcher0 = l.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s1 = matcher0.group(3);
            A.checkNotNullExpressionValue(s1, "group(...)");
            return T.contains$default(s, s1, false, 2, null);
        }
        return false;
    }

    @Override  // Zb.a
    public boolean isDaumImagePattern() {
        return true;
    }

    @Override  // Zb.a
    public boolean isOriginalImage() {
        return true;
    }
}

