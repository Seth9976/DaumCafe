package net.daum.android.cafe.favorite;

import Eb.a;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.repository.b;
import net.daum.android.cafe.util.x0;

public final class q {
    public static final int $stable = 8;
    public final Context a;
    public final d b;
    public final a c;
    public final k d;
    public final b e;

    public q(Context context0, d d0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(d0, "info");
        A.checkNotNullParameter(a0, "callback");
        super();
        this.a = context0;
        this.b = d0;
        this.c = a0;
        this.d = new k(d0);
        this.e = new b();
    }

    public final void a(Throwable throwable0, a a0) {
        if(throwable0 instanceof NestedCafeException) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ACCESS == exceptionCode0) {
                a0.onFailed(((Exception)throwable0));
                return;
            }
            boolean z = A.areEqual(((NestedCafeException)throwable0).getInternalResultCode(), "20020");
            Context context0 = this.a;
            if(z) {
                x0.showToast(context0, Z0.FavoriteActionTemplateForFriend_toast_failed_exit);
                return;
            }
            if(A.areEqual(((NestedCafeException)throwable0).getInternalResultCode(), "20016")) {
                x0.showToast(context0, Z0.FavoriteActionTemplateForFriend_confirm_target_follow_off);
                return;
            }
            if(A.areEqual(((NestedCafeException)throwable0).getInternalResultCode(), "20067")) {
                x0.showToast(context0, Z0.error_code_20067);
                return;
            }
            this.b();
            return;
        }
        this.b();
    }

    public final void b() {
        int v;
        d d0 = this.b;
        if(p.$EnumSwitchMapping$1[d0.getToggleType().ordinal()] != 1) {
            v = Z0.FavoriteAction_toast_failed;
        }
        else if(d0.getBeforeState().isSubscribed()) {
            v = Z0.FavoriteAction_toast_failed_listen_to_follow;
        }
        else {
            v = Z0.FavoriteAction_toast_failed_follow_to_listen;
        }
        x0.showToast(this.a, v);
    }

    public final void c(RequestResult requestResult0) {
        int v;
        boolean z = requestResult0.isResultOk();
        Context context0 = this.a;
        if(z) {
            switch(p.$EnumSwitchMapping$0[FavoriteActionResultMessageType.Companion.from(this.b).ordinal()]) {
                case 1: {
                    v = Z0.FavoriteActionTemplateForFriend_toast_not_follow_to_follow;
                    break;
                }
                case 2: {
                    v = Z0.FavoriteActionTemplateForFriend_toast_follow_to_not_follow;
                    break;
                }
                case 3: {
                    v = Z0.FavoriteActionTemplateForFriend_toast_follow_to_listen;
                    break;
                }
                case 4: {
                    v = Z0.FavoriteAction_toast_listen_to_follow;
                    break;
                }
                default: {
                    v = Z0.empty;
                }
            }
            x0.showToast(context0, v);
            return;
        }
        if(requestResult0.getResultCode() == 20016) {
            x0.showToast(context0, Z0.FavoriteActionTemplateForFriend_confirm_target_follow_off);
            return;
        }
        this.b();
    }

    public final void execute() {
        boolean z = LoginFacade.INSTANCE.isLoggedIn();
        Context context0 = this.a;
        if(z) {
            s s0 = new s(this, 1);
            this.d.checkThenAction(context0, s0);
            return;
        }
        x0.showToast(context0, Z0.FavoriteActionTemplateForFriend_toast_failed_not_member);
    }
}

