package androidx.concurrent.futures;

import com.google.common.util.concurrent.l1;

public final class n extends h {
    public static n create() {
        return new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.concurrent.futures.h
    public boolean set(Object object0) {
        return super.set(object0);
    }

    @Override  // androidx.concurrent.futures.h
    public boolean setException(Throwable throwable0) {
        return super.setException(throwable0);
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
            Object object1 = h.f(l10);
            if(h.g.c(this, null, object1)) {
                h.c(this);
                return true;
            }
        }
        else {
            e e0 = new e(this, l10);
            if(h.g.c(this, null, e0)) {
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
                    h.g.c(this, e0, b0);
                }
                return true;
            }
            object0 = this.b;
            goto label_19;
        }
        return false;
    }
}

