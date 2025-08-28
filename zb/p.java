package Zb;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;

public final class p implements a {
    public static final int $stable;
    public static final o Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        p.Companion = new o(null);
        Pattern pattern0 = Pattern.compile("https?://m\\d{1}.daumcdn.net/(thumb)/(.*?)/(\\w{22})\\?(cfile\\d{2,4})", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        p.PATTERN = pattern0;
    }

    public p(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = p.PATTERN.matcher(s);
        if(matcher0.find()) {
            if(l0.isOriginalOrImage()) {
                String s1 = matcher0.group(2);
                A.checkNotNullExpressionValue(s1, "group(...)");
                String s2 = N.replace$default(this.a, s1, "original", false, 4, null);
                String s3 = matcher0.group(1);
                A.checkNotNullExpressionValue(s3, "group(...)");
                String s4 = matcher0.group(4);
                A.checkNotNullExpressionValue(s4, "group(...)");
                return N.replace$default(N.replace$default(s2, s3, s4, false, 4, null), androidx.compose.ui.contentcapture.a.D("?", matcher0.group(4)), "", false, 4, null);
            }
            String s5 = matcher0.group(2);
            A.checkNotNullExpressionValue(s5, "group(...)");
            String s6 = N.replace$default(this.a, s5, "image", false, 4, null);
            String s7 = matcher0.group(1);
            A.checkNotNullExpressionValue(s7, "group(...)");
            String s8 = matcher0.group(4);
            A.checkNotNullExpressionValue(s8, "group(...)");
            String s9 = Uri.encode(N.replace$default(N.replace$default(s6, s7, s8, false, 4, null), androidx.compose.ui.contentcapture.a.D("?", matcher0.group(4)), "", false, 4, null));
            A.checkNotNullExpressionValue(s9, "encode(...)");
            return c.getThumbnailFarmUrl$default(c.INSTANCE, l0, s9, null, null, 12, null);
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        return A.areEqual(this.a, s);
    }

    @Override  // Zb.a
    public boolean isDaumImagePattern() {
        return true;
    }

    @Override  // Zb.a
    public boolean isOriginalImage() {
        Matcher matcher0 = p.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s = matcher0.group(2);
            A.checkNotNullExpressionValue(s, "group(...)");
            return l.Companion.isOriginalOrImage(s);
        }
        return false;
    }
}

