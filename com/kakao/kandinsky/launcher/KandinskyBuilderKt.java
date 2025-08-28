package com.kakao.kandinsky.launcher;

import U7.l;
import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A%\u0010\u0005\u001A\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/app/Application;", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/launcher/KandinskyBuilder;", "Lkotlin/L;", "init", "kandinsky", "(Landroid/app/Application;LU7/l;)V", "kandinsky_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KandinskyBuilderKt {
    public static final void kandinsky(Application application0, l l0) {
        A.checkNotNullParameter(application0, "<this>");
        A.checkNotNullParameter(l0, "init");
        KandinskyBuilder kandinskyBuilder0 = new KandinskyBuilder();
        l0.invoke(kandinskyBuilder0);
        kandinskyBuilder0.build(application0);
    }
}

