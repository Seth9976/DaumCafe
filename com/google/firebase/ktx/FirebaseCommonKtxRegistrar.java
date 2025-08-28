package com.google.firebase.ktx;

import F5.a;
import G5.c;
import G5.p;
import G5.x;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import j6.b;
import j6.d;
import j6.e;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;

@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LG5/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
@f
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    public FirebaseCommonKtxRegistrar() {
        super();
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        c c0 = c.builder(x.qualified(a.class, L.class)).add(p.required(x.qualified(a.class, Executor.class))).factory(b.INSTANCE).build();
        A.checkNotNullExpressionValue(c0, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        c c1 = c.builder(x.qualified(F5.c.class, L.class)).add(p.required(x.qualified(F5.c.class, Executor.class))).factory(j6.c.INSTANCE).build();
        A.checkNotNullExpressionValue(c1, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        c c2 = c.builder(x.qualified(F5.b.class, L.class)).add(p.required(x.qualified(F5.b.class, Executor.class))).factory(d.INSTANCE).build();
        A.checkNotNullExpressionValue(c2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        c c3 = c.builder(x.qualified(F5.d.class, L.class)).add(p.required(x.qualified(F5.d.class, Executor.class))).factory(e.INSTANCE).build();
        A.checkNotNullExpressionValue(c3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return h0.listOf(new c[]{c0, c1, c2, c3});
    }
}

