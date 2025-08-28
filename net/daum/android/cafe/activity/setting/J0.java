package net.daum.android.cafe.activity.setting;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.PushTestModel;
import net.daum.android.cafe.util.PushManager;

public final class j0 implements l {
    public final int b;
    public final l0 c;

    public j0(l0 l00, int v) {
        this.b = v;
        this.c = l00;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                String s = (String)object0;
                this.c.getClass();
                j0 j00 = new j0(this.c, 1);
                j0 j01 = new j0(this.c, 2);
                PushManager.INSTANCE.registerByFirebaseMessagingInstance(j00, j01);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((String)object0), "it");
                this.c.getClass();
                PushTestModel pushTestModel0 = new PushTestModel(LoginFacade.INSTANCE.getUserId(), net.daum.android.cafe.util.L.INSTANCE.getUUID());
                k0 k00 = new k0(this.c, 0);
                k0 k01 = new k0(this.c, 1);
                PushManager.INSTANCE.sendTestPush(pushTestModel0, k00, k01);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                m0 m00 = this.c.a;
                if(this.c.c < 3) {
                    m00.showRetry();
                }
                else {
                    m00.showRetryOverflow();
                }
                m00.finishProcess();
                return L.INSTANCE;
            }
        }
    }
}

