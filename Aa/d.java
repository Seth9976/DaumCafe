package aa;

import A7.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.create.CreateResult;
import net.daum.android.cafe.model.create.CreatorCheckResult;

public final class d implements g {
    public final int b;
    public final e c;

    public d(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((CreateResult)object0), "createResult");
                boolean z = ((CreateResult)object0).isResultOk();
                e e0 = this.c;
                if(z) {
                    ((w)e0.a).showCreateResult(((CreateResult)object0));
                    return;
                }
                ((w)e0.a).toast(((CreateResult)object0).getResultMessage());
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                w w0 = (w)this.c.a;
                w0.hideProgress();
                if(((Exception)(((Throwable)object0))) instanceof NestedCafeException) {
                    String s = ((NestedCafeException)(((Exception)(((Throwable)object0))))).getNestException().getResultCode();
                    String s1 = ((NestedCafeException)(((Exception)(((Throwable)object0))))).getNestException().getResultMessage();
                    if(!A.areEqual("10010", s) && !A.areEqual("10006", s)) {
                        if(s != null) {
                            switch(s) {
                                case "10002": {
                                    A.checkNotNull(s1);
                                    w0.onCafeAddressApiError(s1);
                                    return;
                                }
                                case "10005": 
                                case "10009": 
                                case "10012": 
                                case "10026": {
                                    A.checkNotNull(s1);
                                    w0.onCafeNameApiError(s1);
                                    return;
                                }
                                case "20022": {
                                    w0.unverifiedUser();
                                    return;
                                }
                                case "20065": {
                                    w0.showDialogEmailAccountUser();
                                    return;
                                }
                            }
                        }
                        w0.toast(((Exception)(((Throwable)object0))).getMessage());
                        return;
                    }
                    w0.focusCafeNameEdit();
                    w0.showCafeNameSuggestBanned();
                    return;
                }
                w0.toast(((Exception)(((Throwable)object0))).getMessage());
                return;
            }
            case 2: {
                A.checkNotNullParameter(((CreatorCheckResult)object0), "creatorCheckResult");
                boolean z1 = ((CreatorCheckResult)object0).getUserProvision().isAgreed();
                ((w)this.c.a).showProvisionConfirm(!z1);
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                ((w)this.c.a).finish();
            }
        }
    }
}

