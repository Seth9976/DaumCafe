package L5;

import Ab.r;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

public final class u {
    public final AtomicMarkableReference a;
    public final AtomicReference b;
    public final boolean c;
    public final v d;

    public u(v v0, boolean z) {
        this.d = v0;
        super();
        this.b = new AtomicReference(null);
        this.c = z;
        this.a = new AtomicMarkableReference(new e(0x40, (z ? 0x2000 : 0x400)), false);
    }

    public Map getKeys() {
        return ((e)this.a.getReference()).getKeys();
    }

    public boolean setKey(String s, String s1) {
        __monitor_enter(this);
        try {
            if(((e)this.a.getReference()).setKey(s, s1)) {
                e e0 = (e)this.a.getReference();
                this.a.set(e0, true);
                goto label_8;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        r r0 = new r(this, 3);
        AtomicReference atomicReference0 = this.b;
        do {
            if(atomicReference0.compareAndSet(null, r0)) {
                this.d.b.submit(r0);
                return true;
            }
        }
        while(atomicReference0.get() == null);
        return true;
    label_16:
        __monitor_exit(this);
        return false;
    }

    public void setKeys(Map map0) {
        __monitor_enter(this);
        try {
            ((e)this.a.getReference()).setKeys(map0);
            e e0 = (e)this.a.getReference();
            this.a.set(e0, true);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        r r0 = new r(this, 3);
        AtomicReference atomicReference0 = this.b;
        do {
            if(atomicReference0.compareAndSet(null, r0)) {
                this.d.b.submit(r0);
                return;
            }
        }
        while(atomicReference0.get() == null);
    }
}

