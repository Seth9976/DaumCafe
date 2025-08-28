package com.kakao.keditor;

import U7.a;
import U7.l;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A%\u0010\u0005\u001A\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll/w;", "Lkotlin/Function1;", "Lcom/kakao/keditor/KeditorBuilder;", "Lkotlin/L;", "init", "keditor", "(Ll/w;LU7/l;)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorBuilderKt {
    public static final void keditor(w w0, l l0) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(l0, "init");
        KeditorBuilder keditorBuilder0 = new KeditorBuilder();
        l0.invoke(keditorBuilder0);
        keditorBuilder0.context(new a(w0) {
            final w $this_keditor;

            {
                this.$this_keditor = w0;
                super(0);
            }

            public final Context invoke() {
                return this.$this_keditor;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }).build();
    }
}

