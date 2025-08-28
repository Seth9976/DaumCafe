package androidx.compose.ui.graphics.layer;

import O.i;
import O.p;
import U7.l;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build.VERSION;
import androidx.collection.o0;
import androidx.collection.y0;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.e;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Lambda;

public final class GraphicsLayer {
    public static final d Companion;
    public final f a;
    public final q b;
    public e c;
    public LayoutDirection d;
    public l e;
    public final l f;
    public Outline g;
    public boolean h;
    public long i;
    public long j;
    public float k;
    public O0 l;
    public U0 m;
    public U0 n;
    public boolean o;
    public Q0 p;
    public int q;
    public final a r;
    public boolean s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public RectF x;
    public static final r y;

    static {
        GraphicsLayer.Companion = new d(null);
        s s0 = q.Companion.isRobolectric() ? s.INSTANCE : v.INSTANCE;
        GraphicsLayer.y = s0;
    }

    public GraphicsLayer(f f0, q q0) {
        super();
        this.a = f0;
        this.b = q0;
        this.c = h.getDefaultDensity();
        this.d = LayoutDirection.Ltr;
        this.e = androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1.INSTANCE;
        this.f = new l() {
            {
                GraphicsLayer.this = graphicsLayer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                U0 u00 = GraphicsLayer.access$getOutlinePath$p(GraphicsLayer.this);
                if(GraphicsLayer.access$getUsePathForClip$p(GraphicsLayer.this) && GraphicsLayer.this.getClip() && u00 != null) {
                    int v = Z.Companion.getIntersect-rtfAjoo();
                    b b0 = (b)drawScope0.getDrawContext();
                    long v1 = b0.getSize-NH-jbRc();
                    b0.getCanvas().save();
                    try {
                        ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).clipPath-mtrdD-E(u00, v);
                        GraphicsLayer.access$getDrawBlock$p(GraphicsLayer.this).invoke(drawScope0);
                    }
                    catch(Throwable throwable0) {
                        B.e.A(b0, v1);
                        throw throwable0;
                    }
                    B.e.A(b0, v1);
                    return;
                }
                GraphicsLayer.access$getDrawBlock$p(GraphicsLayer.this).invoke(drawScope0);
            }
        };
        this.h = true;
        this.i = i.Companion.getZero-F1C5BW0();
        this.j = O.r.Companion.getUnspecified-NH-jbRc();
        this.r = new a();
        f0.setClip(false);
        this.t = u.Companion.getZero-nOcc-ac();
        this.u = A.Companion.getZero-YbymL2g();
        this.v = i.Companion.getUnspecified-F1C5BW0();

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1 extends Lambda implements l {
            public static final androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1.INSTANCE = new androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1();
            }

