package coil.compose;

import O.r;
import U7.l;
import U7.p;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import coil.RealImageLoader;
import coil.i;
import coil.request.ImageRequest.Builder;
import coil.request.m;
import coil.request.w;
import coil.size.Precision;
import com.google.accompanist.drawablepainter.DrawablePainter;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import l2.g;

public final class AsyncImagePainter extends Painter implements p1 {
    public static final int $stable;
    public static final a Companion;
    public V g;
    public final P h;
    public final D0 i;
    public final z0 j;
    public final D0 k;
    public f l;
    public Painter m;
    public l n;
    public l o;
    public B p;
    public int q;
    public boolean r;
    public final D0 s;
    public final D0 t;
    public final D0 u;
    public static final l v;

    static {
        AsyncImagePainter.Companion = new a(null);
        AsyncImagePainter.v = AsyncImagePainter.Companion.DefaultTransform.1.INSTANCE;
    }

    public AsyncImagePainter(coil.request.l l0, i i0) {
        super();
        this.h = f0.MutableStateFlow(r.box-impl(r.Companion.getZero-NH-jbRc()));
        this.i = S1.mutableStateOf$default(null, null, 2, null);
        this.j = U0.mutableFloatStateOf(1.0f);
        this.k = S1.mutableStateOf$default(null, null, 2, null);
        this.l = b.INSTANCE;
        this.n = AsyncImagePainter.v;
        this.p = B.Companion.getFit();
        this.q = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        this.s = S1.mutableStateOf$default(b.INSTANCE, null, 2, null);
        this.t = S1.mutableStateOf$default(l0, null, 2, null);
        this.u = S1.mutableStateOf$default(i0, null, 2, null);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.j.setFloatValue(f);
        return true;
    }

    public static final f access$toState(AsyncImagePainter asyncImagePainter0, m m0) {
        asyncImagePainter0.getClass();
        if(m0 instanceof w) {
            return new e(asyncImagePainter0.e(((w)m0).getDrawable()), ((w)m0));
        }
        if(!(m0 instanceof coil.request.e)) {
            throw new NoWhenBranchMatchedException();
        }
        Drawable drawable0 = m0.getDrawable();
        return drawable0 == null ? new c(null, ((coil.request.e)m0)) : new c(asyncImagePainter0.e(drawable0), ((coil.request.e)m0));
    }

    public static final coil.request.l access$updateRequest(AsyncImagePainter asyncImagePainter0, coil.request.l l0) {
        asyncImagePainter0.getClass();
        ImageRequest.Builder imageRequest$Builder0 = coil.request.l.newBuilder$default(l0, null, 1, null).target(new h(asyncImagePainter0));
        if(l0.getDefined().getSizeResolver() == null) {
            imageRequest$Builder0.size(new j(asyncImagePainter0));
        }
        if(l0.getDefined().getScale() == null) {
            imageRequest$Builder0.scale(UtilsKt.toScale(asyncImagePainter0.p));
        }
        if(l0.getDefined().getPrecision() != Precision.EXACT) {
            imageRequest$Builder0.precision(Precision.INEXACT);
        }
        return imageRequest$Builder0.build();
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.k.setValue(d00);
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        r r0 = r.box-impl(drawScope0.getSize-NH-jbRc());
        ((StateFlowImpl)this.h).setValue(r0);
        Object object0 = this.i.getValue();
        if(((Painter)object0) != null) {
            ((Painter)object0).draw-x_KDEd0(drawScope0, drawScope0.getSize-NH-jbRc(), this.j.getFloatValue(), ((d0)this.k.getValue()));
        }
    }

    public final Painter e(Drawable drawable0) {
        return drawable0 instanceof BitmapDrawable ? androidx.compose.ui.graphics.painter.b.BitmapPainter-QZhYCtY$default(androidx.compose.ui.graphics.m.asImageBitmap(((BitmapDrawable)drawable0).getBitmap()), 0L, 0L, this.q, 6, null) : new DrawablePainter(drawable0.mutate());
    }

    public final void f(f f0) {
        Painter painter0;
        w w0;
        f f1 = this.l;
        f f2 = (f)this.n.invoke(f0);
        this.l = f2;
        this.s.setValue(f2);
        p1 p10 = null;
        if(f2 instanceof e) {
            w0 = ((e)f2).getResult();
            goto label_10;
        }
        else if(f2 instanceof c) {
            w0 = ((c)f2).getResult();
        label_10:
            g g0 = w0.getRequest().getTransitionFactory().create(coil.compose.l.access$getFakeTransitionTarget$p(), w0);
            painter0 = g0 instanceof l2.b ? new o((f1 instanceof d ? f1.getPainter() : null), f2.getPainter(), this.p, ((l2.b)g0).getDurationMillis(), !(w0 instanceof w) || !w0.isPlaceholderCached(), ((l2.b)g0).getPreferExactIntrinsicSize()) : null;
        }
        else {
            painter0 = null;
        }
        if(painter0 == null) {
            painter0 = f2.getPainter();
        }
        this.m = painter0;
        this.i.setValue(painter0);
        if(this.g != null && f1.getPainter() != f2.getPainter()) {
            Painter painter1 = f1.getPainter();
            p1 p11 = painter1 instanceof p1 ? ((p1)painter1) : null;
            if(p11 != null) {
                p11.onForgotten();
            }
            Painter painter2 = f2.getPainter();
            if(painter2 instanceof p1) {
                p10 = (p1)painter2;
            }
            if(p10 != null) {
                p10.onRemembered();
            }
        }
        l l0 = this.o;
        if(l0 != null) {
            l0.invoke(f2);
        }
    }

