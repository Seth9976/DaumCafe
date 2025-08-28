package net.daum.android.cafe.dao.base;

import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class e implements c {
    public static final int $stable;

    public e() {
        super();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeBaseUrl(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        return g.INSTANCE.getCafeBaseUrl("https://api.m.cafe.daum.net", articleMeta0);
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeHomeUrl() {
        return CafeServerType.PRODUCTION.getHomeApiUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getCafeUrl() {
        return "https://api.m.cafe.daum.net/mcafe/api/";
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getDesktopSiteUrl(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        StringBuilder stringBuilder0 = new StringBuilder("https://cafe.daum.net/");
        z.z(stringBuilder0, s, "/", s1, "/");
        stringBuilder0.append(s2);
        return stringBuilder0.toString();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getOcafeUrl() {
        return TableServerType.PRODUCTION.getApiUrl();
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getTableBaseUrl() {
        return "https://table-api.cafe.daum.net";
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getUrlWithV1() {
        return this.getUrlWithVersion("v1");
    }

    @Override  // net.daum.android.cafe.dao.base.c
    public String getUrlWithVersion(String s) {
        A.checkNotNullParameter(s, "ver");
        return "https://api.m.cafe.daum.net/mcafe/api/" + s;
    }
}

