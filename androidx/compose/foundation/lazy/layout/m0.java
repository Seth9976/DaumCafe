package androidx.compose.foundation.lazy.layout;

import U7.p;
import android.os.Trace;
import androidx.compose.ui.layout.Y0;
import com.google.common.base.z;
import g0.c;
import java.util.List;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class m0 implements b0, p0 {
    public final int a;
    public final long b;
    public final o0 c;
    public Y0 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public l0 h;
    public boolean i;
    public final n0 j;

    public m0(n0 n00, int v, long v1, o0 o00, s s0) {
        super();
        this.j = n00;
        this.a = v;
        this.b = v1;
        this.c = o00;
    }

    public final boolean a() {
        if(!this.f) {
            int v = ((J)n0.access$getItemContentFactory$p(this.j).getItemProvider().invoke()).getItemCount();
            return this.a >= 0 && this.a < v;
        }
        return false;
    }

    public static final boolean access$isCanceled$p(m0 m00) {
        return m00.f;
    }

    public final void b() {
        if(!this.a()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if(this.d != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        J j0 = (J)n0.access$getItemContentFactory$p(this.j).getItemProvider().invoke();
        Object object0 = j0.getKey(this.a);
        p p0 = n0.access$getItemContentFactory$p(this.j).getContent(this.a, object0, j0.getContentType(this.a));
        this.d = n0.access$getSubcomposeLayoutState$p(this.j).precompose(object0, p0);
    }

    public final void c(long v) {
        if(this.f) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if(this.e) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.e = true;
        Y0 y00 = this.d;
        if(y00 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int v1 = y00.getPlaceablesCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            y00.premeasure-0kLqBqw(v2, v);
        }
    }

    @Override  // androidx.compose.foundation.lazy.layout.b0
    public void cancel() {
        if(!this.f) {
            this.f = true;
            Y0 y00 = this.d;
            if(y00 != null) {
                y00.dispose();
            }
            this.d = null;
        }
    }

    public final l0 d() {
        Y0 y00 = this.d;
        if(y00 == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
        }
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        y00.traverseDescendants("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new PrefetchHandleProvider.HandleAndRequestImpl.resolveNestedPrefetchStates.1(ref$ObjectRef0));
        List list0 = (List)ref$ObjectRef0.element;
        return list0 == null ? null : new l0(this, list0);
    }

    @Override  // androidx.compose.foundation.lazy.layout.p0
    public boolean execute(q0 q00) {
        if(!this.a()) {
            return false;
        }
        Object object0 = ((J)n0.access$getItemContentFactory$p(this.j).getItemProvider().invoke()).getContentType(this.a);
        o0 o00 = this.c;
        if(this.d == null) {
            long v = object0 == null || !o00.getAverageCompositionTimeNanosByContentType().contains(object0) ? o00.getAverageCompositionTimeNanos() : o00.getAverageCompositionTimeNanosByContentType().get(object0);
            long v1 = ((b)q00).availableTimeNanos();
            if(this.i && v1 > 0L || v < v1) {
                long v2 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    this.b();
                }
                catch(Throwable throwable0) {
                    Trace.endSection();
                    throw throwable0;
                }
                Trace.endSection();
                long v3 = System.nanoTime() - v2;
                if(object0 != null) {
                    o00.getAverageCompositionTimeNanosByContentType().set(object0, o0.access$calculateAverageTime(o00, v3, o00.getAverageCompositionTimeNanosByContentType().getOrDefault(object0, 0L)));
                }
                o0.access$setAverageCompositionTimeNanos$p(o00, o0.access$calculateAverageTime(o00, v3, o00.getAverageCompositionTimeNanos()));
                goto label_22;
            }
            return true;
        }
    label_22:
        if(!this.i) {
            if(!this.g) {
                if(((b)q00).availableTimeNanos() > 0L) {
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        this.h = this.d();
                        this.g = true;
                    }
                    catch(Throwable throwable1) {
                        Trace.endSection();
                        throw throwable1;
                    }
                    Trace.endSection();
                    goto label_35;
                }
                return true;
            }
        label_35:
            if((this.h == null ? false : this.h.executeNestedPrefetches(q00))) {
                return true;
            }
        }
        if(!this.e) {
            long v4 = this.b;
            if(!c.isZero-impl(v4)) {
                long v5 = object0 == null || !o00.getAverageMeasureTimeNanosByContentType().contains(object0) ? o00.getAverageMeasureTimeNanos() : o00.getAverageMeasureTimeNanosByContentType().get(object0);
                long v6 = ((b)q00).availableTimeNanos();
                if(this.i && v6 > 0L || v5 < v6) {
                    long v7 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        this.c(v4);
                    }
                    catch(Throwable throwable2) {
                        Trace.endSection();
                        throw throwable2;
                    }
                    Trace.endSection();
                    long v8 = System.nanoTime() - v7;
                    if(object0 != null) {
                        o00.getAverageMeasureTimeNanosByContentType().set(object0, o0.access$calculateAverageTime(o00, v8, o00.getAverageMeasureTimeNanosByContentType().getOrDefault(object0, 0L)));
                    }
                    o0.access$setAverageMeasureTimeNanos$p(o00, o0.access$calculateAverageTime(o00, v8, o00.getAverageMeasureTimeNanos()));
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override  // androidx.compose.foundation.lazy.layout.b0
    public void markAsUrgent() {
        this.i = true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HandleAndRequestImpl { index = ");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", constraints = ");
        stringBuilder0.append(c.toString-impl(this.b));
        stringBuilder0.append(", isComposed = ");
        stringBuilder0.append(this.d != null);
        stringBuilder0.append(", isMeasured = ");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", isCanceled = ");
        return z.l(stringBuilder0, this.f, " }");
    }
}

