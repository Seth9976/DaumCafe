package me.saket.telephoto.zoomable.coil;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.painter.Painter;
import coil.RealImageLoader;
import coil.decode.DataSource;
import coil.disk.o;
import coil.i;
import coil.request.CachePolicy;
import coil.request.ImageRequest.Builder;
import coil.request.l;
import coil.request.m;
import coil.request.w;
import coil.size.k;
import com.google.accompanist.drawablepainter.DrawablePainter;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;
import kotlin.time.DurationUnit;
import me.saket.telephoto.subsamplingimage.n;
import me.saket.telephoto.zoomable.internal.RememberWorker;
import me.saket.telephoto.zoomable.t;
import me.saket.telephoto.zoomable.u;
import me.saket.telephoto.zoomable.v;
import okio.U;
import okio.V;

public final class Resolver extends RememberWorker {
    public final l c;
    public final i d;
    public final k e;
    public final D0 f;

    public Resolver(l l0, i i0, k k0) {
        A.checkNotNullParameter(l0, "request");
        A.checkNotNullParameter(i0, "imageLoader");
        A.checkNotNullParameter(k0, "sizeResolver");
        super();
        this.c = l0;
        this.d = i0;
        this.e = k0;
        this.f = S1.mutableStateOf$default(new u(null, 0L, null, 6, null), null, 2, null);
    }

