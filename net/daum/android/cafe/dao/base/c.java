package net.daum.android.cafe.dao.base;

import net.daum.android.cafe.model.article.ArticleMeta;

public interface c {
    String getCafeBaseUrl(ArticleMeta arg1);

    String getCafeHomeUrl();

    String getCafeUrl();

    String getDesktopSiteUrl(String arg1, String arg2, String arg3);

    String getOcafeUrl();

    String getTableBaseUrl();

    String getUrlWithV1();

    String getUrlWithVersion(String arg1);
}

