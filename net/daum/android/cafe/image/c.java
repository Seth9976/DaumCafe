package net.daum.android.cafe.image;

import android.net.Uri;
import androidx.compose.animation.j0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final String convertImageSize(String s, l l0) {
        A.checkNotNullParameter(l0, "option");
        if(s == null) {
            return null;
        }
        c.INSTANCE.getClass();
        return new a(s).create().convertImageSize(l0);
    }

    public static final String getImageHashName(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        int v = T.lastIndexOf$default(s, "/", 0, false, 6, null);
        if(s.length() != 0 && v > -1) {
            s = s.substring(v + 1);
            A.checkNotNullExpressionValue(s, "substring(...)");
        }
        return s;
    }

    public static final String getOrgImagePath(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        return new a(s).create().convertImageSize(i.INSTANCE);
    }

    public final String getThumbnailFarmUrl(l l0, String s, TenthPhase tenthPhase0, TenthHost tenthHost0) {
        A.checkNotNullParameter(l0, "option");
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(tenthPhase0, "phase");
        A.checkNotNullParameter(tenthHost0, "host");
        return j0.n(4, "https://img1%3$s.%4$s.net/thumb/%1$s/?fname=%2$s", "format(...)", new Object[]{l0, s, tenthPhase0.getKey(), tenthHost0.getKey()});
    }

    public static String getThumbnailFarmUrl$default(c c0, l l0, String s, TenthPhase tenthPhase0, TenthHost tenthHost0, int v, Object object0) {
        if((v & 4) != 0) {
            tenthPhase0 = TenthPhase.Production;
        }
        if((v & 8) != 0) {
            tenthHost0 = TenthHost.DaumCDN;
        }
        return c0.getThumbnailFarmUrl(l0, s, tenthPhase0, tenthHost0);
    }

    public static final boolean hasImageUrl(String s, String s1) {
        A.checkNotNullParameter(s, "downImg");
        A.checkNotNullParameter(s1, "currUrl");
        c.INSTANCE.getClass();
        return new a(s).create().hasImageUrl(s1);
    }

    public static final boolean isDaumImagePattern(String s) {
        A.checkNotNullParameter(s, "str");
        c.INSTANCE.getClass();
        return new a(s).create().isDaumImagePattern();
    }

    public static final String loadExtImageList(String s, l l0) {
        String s2;
        A.checkNotNullParameter(l0, "option");
        try {
            String s1 = URLEncoder.encode(s, "euc-kr");
            A.checkNotNullExpressionValue(s1, "encode(...)");
            s2 = "https://t1.daumcdn.net/thumb/" + l0 + "/?fname=" + N.replace$default(N.replace$default(N.replace$default(s1, "+", "%20", false, 4, null), "*", "%2A", false, 4, null), "%7E", "~", false, 4, null);
        }
        catch(UnsupportedEncodingException unused_ex) {
        }
        return s2 == null ? s : s2;
    }

    public static final String makeThumbImage(String s, l l0) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(l0, "option");
        return c.makeThumbImage$default(s, l0, null, null, 12, null);
    }

    public static final String makeThumbImage(String s, l l0, TenthPhase tenthPhase0) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(l0, "option");
        A.checkNotNullParameter(tenthPhase0, "phase");
        return c.makeThumbImage$default(s, l0, tenthPhase0, null, 8, null);
    }

    public static final String makeThumbImage(String s, l l0, TenthPhase tenthPhase0, TenthHost tenthHost0) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(l0, "option");
        A.checkNotNullParameter(tenthPhase0, "phase");
        A.checkNotNullParameter(tenthHost0, "host");
        if(s.length() != 0) {
            if(l0 instanceof k) {
                String s1 = ((k)l0).getScode();
                return s1 == null || s1.length() <= 0 ? j0.n(4, "https://img1%3$s.%4$s.net/thumb/%1$s/?fname=%2$s", "format(...)", new Object[]{l0, Uri.encode(s), tenthPhase0.getKey(), tenthHost0.getKey()}) : j0.n(5, "https://img1%3$s.%4$s.net/thumb/%1$s/?fname=%2$s&scode=%5$s", "format(...)", new Object[]{l0, Uri.encode(s), tenthPhase0.getKey(), tenthHost0.getKey(), ((k)l0).getScode()});
            }
            String s2 = Uri.encode(s);
            A.checkNotNullExpressionValue(s2, "encode(...)");
            return c.INSTANCE.getThumbnailFarmUrl(l0, s2, tenthPhase0, tenthHost0);
        }
        return s;
    }

    public static String makeThumbImage$default(String s, l l0, TenthPhase tenthPhase0, TenthHost tenthHost0, int v, Object object0) {
        if((v & 4) != 0) {
            tenthPhase0 = TenthPhase.Production;
        }
        if((v & 8) != 0) {
            tenthHost0 = TenthHost.DaumCDN;
        }
        return c.makeThumbImage(s, l0, tenthPhase0, tenthHost0);
    }

    public final String requireConvertImageSize(String s, l l0) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(l0, "option");
        return new a(s).create().convertImageSize(l0);
    }
}

