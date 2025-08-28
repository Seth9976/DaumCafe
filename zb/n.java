package Zb;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;

public final class n implements a {
    public static final int $stable;
    public static final m Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        n.Companion = new m(null);
        Pattern pattern0 = Pattern.compile("https?://m\\d{1}.daumcdn.net/(cfile\\d{2,4})/(.*?)/(\\w{22})", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        n.PATTERN = pattern0;
    }

    public n(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = n.PATTERN.matcher(s);
        if(matcher0.find()) {
            if(l0.isOriginalOrImage()) {
                String s1 = matcher0.group(2);
                A.checkNotNullExpressionValue(s1, "group(...)");
                return N.replace$default(this.a, s1, "original", false, 4, null);
            }
            String s2 = matcher0.group(2);
            A.checkNotNullExpressionValue(s2, "group(...)");
            String s3 = Uri.encode(N.replace$default(this.a, s2, "image", false, 4, null));
            A.checkNotNullExpressionValue(s3, "encode(...)");
            return c.getThumbnailFarmUrl$default(c.INSTANCE, l0, s3, null, null, 12, null);
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        Matcher matcher0 = n.PATTERN.matcher(this.a);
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
        Matcher matcher0 = n.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s = matcher0.group(2);
            A.checkNotNullExpressionValue(s, "group(...)");
            return l.Companion.isOriginalOrImage(s);
        }
        return false;
    }
}

