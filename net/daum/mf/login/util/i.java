package net.daum.mf.login.util;

import android.net.Uri;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

public final class i {
    public i(s s0) {
        super();
    }

    public final j parse(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        String s = uri0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return N.startsWith(s, "daumloginglue://error", true) ? new j(uri0.getQueryParameter("message")) : null;
    }

    public final j parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }
}

