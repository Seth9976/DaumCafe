package Zb;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.image.TenthHost;
import net.daum.android.cafe.image.TenthPhase;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;

public final class h implements a {
    public static final int $stable;
    public static final g Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        h.Companion = new g(null);
        Pattern pattern0 = Pattern.compile("https?:\\/\\/t1-?(?<phase>beta|sandbox)?\\.(?<host>daumcdn|kakaocdn)\\.net\\/(?<path>[a-zA-Z0-9ㄱ-ㅎ가-힣\\/_\\.\\-%]*)", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        h.PATTERN = pattern0;
    }

    public h(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = h.PATTERN.matcher(s);
        if(matcher0.find() && !l0.isOriginalOrImage()) {
            String s1 = matcher0.group("phase");
            TenthPhase tenthPhase0 = TenthPhase.Companion.get(s1);
            String s2 = matcher0.group("host");
            return c.makeThumbImage(s, l0, tenthPhase0, TenthHost.Companion.get(s2));
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        Matcher matcher0 = h.PATTERN.matcher(this.a);
        if(matcher0.find()) {
            String s1 = matcher0.group("path");
            if(s1 == null) {
                s1 = "";
            }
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

