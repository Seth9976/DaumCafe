package com.google.firebase.installations;

import A5.i;
import F5.a;
import F5.b;
import G5.c;
import G5.d;
import G5.p;
import G5.x;
import a6.e;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.j;
import d6.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import n6.h;

@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public FirebaseInstallationsRegistrar() {
        super();
    }

    public static f a(d d0) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0(d0);
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(f.class).name("fire-installations").add(p.required(i.class)).add(p.optionalProvider(a6.f.class)).add(p.required(x.qualified(a.class, ExecutorService.class))).add(p.required(x.qualified(b.class, Executor.class))).factory(new T5.a(5)).build(), e.create(), h.create("fire-installations", "17.2.0")});
    }

    private static f lambda$getComponents$0(d d0) {
        return new com.google.firebase.installations.a(((i)d0.get(i.class)), d0.getProvider(a6.f.class), ((ExecutorService)d0.get(x.qualified(a.class, ExecutorService.class))), j.newSequentialExecutor(((Executor)d0.get(x.qualified(b.class, Executor.class)))));
    }
}