            public androidx.compose.ui.graphics.layer.GraphicsLayer.drawBlock.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
            }
        }

    }

    public final void a() {
        Outline outline2;
        if(this.h) {
            Outline outline0 = null;
            f f0 = this.a;
            if(this.w || this.getShadowElevation() > 0.0f) {
                U0 u00 = this.m;
                if(u00 == null) {
                    f0.setClip(this.w);
                    O.r.Companion.getZero-NH-jbRc();
                    Outline outline3 = this.g;
                    if(outline3 == null) {
                        outline3 = new Outline();
                        this.g = outline3;
                    }
                    long v1 = this.i;
                    long v2 = this.j == 0x7FC000007FC00000L ? B.toSize-ozmzZPI(this.u) : this.j;
                    outline3.setRoundRect(Math.round(i.getX-impl(v1)), Math.round(i.getY-impl(v1)), Math.round(O.r.getWidth-impl(v2) + i.getX-impl(v1)), Math.round(O.r.getHeight-impl(v2) + i.getY-impl(v1)), this.k);
                    outline3.setAlpha(this.getAlpha());
                    f0.setOutline-O0kMr_c(outline3, B.roundToIntSize-uvyYCjk(v2));
                }
                else {
                    RectF rectF0 = this.x;
                    if(rectF0 == null) {
                        rectF0 = new RectF();
                        this.x = rectF0;
                    }
                    if(!(u00 instanceof androidx.compose.ui.graphics.r)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((androidx.compose.ui.graphics.r)u00).getInternalPath().computeBounds(rectF0, false);
                    int v = Build.VERSION.SDK_INT;
                    if(v > 28 || ((androidx.compose.ui.graphics.r)u00).isConvex()) {
                        outline2 = this.g;
                        if(outline2 == null) {
                            outline2 = new Outline();
                            this.g = outline2;
                        }
                        if(v >= 30) {
                            z.INSTANCE.setPath(outline2, u00);
                        }
                        else {
                            if(!(u00 instanceof androidx.compose.ui.graphics.r)) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline2.setConvexPath(((androidx.compose.ui.graphics.r)u00).getInternalPath());
                        }
                        this.o = !outline2.canClip();
                    }
                    else {
                        Outline outline1 = this.g;
                        if(outline1 != null) {
                            outline1.setEmpty();
                        }
                        this.o = true;
                        f0.setInvalidated(true);
                        outline2 = null;
                    }
                    this.m = u00;
                    if(outline2 != null) {
                        outline2.setAlpha(this.getAlpha());
                        outline0 = outline2;
                    }
                    f0.setOutline-O0kMr_c(outline0, B.IntSize(Math.round(rectF0.width()), Math.round(rectF0.height())));
                    if(!this.o || !this.w) {
                        f0.setClip(this.w);
                    }
                    else {
                        f0.setClip(false);
                        f0.discardDisplayList();
                    }
                }
            }
            else {
                f0.setClip(false);
                f0.setOutline-O0kMr_c(null, A.Companion.getZero-YbymL2g());
            }
        }
        this.h = false;
    }

    public static final l access$getDrawBlock$p(GraphicsLayer graphicsLayer0) {
        return graphicsLayer0.e;
    }

    public static final U0 access$getOutlinePath$p(GraphicsLayer graphicsLayer0) {
        return graphicsLayer0.m;
    }

    public static final boolean access$getUsePathForClip$p(GraphicsLayer graphicsLayer0) {
        return graphicsLayer0.o;
    }

    public final void b() {
        a a0 = this.r;
        a.access$setOldDependency$p(a0, a.access$getDependency$p(a0));
        o0 o00 = a.access$getDependenciesSet$p(a0);
        if(o00 != null && o00.isNotEmpty()) {
            o0 o01 = a.access$getOldDependenciesSet$p(a0);
            if(o01 == null) {
                o01 = y0.mutableScatterSetOf();
                a.access$setOldDependenciesSet$p(a0, o01);
            }
            o01.addAll(o00);
            o00.clear();
        }
        a.access$setTrackingInProgress$p(a0, true);
        this.a.record(this.c, this.d, this, this.f);
        a.access$setTrackingInProgress$p(a0, false);
        GraphicsLayer graphicsLayer0 = a.access$getOldDependency$p(a0);
        if(graphicsLayer0 != null) {
            int v = graphicsLayer0.q - 1;
            graphicsLayer0.q = v;
            if(graphicsLayer0.s && v == 0) {
                q q0 = graphicsLayer0.b;
                if(q0 == null) {
                    graphicsLayer0.discardDisplayList$ui_graphics_release();
                }
                else {
                    q0.release(graphicsLayer0);
                }
            }
        }
        o0 o02 = a.access$getOldDependenciesSet$p(a0);
        if(o02 != null && o02.isNotEmpty()) {
            Object[] arr_object = o02.elements;
            long[] arr_v = o02.metadata;
            int v1 = arr_v.length - 2;
            if(v1 >= 0) {
                for(int v2 = 0; true; ++v2) {
                    long v3 = arr_v[v2];
                    if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                        for(int v5 = 0; v5 < v4; ++v5) {
                            if((0xFFL & v3) < 0x80L) {
                                GraphicsLayer graphicsLayer1 = (GraphicsLayer)arr_object[(v2 << 3) + v5];
                                int v6 = graphicsLayer1.q - 1;
                                graphicsLayer1.q = v6;
                                if(graphicsLayer1.s && v6 == 0) {
                                    q q1 = graphicsLayer1.b;
                                    if(q1 == null) {
                                        graphicsLayer1.discardDisplayList$ui_graphics_release();
                                    }
                                    else {
                                        q1.release(graphicsLayer1);
                                    }
                                }
                            }
                            v3 >>= 8;
                        }
                        if(v4 != 8) {
                            o02.clear();
                            return;
                        }
                    }
                    if(v2 == v1) {
                        break;
                    }
                }
                o02.clear();
                return;
            }
            o02.clear();
        }
    }

    public final void c() {
        this.l = null;
        this.m = null;
        this.j = O.r.Companion.getUnspecified-NH-jbRc();
        this.i = i.Companion.getZero-F1C5BW0();
        this.k = 0.0f;
        this.h = true;
        this.o = false;
    }

    public final void discardDisplayList$ui_graphics_release() {
        a a0 = this.r;
        GraphicsLayer graphicsLayer0 = a.access$getDependency$p(a0);
        if(graphicsLayer0 != null) {
            int v = graphicsLayer0.q - 1;
            graphicsLayer0.q = v;
            if(graphicsLayer0.s && v == 0) {
                q q0 = graphicsLayer0.b;
                if(q0 == null) {
                    graphicsLayer0.discardDisplayList$ui_graphics_release();
                }
                else {
                    q0.release(graphicsLayer0);
                }
            }
            a.access$setDependency$p(a0, null);
        }
        o0 o00 = a.access$getDependenciesSet$p(a0);
        if(o00 != null) {
            Object[] arr_object = o00.elements;
            long[] arr_v = o00.metadata;
            int v1 = arr_v.length - 2;
            if(v1 >= 0) {
                int v2 = 0;
                while(true) {
                    long v3 = arr_v[v2];
                    if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_40;
                    }
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            GraphicsLayer graphicsLayer1 = (GraphicsLayer)arr_object[(v2 << 3) + v5];
                            int v6 = graphicsLayer1.q - 1;
                            graphicsLayer1.q = v6;
                            if(graphicsLayer1.s && v6 == 0) {
                                q q1 = graphicsLayer1.b;
                                if(q1 == null) {
                                    graphicsLayer1.discardDisplayList$ui_graphics_release();
                                }
                                else {
                                    q1.release(graphicsLayer1);
                                }
                            }
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                    label_40:
                        if(v2 != v1) {
                            ++v2;
                            continue;
                        }
                        break;
                    }
                    else {
                        o00.clear();
                    }
                    this.a.discardDisplayList();
                    return;
                }
            }
            o00.clear();
        }
        this.a.discardDisplayList();
    }

    public final void draw$ui_graphics_release(T t0, GraphicsLayer graphicsLayer0) {
        float f6;
        if(this.s) {
            return;
        }
        this.a();
        f f0 = this.a;
        if(!f0.getHasDisplayList()) {
            try {
                this.b();
            }
            catch(Throwable unused_ex) {
            }
        }
        boolean z = this.getShadowElevation() > 0.0f;
        if(z) {
            t0.enableZ();
        }
        Canvas canvas0 = androidx.compose.ui.graphics.e.getNativeCanvas(t0);
        boolean z1 = canvas0.isHardwareAccelerated();
        if(!z1) {
            canvas0.save();
            float f1 = (float)u.getX-impl(this.t);
            float f2 = (float)u.getY-impl(this.t);
            float f3 = ((float)u.getX-impl(this.t)) + ((float)A.getWidth-impl(this.u));
            float f4 = ((float)u.getY-impl(this.t)) + ((float)A.getHeight-impl(this.u));
            float f5 = this.getAlpha();
            d0 d00 = this.getColorFilter();
            int v = this.getBlendMode-0nO6VwU();
            if(f5 < 1.0f || !K.equals-impl0(v, K.Companion.getSrcOver-0nO6VwU()) || d00 != null || c.equals-impl0(this.getCompositingStrategy-ke2Ky5w(), c.Companion.getOffscreen-ke2Ky5w())) {
                Q0 q00 = this.p;
                if(q00 == null) {
                    q00 = androidx.compose.ui.graphics.q.Paint();
                    this.p = q00;
                }
                ((o)q00).setAlpha(f5);
                ((o)q00).setBlendMode-s9anfk8(v);
                ((o)q00).setColorFilter(d00);
                f6 = f2;
                canvas0.saveLayer(f1, f2, f3, f4, ((o)q00).asFrameworkPaint());
            }
            else {
                canvas0.save();
                f6 = f2;
            }
            canvas0.translate(f1, f6);
            canvas0.concat(f0.calculateMatrix());
        }
        boolean z2 = !z1 && this.w;
        if(z2) {
            t0.save();
            O0 o00 = this.getOutline();
            if(o00 instanceof M0) {
                T.clipRect-mtrdD-E$default(t0, o00.getBounds(), 0, 2, null);
            }
            else if(o00 instanceof N0) {
                U0 u00 = this.n;
                if(u00 == null) {
                    u00 = androidx.compose.ui.graphics.B.Path();
                    this.n = u00;
                }
                else {
                    ((androidx.compose.ui.graphics.r)u00).rewind();
                }
                U0.addRoundRect$default(u00, ((N0)o00).getRoundRect(), null, 2, null);
                T.clipPath-mtrdD-E$default(t0, u00, 0, 2, null);
            }
            else if(o00 instanceof L0) {
                T.clipPath-mtrdD-E$default(t0, ((L0)o00).getPath(), 0, 2, null);
            }
        }
        if(graphicsLayer0 != null && graphicsLayer0.r.onDependencyAdded(this)) {
            ++this.q;
        }
        f0.draw(t0);
        if(z2) {
            t0.restore();
        }
        if(z) {
            t0.disableZ();
        }
        if(!z1) {
            canvas0.restore();
        }
    }

    public final void drawForPersistence$ui_graphics_release(T t0) {
        if(androidx.compose.ui.graphics.e.getNativeCanvas(t0).isHardwareAccelerated()) {
            f f0 = this.a;
            if(!f0.getHasDisplayList()) {
                try {
                    this.b();
                }
                catch(Throwable unused_ex) {
                }
            }
            f0.draw(t0);
        }
    }

    public final void emulateTrimMemory$ui_graphics_release() {
        this.a.discardDisplayList();
    }

    public final float getAlpha() {
        return this.a.getAlpha();
    }

    public final long getAmbientShadowColor-0d7_KjU() {
        return this.a.getAmbientShadowColor-0d7_KjU();
    }

    public final int getBlendMode-0nO6VwU() {
        return this.a.getBlendMode-0nO6VwU();
    }

    public final float getCameraDistance() {
        return this.a.getCameraDistance();
    }

    public final boolean getClip() {
        return this.w;
    }

    public static void getClip$annotations() {
    }

    public final d0 getColorFilter() {
        return this.a.getColorFilter();
    }

    public final int getCompositingStrategy-ke2Ky5w() {
        return this.a.getCompositingStrategy-ke2Ky5w();
    }

    public final f getImpl$ui_graphics_release() {
        return this.a;
    }

    public final long getLayerId() {
        return this.a.getLayerId();
    }

    public final O0 getOutline() {
        O0 o00 = this.l;
        U0 u00 = this.m;
        if(o00 == null) {
            if(u00 != null) {
                o00 = new L0(u00);
                this.l = o00;
                return o00;
            }
            long v = B.toSize-ozmzZPI(this.u);
            long v1 = this.i;
            long v2 = this.j;
            if(v2 != 0x7FC000007FC00000L) {
                v = v2;
            }
            float f = i.getX-impl(v1);
            float f1 = i.getY-impl(v1);
            float f2 = O.r.getWidth-impl(v) + f;
            float f3 = O.r.getHeight-impl(v) + f1;
            float f4 = this.k;
            o00 = f4 > 0.0f ? new N0(p.RoundRect-gG7oq9Y(f, f1, f2, f3, O.c.CornerRadius$default(f4, 0.0f, 2, null))) : new M0(new O.l(f, f1, f2, f3));
            this.l = o00;
        }
        return o00;
    }

    public final long getOwnerViewId() {
        return this.a.getOwnerId();
    }

    public final long getPivotOffset-F1C5BW0() {
        return this.v;
    }

    public final n1 getRenderEffect() {
        return this.a.getRenderEffect();
    }

    public final float getRotationX() {
        return this.a.getRotationX();
    }

    public final float getRotationY() {
        return this.a.getRotationY();
    }

    public final float getRotationZ() {
        return this.a.getRotationZ();
    }

    public final float getScaleX() {
        return this.a.getScaleX();
    }

    public final float getScaleY() {
        return this.a.getScaleY();
    }

    public final float getShadowElevation() {
        return this.a.getShadowElevation();
    }

    public final long getSize-YbymL2g() {
        return this.u;
    }

    public final long getSpotShadowColor-0d7_KjU() {
        return this.a.getSpotShadowColor-0d7_KjU();
    }

    public final long getTopLeft-nOcc-ac() {
        return this.t;
    }

    public final float getTranslationX() {
        return this.a.getTranslationX();
    }

    public final float getTranslationY() {
        return this.a.getTranslationY();
    }

    public final boolean isReleased() {
        return this.s;
    }

    public final void record-mL-hObY(e e0, LayoutDirection layoutDirection0, long v, l l0) {
        f f0 = this.a;
        if(!A.equals-impl0(this.u, v)) {
            this.u = v;
            f0.setPosition-H0pRuoY(u.getX-impl(this.t), u.getY-impl(this.t), v);
            if(this.j == 0x7FC000007FC00000L) {
                this.h = true;
                this.a();
            }
        }
        this.c = e0;
        this.d = layoutDirection0;
        this.e = l0;
        f0.setInvalidated(true);
        this.b();
    }

    public final void release$ui_graphics_release() {
        if(!this.s) {
            this.s = true;
            if(this.q == 0) {
                q q0 = this.b;
                if(q0 != null) {
                    q0.release(this);
                    return;
                }
                this.discardDisplayList$ui_graphics_release();
            }
        }
    }

    public final void setAlpha(float f) {
        f f1 = this.a;
        if(f1.getAlpha() != f) {
            f1.setAlpha(f);
        }
    }

    public final void setAmbientShadowColor-8_81llA(long v) {
        f f0 = this.a;
        if(!b0.equals-impl0(v, f0.getAmbientShadowColor-0d7_KjU())) {
            f0.setAmbientShadowColor-8_81llA(v);
        }
    }

    public final void setBlendMode-s9anfk8(int v) {
        f f0 = this.a;
        if(!K.equals-impl0(f0.getBlendMode-0nO6VwU(), v)) {
            f0.setBlendMode-s9anfk8(v);
        }
    }

    public final void setCameraDistance(float f) {
        f f1 = this.a;
        if(f1.getCameraDistance() != f) {
            f1.setCameraDistance(f);
        }
    }

    public final void setClip(boolean z) {
        if(this.w != z) {
            this.w = z;
            this.h = true;
            this.a();
        }
    }

    public final void setColorFilter(d0 d00) {
        f f0 = this.a;
        if(!kotlin.jvm.internal.A.areEqual(f0.getColorFilter(), d00)) {
            f0.setColorFilter(d00);
        }
    }

    public final void setCompositingStrategy-Wpw9cng(int v) {
        f f0 = this.a;
        if(!c.equals-impl0(f0.getCompositingStrategy-ke2Ky5w(), v)) {
            f0.setCompositingStrategy-Wpw9cng(v);
        }
    }

    public final void setPathOutline(U0 u00) {
        this.c();
        this.m = u00;
        this.a();
    }

    public final void setPivotOffset-k-4lQ0M(long v) {
        if(!i.equals-impl0(this.v, v)) {
            this.v = v;
            this.a.setPivotOffset-k-4lQ0M(v);
        }
    }

    public final void setRectOutline-tz77jQw(long v, long v1) {
        this.setRoundRectOutline-TNW_H78(v, v1, 0.0f);
    }

    public static void setRectOutline-tz77jQw$default(GraphicsLayer graphicsLayer0, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        if((v2 & 2) != 0) {
            v1 = O.r.Companion.getUnspecified-NH-jbRc();
        }
        graphicsLayer0.setRectOutline-tz77jQw(v, v1);
    }

    public final void setRenderEffect(n1 n10) {
        f f0 = this.a;
        if(!kotlin.jvm.internal.A.areEqual(f0.getRenderEffect(), n10)) {
            f0.setRenderEffect(n10);
        }
    }

    public final void setRotationX(float f) {
        f f1 = this.a;
        if(f1.getRotationX() != f) {
            f1.setRotationX(f);
        }
    }

    public final void setRotationY(float f) {
        f f1 = this.a;
        if(f1.getRotationY() != f) {
            f1.setRotationY(f);
        }
    }

    public final void setRotationZ(float f) {
        f f1 = this.a;
        if(f1.getRotationZ() != f) {
            f1.setRotationZ(f);
        }
    }

    public final void setRoundRectOutline-TNW_H78(long v, long v1, float f) {
        if(!i.equals-impl0(this.i, v) || !O.r.equals-impl0(this.j, v1) || this.k != f || this.m != null) {
            this.c();
            this.i = v;
            this.j = v1;
            this.k = f;
            this.a();
        }
    }

    public static void setRoundRectOutline-TNW_H78$default(GraphicsLayer graphicsLayer0, long v, long v1, float f, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        if((v2 & 2) != 0) {
            v1 = O.r.Companion.getUnspecified-NH-jbRc();
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        graphicsLayer0.setRoundRectOutline-TNW_H78(v, v1, f);
    }

    public final void setScaleX(float f) {
        f f1 = this.a;
        if(f1.getScaleX() != f) {
            f1.setScaleX(f);
        }
    }

    public final void setScaleY(float f) {
        f f1 = this.a;
        if(f1.getScaleY() != f) {
            f1.setScaleY(f);
        }
    }

    public final void setShadowElevation(float f) {
        f f1 = this.a;
        if(f1.getShadowElevation() != f) {
            f1.setShadowElevation(f);
            this.h = true;
            this.a();
        }
    }

    public final void setSpotShadowColor-8_81llA(long v) {
        f f0 = this.a;
        if(!b0.equals-impl0(v, f0.getSpotShadowColor-0d7_KjU())) {
            f0.setSpotShadowColor-8_81llA(v);
        }
    }

    public final void setTopLeft--gyyYBs(long v) {
        if(!u.equals-impl0(this.t, v)) {
            this.t = v;
            this.a.setPosition-H0pRuoY(u.getX-impl(v), u.getY-impl(v), this.u);
        }
    }

    public final void setTranslationX(float f) {
        f f1 = this.a;
        if(f1.getTranslationX() != f) {
            f1.setTranslationX(f);
        }
    }

    public final void setTranslationY(float f) {
        f f1 = this.a;
        if(f1.getTranslationY() != f) {
            f1.setTranslationY(f);
        }
    }

    public final Object toImageBitmap(kotlin.coroutines.d d0) {
        androidx.compose.ui.graphics.layer.GraphicsLayer.toImageBitmap.1 graphicsLayer$toImageBitmap$10;
        if(d0 instanceof androidx.compose.ui.graphics.layer.GraphicsLayer.toImageBitmap.1) {
            graphicsLayer$toImageBitmap$10 = (androidx.compose.ui.graphics.layer.GraphicsLayer.toImageBitmap.1)d0;
            int v = graphicsLayer$toImageBitmap$10.label;
            if((v & 0x80000000) == 0) {
                graphicsLayer$toImageBitmap$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        GraphicsLayer.this = graphicsLayer0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GraphicsLayer.this.toImageBitmap(this);
                    }
                };
            }
            else {
                graphicsLayer$toImageBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            graphicsLayer$toImageBitmap$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    GraphicsLayer.this = graphicsLayer0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GraphicsLayer.this.toImageBitmap(this);
                }
            };
        }
        Object object0 = graphicsLayer$toImageBitmap$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(graphicsLayer$toImageBitmap$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                graphicsLayer$toImageBitmap$10.label = 1;
                object0 = GraphicsLayer.y.toBitmap(this, graphicsLayer$toImageBitmap$10);
                return object0 == object1 ? object1 : m.asImageBitmap(((Bitmap)object0));
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                return m.asImageBitmap(((Bitmap)object0));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

