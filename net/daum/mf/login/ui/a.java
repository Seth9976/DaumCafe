package net.daum.mf.login.ui;

import android.content.Context;
import android.util.TypedValue;
import e5.b;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import l.s;

public abstract class a {
    public static final s DaumLoginAlertDialogBuilder(Context context0) {
        Object object0;
        A.checkNotNullParameter(context0, "context");
        try {
            object0 = Result.constructor-impl(Boolean.valueOf(a.resolveBoolean(context0, Ud.a.isMaterialTheme, false)));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = Boolean.FALSE;
        }
        return ((Boolean)object0).booleanValue() ? new b(context0) : new s(context0);
    }

    public static final boolean resolveBoolean(Context context0, int v, boolean z) {
        A.checkNotNullParameter(context0, "context");
        TypedValue typedValue0 = new TypedValue();
        if(!context0.getTheme().resolveAttribute(v, typedValue0, true)) {
            return z;
        }
        return typedValue0.type == 18 ? typedValue0.data != 0 : z;
    }
}

