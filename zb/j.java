package Zb;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.image.l;

public final class j implements a {
    public static final int $stable;
    public static final i Companion;
    public static final Pattern PATTERN;
    public final String a;

    static {
        j.Companion = new i(null);
        Pattern pattern0 = Pattern.compile("https?://(?:t1|img1).daumcdn.net/thumb/(.*?)/\\?fname=([^\"\']*)", 2);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        j.PATTERN = pattern0;
    }

    public j(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        super();
        this.a = s;
    }

    @Override  // Zb.a
    public String convertImageSize(l l0) {
        A.checkNotNullParameter(l0, "option");
        String s = this.a;
        Matcher matcher0 = j.PATTERN.matcher(s);
        if(matcher0.find()) {
            if(l0.isOriginalOrImage()) {
                s = Uri.parse(s).getQueryParameter("fname");
                A.checkNotNull(s);
                return s;
            }
            String s1 = matcher0.group(1);
            A.checkNotNullExpressionValue(s1, "group(...)");
            return N.replace$default(this.a, s1, l0.toString(), false, 4, null);
        }
        return s;
    }

    @Override  // Zb.a
    public boolean hasImageUrl(String s) {
        A.checkNotNullParameter(s, "findUrl");
        Matcher matcher0 = j.PATTERN.matcher(this.a);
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
        return false;
    }
}

