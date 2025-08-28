package net.daum.mf.login.model;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.mf.login.util.c;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000BJ\u000F\u0010\u0005\u001A\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState;", "", "", "isRefreshNeeded$daum_login_sdk_release", "()Z", "isRefreshNeeded", "", "time", "J", "InProgress", "Init", "Result", "Lnet/daum/mf/login/model/DaumLoginState$InProgress;", "Lnet/daum/mf/login/model/DaumLoginState$Init;", "Lnet/daum/mf/login/model/DaumLoginState$Result;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class DaumLoginState {
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$InProgress;", "Lnet/daum/mf/login/model/DaumLoginState;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class InProgress extends DaumLoginState {
        public static final InProgress INSTANCE;

        static {
            InProgress.INSTANCE = new InProgress(null);  // 初始化器: Lnet/daum/mf/login/model/DaumLoginState;-><init>(Lkotlin/jvm/internal/s;)V
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Init;", "Lnet/daum/mf/login/model/DaumLoginState;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init extends DaumLoginState {
        public static final Init INSTANCE;

        static {
            Init.INSTANCE = new Init(null);  // 初始化器: Lnet/daum/mf/login/model/DaumLoginState;-><init>(Lkotlin/jvm/internal/s;)V
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Result;", "Lnet/daum/mf/login/model/DaumLoginState;", "Login", "Logout", "Lnet/daum/mf/login/model/DaumLoginState$Result$Login;", "Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Result extends DaumLoginState {
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Result$Login;", "Lnet/daum/mf/login/model/DaumLoginState$Result;", "account", "Lnet/daum/mf/login/model/DaumLoginAccount;", "(Lnet/daum/mf/login/model/DaumLoginAccount;)V", "getAccount", "()Lnet/daum/mf/login/model/DaumLoginAccount;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Login extends Result {
            private final DaumLoginAccount account;

            public Login(DaumLoginAccount daumLoginAccount0) {
                A.checkNotNullParameter(daumLoginAccount0, "account");
                super(null);
                this.account = daumLoginAccount0;
            }

            public final DaumLoginAccount component1() {
                return this.account;
            }

            public final Login copy(DaumLoginAccount daumLoginAccount0) {
                A.checkNotNullParameter(daumLoginAccount0, "account");
                return new Login(daumLoginAccount0);
            }

            public static Login copy$default(Login daumLoginState$Result$Login0, DaumLoginAccount daumLoginAccount0, int v, Object object0) {
                if((v & 1) != 0) {
                    daumLoginAccount0 = daumLoginState$Result$Login0.account;
                }
                return daumLoginState$Result$Login0.copy(daumLoginAccount0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                return object0 instanceof Login ? A.areEqual(this.account, ((Login)object0).account) : false;
            }

            public final DaumLoginAccount getAccount() {
                return this.account;
            }

            @Override
            public int hashCode() {
                return this.account.hashCode();
            }

            @Override
            public String toString() {
                return "Login(account=" + this.account + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;", "Lnet/daum/mf/login/model/DaumLoginState$Result;", "Completely", "Temporary", "Lnet/daum/mf/login/model/DaumLoginState$Result$Logout$Completely;", "Lnet/daum/mf/login/model/DaumLoginState$Result$Logout$Temporary;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static abstract class Logout extends Result {
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\bÀ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\u000B\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Result$Logout$Completely;", "Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
            public static final class Completely extends Logout {
                public static final Completely INSTANCE;

                static {
                    Completely.INSTANCE = new Completely(null);  // 初始化器: Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;-><init>(Lkotlin/jvm/internal/s;)V
                }

                // 去混淆评级： 低(20)
                @Override
                public boolean equals(Object object0) {
                    return this == object0 ? true : object0 instanceof Completely;
                }

                @Override
                public int hashCode() {
                    return -2054861229;
                }

                @Override
                public String toString() {
                    return "Completely";
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\bÀ\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\u000B\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState$Result$Logout$Temporary;", "Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
            public static final class Temporary extends Logout {
                public static final Temporary INSTANCE;

                static {
                    Temporary.INSTANCE = new Temporary(null);  // 初始化器: Lnet/daum/mf/login/model/DaumLoginState$Result$Logout;-><init>(Lkotlin/jvm/internal/s;)V
                }

                // 去混淆评级： 低(20)
                @Override
                public boolean equals(Object object0) {
                    return this == object0 ? true : object0 instanceof Temporary;
                }

                @Override
                public int hashCode() {
                    return 0xC5FC16E4;
                }

                @Override
                public String toString() {
                    return "Temporary";
                }
            }

            public Logout(s s0) {
                super(null);
            }
        }

        public Result(s s0) {
            super(null);
        }
    }

    private final long time;

    public DaumLoginState(s s0) {
        super();
        this.time = SystemClock.elapsedRealtime();
    }

    public final boolean isRefreshNeeded$daum_login_sdk_release() {
        if(!(this instanceof Login)) {
            return false;
        }
        if(!c.INSTANCE.hasDaumLoginCookie()) {
            return true;
        }
        long v = ((Login)this).getAccount().getTermOfLoginValidity$daum_login_sdk_release();
        return SystemClock.elapsedRealtime() - this.time > (v * 1000L <= 3600000L ? 82800000L : v * 1000L - 3600000L);
    }
}

