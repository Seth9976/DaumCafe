package androidx.compose.ui.text.font;

import U7.l;
import androidx.compose.runtime.a2;
import androidx.compose.ui.text.platform.s;
import androidx.compose.ui.text.platform.t;
import e0.b;
import java.util.List;
import kotlin.L;

public final class TypefaceRequestCache {
    public static final int $stable = 8;
    public final t a;
    public final b b;

    public TypefaceRequestCache() {
        super();
        this.a = s.createSynchronizedObject();
        this.b = new b(16);
    }

    public final p0 get$ui_text_release(m0 m00) {
        p0 p00;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            p00 = (p0)this.b.get(m00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return p00;
    }

    public final t getLock$ui_text_release() {
        return this.a;
    }

    public final int getSize$ui_text_release() {
        int v;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            v = this.b.size();
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return v;
    }

    public final void preWarmCache(List list0, l l0) {
        p0 p01;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            m0 m00 = (m0)list0.get(v1);
            t t0 = this.a;
            __monitor_enter(t0);
            try {
                p0 p00 = (p0)this.b.get(m00);
            }
            catch(Throwable throwable0) {
                __monitor_exit(t0);
                throw throwable0;
            }
            __monitor_exit(t0);
            if(p00 == null) {
                try {
                    p01 = (p0)l0.invoke(m00);
                }
                catch(Exception exception0) {
                    throw new IllegalStateException("Could not load font", exception0);
                }
                if(!(p01 instanceof n0)) {
                    t t1 = this.a;
                    __monitor_enter(t1);
                    try {
                        p0 p02 = (p0)this.b.put(m00, p01);
                    }
                    catch(Throwable throwable1) {
                        __monitor_exit(t1);
                        throw throwable1;
                    }
                    __monitor_exit(t1);
                }
            }
        }
    }

    public final a2 runCached(m0 m00, l l0) {
        a2 a21;
        a2 a20;
        t t0 = this.a;
        __monitor_enter(t0);
        try {
            a20 = (p0)this.b.get(m00);
            if(a20 != null) {
                if(!((p0)a20).getCacheable()) {
                    p0 p00 = (p0)this.b.remove(m00);
                    goto label_12;
                }
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(t0);
        return a20;
    label_12:
        __monitor_exit(t0);
        try {
            a21 = (p0)l0.invoke(new l(m00) {
                final m0 $typefaceRequest;

                {
                    TypefaceRequestCache.this = typefaceRequestCache0;
                    this.$typefaceRequest = m00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((p0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(p0 p00) {
                    t t0 = TypefaceRequestCache.this.getLock$ui_text_release();
                    TypefaceRequestCache typefaceRequestCache0 = TypefaceRequestCache.this;
                    m0 m00 = this.$typefaceRequest;
                    __monitor_enter(t0);
                    try {
                        if(p00.getCacheable()) {
                            typefaceRequestCache0.b.put(m00, p00);
                        }
                        else {
                            typefaceRequestCache0.b.remove(m00);
                        }
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(t0);
                        throw throwable0;
                    }
                    __monitor_exit(t0);
                }
            });
        }
        catch(Exception exception0) {
            throw new IllegalStateException("Could not load font", exception0);
        }
        t t1 = this.a;
        __monitor_enter(t1);
        try {
            if(this.b.get(m00) == null && ((p0)a21).getCacheable()) {
                this.b.put(m00, a21);
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(t1);
            throw throwable1;
        }
        __monitor_exit(t1);
        return a21;
    }
}

