package com.kakao.digitalitem.image.lib;

import java.lang.ref.WeakReference;

public final class c implements e {
    public final g a;
    public final WeakReference b;
    public final A c;
    public final int d;
    public final b e;
    public final boolean f;

    public c(g g0, WeakReference weakReference0, A a0, int v, b b0, boolean z) {
        super();
        this.a = g0;
        this.b = weakReference0;
        this.c = a0;
        this.d = v;
        this.e = b0;
        this.f = z;
    }

    @Override  // com.kakao.digitalitem.image.lib.e
    public final void onDecoded(a a0) {
        g g0 = this.a;
        g0.getClass();
        Object object0 = this.b.get();
        if(((b)object0) != null) {
            A a1 = this.c;
            int v = this.d;
            b b0 = this.e;
            if(((b)object0).isSetImageNeedToRunOnMainThread()) {
                d d0 = new d(g0, ((b)object0), a1, v, b0, a0, this.f);
                g0.c.post(d0);
                return;
            }
            Object object1 = ((b)object0).getAsyncTaskTagObject();
            if(object1 instanceof String) {
                B b1 = g0.d;
                if(a1.getFilePath().equals(object1)) {
                    b0.setAnimatedImage(a0);
                    if(b1 != null) {
                        b1.remove(v);
                    }
                }
                else if(b1 != null) {
                    b1.remove(v);
                }
            }
        }
    }
}

