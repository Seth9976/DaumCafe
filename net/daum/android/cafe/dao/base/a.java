package net.daum.android.cafe.dao.base;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class a implements c {
    public static final int $stable;
    public static final a INSTANCE;
    public final e a;

    static {
        a.INSTANCE = new a();
        a.$stable = 8;
    }

    public a() {
        super();
        this.a = new e();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeBaseUrl(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return this.a.getCafeBaseUrl(articleMeta0);
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeHomeUrl() {
        return this.a.getCafeHomeUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeUrl() {
        return this.a.getCafeUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getDesktopSiteUrl(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return this.a.getDesktopSiteUrl(s, s1, s2);
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getOcafeUrl() {
        return this.a.getOcafeUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getTableBaseUrl() {
        return this.a.getTableBaseUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getUrlWithV1() {
        return this.a.getUrlWithV1();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getUrlWithVersion(String s) {
        A.checkNotNullParameter(s, "ver");
        return this.a.getUrlWithVersion(s);
    }
}

