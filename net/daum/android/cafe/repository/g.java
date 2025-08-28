package net.daum.android.cafe.repository;

import Hb.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class g {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final A b;

    public g() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getTipOffApi();
    }

    public final void articleAvailable(String s, String s1, String s2, A7.g g0, A7.g g1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "grpcode");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "fldid");
        kotlin.jvm.internal.A.checkNotNullParameter(s2, "dataid");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "onSuccess");
        kotlin.jvm.internal.A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.articleAvailable(s, s1, s2);
        this.a.subscribe(n0, g0, g1);
    }

    public final void commentAvailable(String s, String s1, String s2, String s3, A7.g g0, A7.g g1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "grpcode");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "fldid");
        kotlin.jvm.internal.A.checkNotNullParameter(s2, "dataid");
        kotlin.jvm.internal.A.checkNotNullParameter(s3, "cmtdataid");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "onSuccess");
        kotlin.jvm.internal.A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.commentAvailable(s, s1, s2, s3);
        this.a.subscribe(n0, g0, g1);
    }

    public final int getRequestFailureResId(Throwable throwable0) {
        kotlin.jvm.internal.A.checkNotNullParameter(throwable0, "throwable");
        if(throwable0 instanceof NestedCafeException) {
            String s = ((NestedCafeException)throwable0).getInternalResultCode();
            if(s != null) {
                switch(s) {
                    case "33000": {
                        return Z0.tipoff_available_error_33000;
                    }
                    case "33001": {
                        return Z0.tipoff_available_error_33001;
                    }
                    case "33003": {
                        return Z0.tipoff_available_error_33003;
                    }
                    case "33004": {
                        return Z0.tipoff_available_error_33004;
                    }
                    case "33005": {
                        return Z0.tipoff_available_error_33005;
                    }
                    case "33006": {
                        return Z0.tipoff_available_error_33006;
                    }
                    case "33007": {
                        return Z0.tipoff_available_error_33007;
                    }
                    case "33008": {
                        return Z0.tipoff_available_error_33008;
                    }
                    case "33009": {
                        return Z0.tipoff_available_error_33008;
                    }
                    case "60005": {
                        return Z0.tipoff_available_error_60005;
                    }
                    case "60006": {
                        return Z0.tipoff_available_error_60006;
                    }
                    default: {
                        return Z0.tipoff_available_error_common;
                    }
                }
            }
            return Z0.tipoff_available_error_common;
        }
        return Z0.tipoff_available_error_common;
    }

    public final void unsubscribe() {
        this.a.unsubscribeAll();
    }
}

