package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.A;

public final class d0 {
    public static final d0 INSTANCE;
    public static final c0 a;
    public static final int b;
    public static final AtomicReference[] c;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
        d0.a = new c0(new byte[0], 0, 0, false, false);
        int v1 = Integer.highestOneBit(Runtime.getRuntime().availableProcessors() * 2 - 1);
        d0.b = v1;
        AtomicReference[] arr_atomicReference = new AtomicReference[v1];
        for(int v = 0; v < v1; ++v) {
            arr_atomicReference[v] = new AtomicReference();
        }
        d0.c = arr_atomicReference;
    }

    public static AtomicReference a() {
        return d0.c[((int)(Thread.currentThread().getId() & ((long)d0.b) - 1L))];
    }

    public final int getByteCount() {
        c0 c00 = (c0)d0.a().get();
        return c00 == null ? 0 : c00.limit;
    }

    public final int getMAX_SIZE() {
        return 0x10000;
    }

    public static final void recycle(c0 c00) {
        A.checkNotNullParameter(c00, "segment");
        if(c00.next != null || c00.prev != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(c00.shared) {
            return;
        }
        d0.INSTANCE.getClass();
        AtomicReference atomicReference0 = d0.a();
        c0 c01 = (c0)atomicReference0.getAndSet(d0.a);
        if(c01 == d0.a) {
            return;
        }
        int v = c01 == null ? 0 : c01.limit;
        if(v >= 0x10000) {
            atomicReference0.set(c01);
            return;
        }
        c00.next = c01;
        c00.pos = 0;
        c00.limit = v + 0x2000;
        atomicReference0.set(c00);
    }

    public static final c0 take() {
        d0.INSTANCE.getClass();
        AtomicReference atomicReference0 = d0.a();
        c0 c00 = (c0)atomicReference0.getAndSet(d0.a);
        if(c00 == d0.a) {
            return new c0();
        }
        if(c00 == null) {
            atomicReference0.set(null);
            return new c0();
        }
        atomicReference0.set(c00.next);
        c00.next = null;
        c00.limit = 0;
        return c00;
    }
}

