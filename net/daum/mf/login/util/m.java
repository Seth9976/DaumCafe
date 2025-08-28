package net.daum.mf.login.util;

import android.net.Uri;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.mf.login.model.DaumLoginResult;
import net.daum.mf.login.model.DaumLoginSdkException;
import org.json.JSONObject;

public final class m {
    public m(s s0) {
        super();
    }

    public final n parse(Uri uri0) {
        Object object4;
        long v;
        Object object3;
        Object object2;
        Object object1;
        String s4;
        String s3;
        JSONObject jSONObject0;
        A.checkNotNullParameter(uri0, "uri");
        String s = uri0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        Object object0 = null;
        if(!N.startsWith(s, "daumloginglue://login?action=itgssologin", true) && !N.startsWith(s, "daumloginglue://login?action=itgssologinfail", true)) {
            return null;
        }
        try {
            String s1 = uri0.getQueryParameter("result");
            if(s1 == null) {
                s1 = "";
            }
            jSONObject0 = new JSONObject(s1);
            String s2 = jSONObject0.getString("result");
            A.checkNotNullExpressionValue(s2, "getString(...)");
            if(!T.contains$default(s2, "200", false, 2, null)) {
                throw new DaumLoginSdkException(null, null, null, 7, null);
            }
            s3 = jSONObject0.optString("userid");
            s4 = jSONObject0.optString("loginid");
        }
        catch(Throwable throwable0) {
            return new n(Result.constructor-impl(r.createFailure(throwable0)));
        }
        try {
            object1 = Result.constructor-impl(jSONObject0.getString("daumid"));
            goto label_20;
        }
        catch(Throwable throwable1) {
            try {
                object1 = Result.constructor-impl(r.createFailure(throwable1));
            label_20:
                if(Result.isFailure-impl(object1)) {
                    object1 = null;
                }
            }
            catch(Throwable throwable0) {
                return new n(Result.constructor-impl(r.createFailure(throwable0)));
            }
        }
        try {
            object2 = Result.constructor-impl(jSONObject0.getString("kakaoEmailId"));
            goto label_26;
        }
        catch(Throwable throwable2) {
            try {
                object2 = Result.constructor-impl(r.createFailure(throwable2));
            label_26:
                if(Result.isFailure-impl(object2)) {
                    object2 = null;
                }
            }
            catch(Throwable throwable0) {
                return new n(Result.constructor-impl(r.createFailure(throwable0)));
            }
        }
        try {
            String s5 = jSONObject0.optString("termOfLoginValidity");
            A.checkNotNullExpressionValue(s5, "optString(...)");
            object3 = Result.constructor-impl(Long.parseLong(s5));
            goto label_34;
        }
        catch(Throwable throwable3) {
            try {
                object3 = Result.constructor-impl(r.createFailure(throwable3));
            label_34:
                if(Result.isFailure-impl(object3)) {
                    object3 = 86400L;
                }
                v = ((Number)object3).longValue();
            }
            catch(Throwable throwable0) {
                return new n(Result.constructor-impl(r.createFailure(throwable0)));
            }
        }
        try {
            object4 = Result.constructor-impl(jSONObject0.getString("kakaoAccountId"));
            goto label_41;
        }
        catch(Throwable throwable4) {
            try {
                object4 = Result.constructor-impl(r.createFailure(throwable4));
            label_41:
                if(!Result.isFailure-impl(object4)) {
                    object0 = object4;
                }
                A.checkNotNull(s4);
                A.checkNotNull(s3);
                return new n(Result.constructor-impl(new DaumLoginResult(s4, s3, ((String)object1), ((String)object2), v, ((String)object0))));
            }
            catch(Throwable throwable0) {
                return new n(Result.constructor-impl(r.createFailure(throwable0)));
            }
        }
    }

    public final n parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }
}

