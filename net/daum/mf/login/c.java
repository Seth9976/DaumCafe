package net.daum.mf.login;

import kotlin.jvm.internal.A;
import net.daum.mf.login.api.DaumLoginWebApi;

public abstract class c {
    public static b a;
    public static DaumLoginWebApi b;

    public static final void access$setDaumLoginSdkConfig$p(b b0) {
        c.a = b0;
    }

    public static final void access$setDaumLoginWebApi$p(DaumLoginWebApi daumLoginWebApi0) {
        c.b = daumLoginWebApi0;
    }

    public static final b getDaumLoginSdkConfig() {
        b b0 = c.a;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("daumLoginSdkConfig");
        return null;
    }

    public static final DaumLoginWebApi getDaumLoginWebApi() {
        DaumLoginWebApi daumLoginWebApi0 = c.b;
        if(daumLoginWebApi0 != null) {
            return daumLoginWebApi0;
        }
        A.throwUninitializedPropertyAccessException("daumLoginWebApi");
        return null;
    }
}

