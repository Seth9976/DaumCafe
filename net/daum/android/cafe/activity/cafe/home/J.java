package net.daum.android.cafe.activity.cafe.home;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.CafeProfileInfo;
import net.daum.android.cafe.model.RequestResult;

public final class j implements l {
    public final int b;
    public final k c;

    public j(k k0, int v) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((CafeProfileInfo)object0), "cafeProfileInfo");
                k k1 = this.c;
                if(k1.a.isNotValidate()) {
                    return L.INSTANCE;
                }
                String s1 = ((CafeProfileInfo)object0).getRegcondDesc();
                A.checkNotNullExpressionValue(s1, "getRegcondDesc(...)");
                k1.a.setQualification(s1);
                k1.a.hideProgress();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                k k2 = this.c;
                if(k2.a.isNotValidate()) {
                    return L.INSTANCE;
                }
                k2.a.setQualification("");
                k2.a.setQualificationHide();
                k2.a.hideProgress();
                return L.INSTANCE;
            }
            case 2: {
                RequestResult requestResult0 = (RequestResult)object0;
                this.c.a.finishActivity();
                return L.INSTANCE;
            }
            case 3: {
                k k3 = this.c;
                if(k3.a.isNotValidate()) {
                    return L.INSTANCE;
                }
                if(((Exception)(((Throwable)object0))) != null) {
                    k3.a.showJoinException(((Exception)(((Throwable)object0))));
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                k k0 = this.c;
                if(k0.a.isNotValidate()) {
                    return L.INSTANCE;
                }
                boolean z = k0.c.isGuest();
                s s0 = k0.a;
                if(z) {
                    s0.showFavErrorToastBecauseNotMember();
                    return L.INSTANCE;
                }
                s0.showFavErrorToast();
                return L.INSTANCE;
            }
        }
    }
}

