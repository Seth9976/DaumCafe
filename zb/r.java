package Zb;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;

public final class r implements a {
    public static final int $stable;
    public static final q Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        r.Companion = new q(null);
        Pattern pattern0 = Pattern.compile("https?://cfile\\d{1,4}.uf.daum.net/(.*?)/(\\w{22})", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        r.PATTERN = pattern0;
    }

    public r(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = r.PATTERN.matcher(s);
        if(matcher0.find()) {
            if(l0.isOriginalOrImage()) {
                String s1 = matcher0.group(2);
                A.checkNotNull(s1);
                String s2 = s1.substring(0, s1.length() - 4);
                A.checkNotNullExpressionValue(s2, "substring(...)");
                return "https://t1.daumcdn.net/cfile/cafe/" + s2;
            }
            String s3 = matcher0.group(1);
            A.checkNotNullExpressionValue(s3, "group(...)");
            String s4 = Uri.encode(N.replace$default(this.a, s3, "image", false, 4, null));
            A.checkNotNullExpressionValue(s4, "encode(...)");
            return c.getThumbnailFarmUrl$default(c.INSTANCE, l0, s4, null, null, 12, null);
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        Matcher matcher0 = r.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s1 = matcher0.group(2);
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
        Matcher matcher0 = r.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s = matcher0.group(1);
            A.checkNotNullExpressionValue(s, "group(...)");
            return l.Companion.isOriginalOrImage(s);
        }
        return false;
    }
}

