package net.daum.android.cafe.favorite;

import A7.g;
import Eb.a;
import android.widget.Toast;
import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.z;

public final class m implements g {
    public final int b;
    public final n c;

    public m(n n0, int v) {
        this.b = v;
        this.c = n0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                n n1 = this.c;
                n1.a(((RequestResult)object0));
                if(((RequestResult)object0).isResultOk()) {
                    a a1 = n1.c;
                    if(a1 != null) {
                        a1.onSuccess(((RequestResult)object0));
                    }
                }
                return;
            }
            case 1: {
                Toast.makeText(this.c.a, Z0.FavoriteActionTemplateForCafe_toast_failed, 0).show();
                a a2 = this.c.c;
                if(a2 != null) {
                    a2.onFailed(((Exception)(((Throwable)object0))));
                }
                return;
            }
            case 2: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                n n2 = this.c;
                n2.a(((RequestResult)object0));
                if(((RequestResult)object0).isResultOk()) {
                    a a3 = n2.c;
                    if(a3 != null) {
                        a3.onSuccess(((RequestResult)object0));
                    }
                }
                return;
            }
            default: {
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Throwable)object0));
                A.checkNotNullExpressionValue(exceptionCode0, "getExceptionCode(...)");
                n n0 = this.c;
                if(ExceptionCode.MCAFE_CAFE_RESTRICT == exceptionCode0 || ExceptionCode.MCAFE_CAFE_ADMIN_DEL == exceptionCode0 || ExceptionCode.MCAFE_CAFE_PERMANENT_BLIND == exceptionCode0 || ExceptionCode.MCAFE_CAFE_IMSI_R3 == exceptionCode0) {
                    Toast.makeText(n0.a, Z0.MyCafe_toast_blind_cafe, 0).show();
                }
                else if(!(((Throwable)object0) instanceof NestedCafeException)) {
                    Toast.makeText(n0.a, Z0.FavoriteActionTemplateForCafe_toast_failed, 0).show();
                }
                else if(A.areEqual(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode(), "20005")) {
                    Toast.makeText(n0.a, Z0.MyCafe_toast_banned, 0).show();
                }
                else if(A.areEqual(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode(), "30002")) {
                    Toast.makeText(n0.a, Z0.MyCafe_toast_reach_limited, 0).show();
                }
                else if(ExceptionCode.MCAFE_NOTICE_URGENCY == exceptionCode0 || ExceptionCode.MCAFE_NOTICE_URGENCY_TITLE == exceptionCode0 || ExceptionCode.MCAFE_NOTICE_UPGRADE == exceptionCode0) {
                    String s = z.makeStartEndTimeToast(n0.a, ((NestedCafeException)(((Throwable)object0))));
                    Toast.makeText(n0.a, s, 0).show();
                }
                else if(ExceptionCode.MCAFE_LONG_TIME_NO_VISIT == exceptionCode0) {
                    J j0 = n0.d;
                    if(j0 != null) {
                        j0.startActivityForResult(LockScreenActivity.Companion.getRestIntentFavorite(n0.a, n0.b.getGrpCode(), 0x64000000, n0.b), RequestCode.UNLOCK_REST_USER.getCode());
                    }
                }
                else {
                    Toast.makeText(n0.a, Z0.FavoriteActionTemplateForCafe_toast_failed, 0).show();
                }
                a a0 = n0.c;
                if(a0 != null) {
                    a0.onFailed(((Exception)(((Throwable)object0))));
                }
            }
        }
    }
}

