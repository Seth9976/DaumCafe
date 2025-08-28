package com.kakao.adfit.n;

import U7.l;
import android.content.Context;
import android.net.Uri;
import com.kakao.adfit.a.g;
import com.kakao.adfit.f.f;
import kotlin.jvm.internal.A;

public final class m {
    private final Context a;

    public m(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
    }

    public final void a(String s, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(s1, "appUserId");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(l1, "onError");
        try {
            String s2 = Uri.parse("https://acid-api.ds.kakao.com/acid").buildUpon().appendPath("appKey").appendPath(s).appendQueryParameter("appUserId", s1).build().toString();
            A.checkNotNullExpressionValue(s2, "parse(baseUrl).buildUpon…              .toString()");
            com.kakao.adfit.n.l l2 = new com.kakao.adfit.n.l(s2, l0, l1);
            g.a(this.a).a(l2);
        }
        catch(Exception exception0) {
            f.a.a(exception0);
        }
    }
}

