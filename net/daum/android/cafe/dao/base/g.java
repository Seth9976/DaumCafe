package net.daum.android.cafe.dao.base;

import android.net.Uri.Builder;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class g {
    public static final int $stable;
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String getCafeBaseUrl(String s, ArticleMeta articleMeta0) {
        A.checkNotNullParameter(s, "cafeHost");
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        Uri.Builder uri$Builder0 = Uri.parse(s).buildUpon();
        uri$Builder0.path("/mcafe/webview/v1");
        uri$Builder0.appendPath(articleMeta0.getGrpcode());
        uri$Builder0.appendPath(articleMeta0.getFldid());
        uri$Builder0.appendPath(articleMeta0.getDataid());
        HashMap hashMap0 = articleMeta0.baseUrlParams();
        A.checkNotNullExpressionValue(hashMap0, "baseUrlParams(...)");
        ArrayList arrayList0 = new ArrayList(hashMap0.size());
        for(Object object0: hashMap0.entrySet()) {
            arrayList0.add(uri$Builder0.appendQueryParameter(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue())));
        }
        String s1 = uri$Builder0.toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        return s1;
    }
}

