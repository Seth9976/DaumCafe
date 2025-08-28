package yc;

import android.content.Context;
import android.net.Uri;
import net.daum.android.cafe.model.CafeInitialData;
import net.daum.android.cafe.util.z;
import zc.b;
import zc.c;
import zc.e;
import zc.g;
import zc.h;
import zc.j;
import zc.k;
import zc.l;

public final class i extends f {
    public final l b;

    public i(Uri uri0) {
        super(uri0);
        this.b = i.getUrlPattern(uri0);
    }

    public static CafeInitialData checkDataAndFix(CafeInitialData cafeInitialData0) {
        if(i.hasReservedWordFldid(cafeInitialData0.getFldId())) {
            cafeInitialData0.clearFldAndArticle();
        }
        if(i.hasInvalidDataId(cafeInitialData0.getDataId())) {
            cafeInitialData0.clearArticle();
        }
        return cafeInitialData0;
    }

    public static String getPathUrl(Uri uri0) {
        return uri0.getScheme() + "://" + uri0.getHost() + uri0.getPath();
    }

    public static l getUrlPattern(Uri uri0) {
        if(uri0 != null) {
            String s = i.getPathUrl(uri0);
            if(i.isPopularScheme(uri0, s)) {
                return new k(uri0);
            }
            if(i.isCafeFavoriteArticleScheme(uri0, s)) {
                return new e(uri0);
            }
            if(i.isOpenSearchScheme(uri0, s)) {
                return new j(uri0);
            }
            if(i.isOldOpenSearchScheme(s)) {
                return new zc.i(uri0);
            }
            if(i.isArticleScheme(s)) {
                return new c(uri0);
            }
            if(g.PATTERN.matcher(s).matches()) {
                return new g(uri0);
            }
            if(zc.f.PATTERN.matcher(s).matches() || zc.f.MOBILE_SEARCH_LIST_PATTERN.matcher(s).matches()) {
                return new zc.f(uri0);
            }
            else if(b.PATTERN.matcher(s).find()) {
                return new b(uri0);
            }
        }
        return new h();
    }

    public static boolean hasInvalidDataId(String s) {
        try {
            if(z.isNotEmpty(s)) {
                Integer.parseInt(s);
            }
            return false;
        }
        catch(NumberFormatException unused_ex) {
            return true;
        }
    }

    // 去混淆评级： 中等(50)
    public static boolean hasReservedWordFldid(String s) {
        return z.isNotEmpty(s) && (s.equals("search") || s.equals("_image") || s.equals("_fav") || s.equals("_rec"));
    }

    public static boolean isArticleScheme(String s) {
        return c.PATTERN.matcher(s).matches();
    }

    // 去混淆评级： 低(20)
    public static boolean isCafeFavoriteArticleScheme(Uri uri0, String s) {
        return e.PATTERN.matcher(s).matches() && "cafefavoritearticle".equals(f.a(uri0, "svc"));
    }

    @Override  // yc.f
    public boolean isHandleableSchemeUrl() {
        return !(this.b instanceof h);
    }

    public static boolean isOldOpenSearchScheme(String s) {
        return zc.i.PATTERN.matcher(s).find();
    }

    public static boolean isOpenSearchScheme(Uri uri0, String s) {
        String s1 = f.a(uri0, "svc");
        String s2 = f.a(uri0, "sns");
        String s3 = f.a(uri0, "searchCtx");
        return j.PATTERN.matcher(s).matches() && (z.isNotEmpty(s1) && !"cafeapp".equals(s1) || "cafeapp".equals(s1) && z.isNotEmpty(s2) || "cafeapp".equals(s1) && z.isNotEmpty(s3));
    }

    // 去混淆评级： 低(20)
    public static boolean isPopularScheme(Uri uri0, String s) {
        return k.PATTERN.matcher(s).matches() && "popular".equals(f.a(uri0, "svc"));
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        this.b.startScheme(context0);
    }
}