    public final Object a(m m0, d d0) {
        me.saket.telephoto.subsamplingimage.m m2;
        me.saket.telephoto.subsamplingimage.m m1;
        j j0;
        V v1;
        Resolver resolver0;
        A0 a00;
        c c1;
        Uri uri0;
        Resolver.toSubSamplingImageSource.1 resolver$toSubSamplingImageSource$10;
        if(d0 instanceof Resolver.toSubSamplingImageSource.1) {
            resolver$toSubSamplingImageSource$10 = (Resolver.toSubSamplingImageSource.1)d0;
            int v = resolver$toSubSamplingImageSource$10.label;
            if((v & 0x80000000) == 0) {
                resolver$toSubSamplingImageSource$10 = new Resolver.toSubSamplingImageSource.1(this, d0);
            }
            else {
                resolver$toSubSamplingImageSource$10.label = v ^ 0x80000000;
            }
        }
        else {
            resolver$toSubSamplingImageSource$10 = new Resolver.toSubSamplingImageSource.1(this, d0);
        }
        Object object0 = resolver$toSubSamplingImageSource$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch(resolver$toSubSamplingImageSource$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(m0 instanceof w && ((w)m0).getDrawable() instanceof BitmapDrawable) {
                    if(((w)m0).getDiskCacheKey() == null) {
                        DataSource dataSource0 = ((w)m0).getDataSource();
                        if(dataSource0 != DataSource.DISK && dataSource0 != DataSource.MEMORY_CACHE) {
                            return null;
                        }
                        Object object2 = m0.getRequest().getData();
                        if(object2 instanceof String) {
                            uri0 = Uri.parse(((String)object2));
                        }
                        else {
                            uri0 = object2 instanceof Uri ? ((Uri)object2) : null;
                        }
                        if(uri0 == null) {
                            if(object2 instanceof Integer) {
                                try {
                                    int v2 = ((Number)object2).intValue();
                                    this.c.getContext().getResources().getResourceEntryName(v2);
                                    c1 = c.box-impl(v2);
                                }
                                catch(Throwable throwable0) {
                                    r.createFailure(throwable0);
                                    c1 = null;
                                }
                            }
                            else {
                                c1 = null;
                            }
                            if(c1 != null) {
                                j0 = new h(c1.unbox-impl());
                            label_74:
                                Drawable drawable0 = ((w)m0).getDrawable();
                                BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
                                if(bitmapDrawable0 == null) {
                                    a00 = null;
                                }
                                else {
                                    Bitmap bitmap0 = bitmapDrawable0.getBitmap();
                                    a00 = bitmap0 == null ? null : androidx.compose.ui.graphics.m.asImageBitmap(bitmap0);
                                }
                                resolver$toSubSamplingImageSource$10.L$0 = this;
                                resolver$toSubSamplingImageSource$10.label = 1;
                                object0 = j0.create(a00, resolver$toSubSamplingImageSource$10);
                                if(object0 == object1) {
                                    return object1;
                                }
                                resolver0 = this;
                                goto label_93;
                            }
                        }
                        else {
                            String s1 = n.asAssetPathOrNull(uri0);
                            if(s1 == null) {
                                if(uri0.getScheme() == null) {
                                    String s2 = uri0.getPath();
                                    if(s2 != null && T.startsWith$default(s2, '/', false, 2, null)) {
                                        List list0 = uri0.getPathSegments();
                                        A.checkNotNullExpressionValue(list0, "getPathSegments(...)");
                                        if(!list0.isEmpty()) {
                                            String s3 = uri0.toString();
                                            A.checkNotNullExpressionValue(s3, "toString(...)");
                                            v1 = U.get$default(V.Companion, s3, false, 1, null);
                                            j0 = v1 == null ? new g(uri0) : new f(v1);
                                            goto label_74;
                                        }
                                    }
                                    goto label_49;
                                }
                                else {
                                label_49:
                                    if(A.areEqual(uri0.getScheme(), "file")) {
                                        String s4 = uri0.getPath();
                                        v1 = s4 == null ? null : U.get$default(V.Companion, s4, false, 1, null);
                                    }
                                    else {
                                        v1 = null;
                                    }
                                }
                                j0 = v1 == null ? new g(uri0) : new f(v1);
                            }
                            else {
                                j0 = new e(s1);
                            }
                            goto label_74;
                        }
                    }
                    else {
                        coil.disk.d d1 = ((RealImageLoader)this.d).getDiskCache();
                        A.checkNotNull(d1);
                        String s = ((w)m0).getDiskCacheKey();
                        A.checkNotNull(s);
                        coil.disk.c c0 = ((o)d1).openSnapshot(s);
                        if(c0 == null) {
                            throw new IllegalStateException("Coil returned a null cache snapshot");
                        }
                        j0 = new j(c0);
                        goto label_74;
                    }
                }
                break;
            }
            case 1: {
                resolver0 = (Resolver)resolver$toSubSamplingImageSource$10.L$0;
                r.throwOnFailure(object0);
            label_93:
                m1 = (me.saket.telephoto.subsamplingimage.m)object0;
                if(m1 != null) {
                    resolver$toSubSamplingImageSource$10.L$0 = m1;
                    resolver$toSubSamplingImageSource$10.label = 2;
                    Object object3 = SubSamplingEligibilityKt.canBeSubSampled(resolver0, m1, resolver$toSubSamplingImageSource$10);
                    if(object3 == object1) {
                        return object1;
                    }
                    object0 = object3;
                    m2 = m1;
                    goto label_105;
                }
                goto label_110;
            }
            case 2: {
                m2 = (me.saket.telephoto.subsamplingimage.m)resolver$toSubSamplingImageSource$10.L$0;
                r.throwOnFailure(object0);
            label_105:
                if(((Boolean)object0).booleanValue()) {
                    m1 = m2;
                    z = true;
                }
                else {
                    m1 = m2;
                }
            label_110:
                if(z) {
                    return m1;
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return null;
    }

    public static final Painter access$asPainter(Resolver resolver0, Drawable drawable0) {
        resolver0.getClass();
        Drawable drawable1 = drawable0.mutate();
        A.checkNotNullExpressionValue(drawable1, "mutate(...)");
        return new DrawablePainter(drawable1);
    }

    public static final Object access$toSubSamplingImageSource(Resolver resolver0, m m0, d d0) {
        return resolver0.a(m0, d0);
    }

    public final i getImageLoader$coil_release() {
        return this.d;
    }

    public final l getRequest$coil_release() {
        return this.c;
    }

    public final u getResolved$coil_release() {
        return (u)this.f.getValue();
    }

    public final void setResolved$coil_release(u u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.f.setValue(u0);
    }

    @Override  // me.saket.telephoto.zoomable.internal.RememberWorker
    public Object work(d d0) {
        v v3;
        Resolver resolver1;
        m m0;
        Resolver resolver0;
        CachePolicy cachePolicy0;
        me.saket.telephoto.zoomable.coil.Resolver.work.1 resolver$work$10;
        if(d0 instanceof me.saket.telephoto.zoomable.coil.Resolver.work.1) {
            resolver$work$10 = (me.saket.telephoto.zoomable.coil.Resolver.work.1)d0;
            int v = resolver$work$10.label;
            if((v & 0x80000000) == 0) {
                resolver$work$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        Resolver.this = resolver0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Resolver.this.work(this);
                    }
                };
            }
            else {
                resolver$work$10.label = v ^ 0x80000000;
            }
        }
        else {
            resolver$work$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    Resolver.this = resolver0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Resolver.this.work(this);
                }
            };
        }
        Object object0 = resolver$work$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        DrawablePainter drawablePainter0 = null;
        switch(resolver$work$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                l l0 = this.c;
                ImageRequest.Builder imageRequest$Builder0 = l.newBuilder$default(l0, null, 1, null);
                k k0 = l0.getDefined().getSizeResolver();
                if(k0 == null) {
                    k0 = this.e;
                }
                ImageRequest.Builder imageRequest$Builder1 = imageRequest$Builder0.size(k0);
                int v1 = me.saket.telephoto.zoomable.coil.d.$EnumSwitchMapping$0[l0.getDiskCachePolicy().ordinal()];
                switch(v1) {
                    case 1: {
                        cachePolicy0 = CachePolicy.ENABLED;
                        break;
                    }
                    case 2: {
                        cachePolicy0 = CachePolicy.ENABLED;
                        break;
                    }
                    default: {
                        if(v1 != 3 && v1 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        cachePolicy0 = CachePolicy.WRITE_ONLY;
                    }
                }
                l l1 = imageRequest$Builder1.diskCachePolicy(cachePolicy0).target(new me.saket.telephoto.zoomable.coil.k(this)).build();
                resolver$work$10.L$0 = this;
                resolver$work$10.label = 1;
                object0 = ((RealImageLoader)this.d).execute(l1, resolver$work$10);
                if(object0 == object1) {
                    return object1;
                }
                resolver0 = this;
                goto label_40;
            }
            case 1: {
                resolver0 = (Resolver)resolver$work$10.L$0;
                r.throwOnFailure(object0);
            label_40:
                resolver$work$10.L$0 = resolver0;
                resolver$work$10.L$1 = (m)object0;
                resolver$work$10.label = 2;
                Object object2 = resolver0.a(((m)object0), resolver$work$10);
                if(object2 == object1) {
                    return object1;
                }
                m0 = (m)object0;
                object0 = object2;
                resolver1 = resolver0;
                break;
            }
            case 2: {
                m0 = (m)resolver$work$10.L$1;
                resolver1 = (Resolver)resolver$work$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        u u0 = resolver1.getResolved$coil_release();
        l2.f f0 = m0.getRequest().getTransitionFactory();
        long v2 = !(m0 instanceof w) || !(f0 instanceof l2.a) ? kotlin.time.g.Companion.getZERO-UwyO8pc() : kotlin.time.i.toDuration(((l2.a)f0).getDurationMillis(), DurationUnit.MILLISECONDS);
        if(!(m0 instanceof w) || ((me.saket.telephoto.subsamplingimage.m)object0) == null) {
            Drawable drawable1 = m0.getDrawable();
            if(drawable1 != null) {
                Drawable drawable2 = drawable1.mutate();
                A.checkNotNullExpressionValue(drawable2, "mutate(...)");
                drawablePainter0 = new DrawablePainter(drawable2);
            }
            v3 = t.box-impl(drawablePainter0);
        }
        else {
            Drawable drawable0 = ((w)m0).getDrawable();
            A.checkNotNull(drawable0, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap0 = ((BitmapDrawable)drawable0).getBitmap();
            A.checkNotNullExpressionValue(bitmap0, "getBitmap(...)");
            v3 = new v(((me.saket.telephoto.subsamplingimage.m)object0), me.saket.telephoto.subsamplingimage.f.ImageBitmapOptions(bitmap0));
        }
        resolver1.setResolved$coil_release(u.copy-8Mi8wO0$default(u0, v3, v2, null, 4, null));
        return L.INSTANCE;
    }
}

