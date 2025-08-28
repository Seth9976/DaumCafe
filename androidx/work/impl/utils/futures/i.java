package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.l1;

public final class i extends h {
    public static i create() {
        return new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public boolean set(Object object0) {
        if(object0 == null) {
            object0 = h.h;
        }
        if(h.g.i(this, null, object0)) {
            h.b(this);
            return true;
        }
        return false;
    }

    public boolean setException(Throwable throwable0) {
        throwable0.getClass();
        b b0 = new b(throwable0);
        if(h.g.i(this, null, b0)) {
            h.b(this);
            return true;
        }
        return false;
    }

    public boolean setFuture(l1 l10) {
        b b0;
        l10.getClass();
        Object object0 = this.b;
        if(object0 != null) {
        label_19:
            if(object0 instanceof a) {
                l10.cancel(((a)object0).a);
            }
        }
        else if(l10.isDone()) {
            Object object1 = h.e(l10);
            if(h.g.i(this, null, object1)) {
                h.b(this);
                return true;
            }
        }
        else {
            e e0 = new e(this, l10);
            if(h.g.i(this, null, e0)) {
                try {
                    l10.addListener(e0, DirectExecutor.INSTANCE);
                }
                catch(Throwable throwable0) {
                    try {
                        b0 = new b(throwable0);
                    }
                    catch(Throwable unused_ex) {
                        b0 = b.b;
                    }
                    h.g.i(this, e0, b0);
                }
                return true;
            }
            object0 = this.b;
            goto label_19;
        }
        return false;
    }
}

