package net.daum.mf.login.util;

import android.net.Uri;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.T;
import org.json.JSONObject;

public final class k {
    public k(s s0) {
        super();
    }

    public final l parse(Uri uri0) {
        Object object1;
        A.checkNotNullParameter(uri0, "uri");
        String s = uri0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        Object object0 = null;
        if(N.startsWith(s, "daumloginglue://login?action=updatelogininfo", true)) {
            try {
                String s1 = uri0.getQueryParameter("result");
                object1 = s1 == null ? null : new JSONObject(s1).getString("daumid");
            }
            catch(Throwable throwable0) {
                object1 = Result.constructor-impl(r.createFailure(throwable0));
            }
            if(!Result.isFailure-impl(object1)) {
                object0 = object1;
            }
            String s2 = (String)object0;
            if(s2 == null) {
                s2 = "";
            }
            return new l(s2);
        }
        return null;
    }

    public final l parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }
}

