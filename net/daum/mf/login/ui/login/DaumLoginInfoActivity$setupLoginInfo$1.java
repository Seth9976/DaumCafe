package net.daum.mf.login.ui.login;

import U7.a;
import Yd.c;
import Yd.d;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.mf.login.f;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInfoActivity.setupLoginInfo.1 extends Lambda implements a {
    public DaumLoginInfoActivity.setupLoginInfo.1(DaumLoginInfoActivity daumLoginInfoActivity0) {
        DaumLoginInfoActivity.this = daumLoginInfoActivity0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        Yd.a a0 = new Yd.a(null, new d(f.daum_login_sdk_logout_message, null, 2, null), null, new a() {
            {
                DaumLoginInfoActivity.this = daumLoginInfoActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                DaumLoginInfoActivity.access$getViewModel(DaumLoginInfoActivity.this).performLogout();
            }
        }, new d(0x1040000, null, 2, null), net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2.INSTANCE, null, null, null, 453, null);
        c.showAlert(DaumLoginInfoActivity.this, a0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2 extends Lambda implements a {
            public static final net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2 INSTANCE;

            static {
                net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2.INSTANCE = new net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2();
            }

            public net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo.1.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }
}

