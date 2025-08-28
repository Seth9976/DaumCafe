package com.google.firebase.concurrent;

import F5.a;
import F5.b;
import F5.d;
import G5.c;
import G5.k;
import G5.r;
import G5.x;
import android.annotation.SuppressLint;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final r a;
    public static final r b;
    public static final r c;
    public static final r d;

    static {
        ExecutorsRegistrar.a = new r(new k(2));
        ExecutorsRegistrar.b = new r(new k(3));
        ExecutorsRegistrar.c = new r(new k(4));
        ExecutorsRegistrar.d = new r(new k(5));
    }

    public ExecutorsRegistrar() {
        super();
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(new c[]{c.builder(x.qualified(a.class, ScheduledExecutorService.class), new x[]{x.qualified(a.class, ExecutorService.class), x.qualified(a.class, Executor.class)}).factory(new T5.a(1)).build(), c.builder(x.qualified(b.class, ScheduledExecutorService.class), new x[]{x.qualified(b.class, ExecutorService.class), x.qualified(b.class, Executor.class)}).factory(new T5.a(2)).build(), c.builder(x.qualified(F5.c.class, ScheduledExecutorService.class), new x[]{x.qualified(F5.c.class, ExecutorService.class), x.qualified(F5.c.class, Executor.class)}).factory(new T5.a(3)).build(), c.builder(x.qualified(d.class, Executor.class)).factory(new T5.a(4)).build()});
    }
}