    public final B getContentScale$coil_compose_base_release() {
        return this.p;
    }

    public final int getFilterQuality-f-v9h1I$coil_compose_base_release() {
        return this.q;
    }

    public final i getImageLoader() {
        return (i)this.u.getValue();
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        Painter painter0 = (Painter)this.i.getValue();
        return painter0 == null ? r.Companion.getUnspecified-NH-jbRc() : painter0.getIntrinsicSize-NH-jbRc();
    }

    public final l getOnState$coil_compose_base_release() {
        return this.o;
    }

    public final coil.request.l getRequest() {
        return (coil.request.l)this.t.getValue();
    }

    public final f getState() {
        return (f)this.s.getValue();
    }

    public final l getTransform$coil_compose_base_release() {
        return this.n;
    }

    public final boolean isPreview$coil_compose_base_release() {
        return this.r;
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        V v0 = this.g;
        p1 p10 = null;
        if(v0 != null) {
            W.cancel$default(v0, null, 1, null);
        }
        this.g = null;
        Painter painter0 = this.m;
        if(painter0 instanceof p1) {
            p10 = (p1)painter0;
        }
        if(p10 != null) {
            p10.onAbandoned();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        V v0 = this.g;
        p1 p10 = null;
        if(v0 != null) {
            W.cancel$default(v0, null, 1, null);
        }
        this.g = null;
        Painter painter0 = this.m;
        if(painter0 instanceof p1) {
            p10 = (p1)painter0;
        }
        if(p10 != null) {
            p10.onForgotten();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        if(this.g != null) {
            return;
        }
        Painter painter0 = null;
        V v0 = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getMain().getImmediate()));
        this.g = v0;
        p1 p10 = this.m instanceof p1 ? ((p1)this.m) : null;
        if(p10 != null) {
            p10.onRemembered();
        }
        if(this.r) {
            Drawable drawable0 = coil.request.l.newBuilder$default(this.getRequest(), null, 1, null).defaults(((RealImageLoader)this.getImageLoader()).getDefaults()).build().getPlaceholder();
            if(drawable0 != null) {
                painter0 = this.e(drawable0);
            }
            this.f(new d(painter0));
            return;
        }
        kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                AsyncImagePainter.this = asyncImagePainter0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new coil.compose.AsyncImagePainter.onRemembered.1(AsyncImagePainter.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((coil.compose.AsyncImagePainter.onRemembered.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = kotlinx.coroutines.flow.j.mapLatest(N1.snapshotFlow(new U7.a() {
                            {
                                AsyncImagePainter.this = asyncImagePainter0;
                                super(0);
                            }

                            public final coil.request.l invoke() {
                                return AsyncImagePainter.this.getRequest();
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }), new p(null) {
                            Object L$0;
                            int label;

                            {
                                AsyncImagePainter.this = asyncImagePainter0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new coil.compose.AsyncImagePainter.onRemembered.1.2(AsyncImagePainter.this, d0);
                            }

                            public final Object invoke(coil.request.l l0, kotlin.coroutines.d d0) {
                                return ((coil.compose.AsyncImagePainter.onRemembered.1.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((coil.request.l)object0), ((kotlin.coroutines.d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        AsyncImagePainter asyncImagePainter0 = AsyncImagePainter.this;
                                        i i0 = asyncImagePainter0.getImageLoader();
                                        coil.request.l l0 = AsyncImagePainter.this.getRequest();
                                        coil.request.l l1 = AsyncImagePainter.access$updateRequest(AsyncImagePainter.this, l0);
                                        this.L$0 = asyncImagePainter0;
                                        this.label = 1;
                                        Object object2 = ((RealImageLoader)i0).execute(l1, this);
                                        return object2 == object1 ? object1 : AsyncImagePainter.access$toState(asyncImagePainter0, ((m)object2));
                                    }
                                    case 1: {
                                        AsyncImagePainter asyncImagePainter1 = (AsyncImagePainter)this.L$0;
                                        kotlin.r.throwOnFailure(object0);
                                        return AsyncImagePainter.access$toState(asyncImagePainter1, ((m)object0));
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        });
                        coil.compose.g g0 = new coil.compose.g(AsyncImagePainter.this);
                        this.label = 1;
                        return h0.collect(g0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final Object invokeSuspend$updateState(AsyncImagePainter asyncImagePainter0, f f0, kotlin.coroutines.d d0) {
                asyncImagePainter0.f(f0);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final void setContentScale$coil_compose_base_release(B b0) {
        this.p = b0;
    }

    public final void setFilterQuality-vDHp3xo$coil_compose_base_release(int v) {
        this.q = v;
    }

    public final void setImageLoader$coil_compose_base_release(i i0) {
        this.u.setValue(i0);
    }

    public final void setOnState$coil_compose_base_release(l l0) {
        this.o = l0;
    }

    public final void setPreview$coil_compose_base_release(boolean z) {
        this.r = z;
    }

    public final void setRequest$coil_compose_base_release(coil.request.l l0) {
        this.t.setValue(l0);
    }

    public final void setTransform$coil_compose_base_release(l l0) {
        this.n = l0;
    }
}

