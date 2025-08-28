package o1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public final class f {
    public final e a;
    public final LinkedHashMap b;
    public final LinkedHashSet c;
    public volatile boolean d;

    public f() {
        super();
        this.a = new e();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashSet();
    }

    public f(V v0) {
        A.checkNotNullParameter(v0, "viewModelScope");
        super();
        this.a = new e();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashSet();
        this.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", b.asCloseable(v0));
    }

    public f(V v0, AutoCloseable[] arr_autoCloseable) {
        A.checkNotNullParameter(v0, "viewModelScope");
        A.checkNotNullParameter(arr_autoCloseable, "closeables");
        super();
        this.a = new e();
        this.b = new LinkedHashMap();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        this.c = linkedHashSet0;
        this.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", b.asCloseable(v0));
        n0.addAll(linkedHashSet0, arr_autoCloseable);
    }

    public f(AutoCloseable[] arr_autoCloseable) {
        A.checkNotNullParameter(arr_autoCloseable, "closeables");
        super();
        this.a = new e();
        this.b = new LinkedHashMap();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        this.c = linkedHashSet0;
        n0.addAll(linkedHashSet0, arr_autoCloseable);
    }

    public static void a(AutoCloseable autoCloseable0) {
        if(autoCloseable0 != null) {
            try {
                autoCloseable0.close();
            }
            catch(Exception exception0) {
                throw new RuntimeException(exception0);
            }
        }
    }

    public static final void access$closeWithRuntimeException(f f0, AutoCloseable autoCloseable0) {
        f0.getClass();
        f.a(autoCloseable0);
    }

    public final void addCloseable(AutoCloseable autoCloseable0) {
        A.checkNotNullParameter(autoCloseable0, "closeable");
        if(this.d) {
            f.a(autoCloseable0);
            return;
        }
        e e0 = this.a;
        __monitor_enter(e0);
        try {
            this.c.add(autoCloseable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public final void addCloseable(String s, AutoCloseable autoCloseable0) {
        AutoCloseable autoCloseable1;
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(autoCloseable0, "closeable");
        if(this.d) {
            f.a(autoCloseable0);
            return;
        }
        e e0 = this.a;
        __monitor_enter(e0);
        try {
            autoCloseable1 = (AutoCloseable)this.b.put(s, autoCloseable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        f.a(autoCloseable1);
    }

    public final void clear() {
        if(this.d) {
            return;
        }
        this.d = true;
        e e0 = this.a;
        __monitor_enter(e0);
        try {
            for(Object object0: this.b.values()) {
                f.access$closeWithRuntimeException(this, ((AutoCloseable)object0));
            }
            for(Object object1: this.c) {
                f.access$closeWithRuntimeException(this, ((AutoCloseable)object1));
            }
            this.c.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public final AutoCloseable getCloseable(String s) {
        AutoCloseable autoCloseable0;
        A.checkNotNullParameter(s, "key");
        e e0 = this.a;
        __monitor_enter(e0);
        try {
            autoCloseable0 = (AutoCloseable)this.b.get(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        return autoCloseable0;
    }
}

