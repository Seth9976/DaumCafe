package dev.chrisbanes.haze;

import O.l;
import Q1.s;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader.TileMode;
import androidx.collection.K;
import androidx.compose.ui.graphics.P0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class RenderNodeImpl implements a {
    public final Context a;
    public List b;
    public final RenderNode c;
    public final o d;

    public RenderNodeImpl(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = h0.emptyList();
        this.c = com.kakao.adfit.n.A.h();
        this.d = new o(3);
    }

    public static void a(n n0, LayoutDirection layoutDirection0, e e0) {
        ((r)n0.getPath()).rewind();
        if(!n0.getBounds().isEmpty()) {
            P0.addOutline(n0.getPath(), n0.getShape().createOutline-Pq9zytI(n0.getBounds().getSize-NH-jbRc(), layoutDirection0, e0));
        }
        ((r)n0.getContentClipPath()).rewind();
        if(!n0.getContentClipBounds().isEmpty()) {
            P0.addOutline(n0.getContentClipPath(), n0.getShape().createOutline-Pq9zytI(n0.getContentClipBounds().getSize-NH-jbRc(), layoutDirection0, e0));
        }
        n0.setPathsDirty(false);
    }

    public static final U0 access$getUpdatedContentClipPath(RenderNodeImpl renderNodeImpl0, n n0, LayoutDirection layoutDirection0, e e0) {
        renderNodeImpl0.getClass();
        if(n0.getPathsDirty()) {
            RenderNodeImpl.a(n0, layoutDirection0, e0);
        }
        return n0.getContentClipPath();
    }

    public static final U0 access$getUpdatedPath(RenderNodeImpl renderNodeImpl0, n n0, LayoutDirection layoutDirection0, e e0) {
        renderNodeImpl0.getClass();
        if(n0.getPathsDirty()) {
            RenderNodeImpl.a(n0, layoutDirection0, e0);
        }
        return n0.getPath();
    }

    @Override  // dev.chrisbanes.haze.a
    public void draw(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        if(this.b.isEmpty()) {
            ((Y)f0).drawContent();
            return;
        }
        Y y0 = (Y)f0;
        int v = (int)O.r.getWidth-impl(y0.getSize-NH-jbRc());
        int v1 = (int)O.r.getHeight-impl(y0.getSize-NH-jbRc());
        s.n(this.c, v, v1);
        RenderNode renderNode0 = this.c;
        try {
            RecordingCanvas recordingCanvas0 = renderNode0.beginRecording();
            A.checkNotNullExpressionValue(recordingCanvas0, "beginRecording(...)");
            LayoutDirection layoutDirection0 = y0.getLayoutDirection();
            T t0 = androidx.compose.ui.graphics.e.Canvas(recordingCanvas0);
            long v2 = y0.getSize-NH-jbRc();
            e e0 = ((b)y0.getDrawContext()).getDensity();
            LayoutDirection layoutDirection1 = ((b)y0.getDrawContext()).getLayoutDirection();
            T t1 = ((b)y0.getDrawContext()).getCanvas();
            long v3 = ((b)y0.getDrawContext()).getSize-NH-jbRc();
            b b0 = (b)y0.getDrawContext();
            b0.setDensity(y0);
            b0.setLayoutDirection(layoutDirection0);
            b0.setCanvas(t0);
            b0.setSize-uvyYCjk(v2);
            t0.save();
            y0.drawContent();
            t0.restore();
            b b1 = (b)y0.getDrawContext();
            b1.setDensity(e0);
            b1.setLayoutDirection(layoutDirection1);
            b1.setCanvas(t1);
            b1.setSize-uvyYCjk(v3);
        }
        catch(Throwable throwable0) {
            renderNode0.endRecording();
            throw throwable0;
        }
        renderNode0.endRecording();
        for(Object object0: this.b) {
            n n0 = (n)object0;
            if(n0.getRenderNodeDirty()) {
                s.n(n0.getRenderNode(), ((int)n0.getBounds().getWidth()), ((int)n0.getBounds().getHeight()));
                n0.getRenderNode().setTranslationX(n0.getBounds().getLeft());
                n0.getRenderNode().setTranslationY(n0.getBounds().getTop());
                n0.setRenderNodeDirty(false);
            }
            if(n0.getRenderEffectDirty()) {
                RenderNode renderNode1 = n0.getRenderNode();
                RenderEffect renderEffect0 = RenderEffect.createBlurEffect(n0.getBlurRadiusPx(), n0.getBlurRadiusPx(), Shader.TileMode.CLAMP);
                A.checkNotNullExpressionValue(renderEffect0, "createBlurEffect(...)");
                float f1 = n0.getNoiseFactor();
                if(f1 >= 0.005f) {
                    o o0 = this.d;
                    Bitmap bitmap0 = (Bitmap)o0.get(f1);
                    if(bitmap0 == null) {
                        Bitmap bitmap1 = BitmapFactory.decodeResource(this.a.getResources(), m.haze_noise);
                        A.checkNotNullExpressionValue(bitmap1, "decodeResource(...)");
                        bitmap0 = dev.chrisbanes.haze.b.access$withAlpha(bitmap1, f1);
                        o0.put(f1, bitmap0);
                    }
                    renderEffect0 = RenderEffect.createBlendModeEffect(RenderEffect.createShaderEffect(new BitmapShader(bitmap0, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)), renderEffect0, BlendMode.DST_ATOP);
                    A.checkNotNull(renderEffect0);
                }
                long v4 = n0.getTint-0d7_KjU();
                if(b0.getAlpha-impl(v4) >= 0.005f) {
                    androidx.compose.ui.graphics.a.h();
                    renderEffect0 = RenderEffect.createColorFilterEffect(androidx.compose.ui.graphics.a.f(e0.toArgb-8_81llA(v4), BlendMode.SRC_OVER), renderEffect0);
                    A.checkNotNull(renderEffect0);
                }
                renderNode1.setRenderEffect(renderEffect0);
                n0.setRenderEffectDirty(false);
            }
        }
        T t2 = ((b)y0.getDrawContext()).getCanvas();
        try {
            t2.save();
            for(Object object1: this.b) {
                dev.chrisbanes.haze.b.access$clipShape-SI_Vg3w(t2, ((n)object1).getShape(), ((n)object1).getContentClipBounds(), Z.Companion.getDifference-rtfAjoo(), new U7.a(((n)object1), y0) {
                    final n $effect;
                    final f $this_draw;

                    {
                        RenderNodeImpl.this = renderNodeImpl0;
                        this.$effect = n0;
                        this.$this_draw = f0;
                        super(0);
                    }

                    public final U0 invoke() {
                        LayoutDirection layoutDirection0 = ((Y)this.$this_draw).getLayoutDirection();
                        e e0 = ((b)((Y)this.$this_draw).getDrawContext()).getDensity();
                        return RenderNodeImpl.access$getUpdatedContentClipPath(RenderNodeImpl.this, this.$effect, layoutDirection0, e0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
            }
            androidx.compose.ui.graphics.e.getNativeCanvas(t2).drawRenderNode(this.c);
        }
        catch(Throwable throwable1) {
            t2.restore();
            throw throwable1;
        }
        t2.restore();
        for(Object object2: this.b) {
            n n1 = (n)object2;
            RenderNode renderNode2 = n1.getRenderNode();
            try {
                RecordingCanvas recordingCanvas1 = renderNode2.beginRecording();
                A.checkNotNullExpressionValue(recordingCanvas1, "beginRecording(...)");
                recordingCanvas1.translate(-n1.getBounds().getLeft(), -n1.getBounds().getTop());
                l l0 = n1.getBounds();
                float f2 = n1.getBlurRadiusPx();
                recordingCanvas1.clipRect(l0.component1() - f2, l0.component2() - f2, l0.component3() + f2, l0.component4() + f2);
                recordingCanvas1.drawRenderNode(this.c);
            }
            catch(Throwable throwable2) {
                renderNode2.endRecording();
                throw throwable2;
            }
            renderNode2.endRecording();
            T t3 = ((b)y0.getDrawContext()).getCanvas();
            try {
                t3.save();
                dev.chrisbanes.haze.RenderNodeImpl.draw.4.1.1 renderNodeImpl$draw$4$1$10 = new U7.a(n1, y0) {
                    final n $effect;
                    final f $this_draw;

                    {
                        RenderNodeImpl.this = renderNodeImpl0;
                        this.$effect = n0;
                        this.$this_draw = f0;
                        super(0);
                    }

                    public final U0 invoke() {
                        LayoutDirection layoutDirection0 = ((Y)this.$this_draw).getLayoutDirection();
                        e e0 = ((b)((Y)this.$this_draw).getDrawContext()).getDensity();
                        return RenderNodeImpl.access$getUpdatedPath(RenderNodeImpl.this, this.$effect, layoutDirection0, e0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                dev.chrisbanes.haze.b.a(t3, n1.getShape(), n1.getBounds(), Z.Companion.getIntersect-rtfAjoo(), renderNodeImpl$draw$4$1$10);
                androidx.compose.ui.graphics.e.getNativeCanvas(t3).drawRenderNode(n1.getRenderNode());
            }
            catch(Throwable throwable3) {
                t3.restore();
                throw throwable3;
            }
            t3.restore();
        }
    }

    public final RenderNode getContentNode() {
        return this.c;
    }

    public final K getNoiseTextureCache() {
        return this.d;
    }

    @Override  // dev.chrisbanes.haze.a
    public boolean update-38CYSgM(h h0, j j0, long v, e e0, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "defaultStyle");
        A.checkNotNullParameter(e0, "density");
        A.checkNotNullParameter(layoutDirection0, "layoutDirection");
        boolean z = this.b.isEmpty();
        Iterable iterable0 = this.b;
        HashMap hashMap0 = new HashMap();
        for(Object object0: iterable0) {
            hashMap0.put(((n)object0).getArea(), object0);
        }
        this.b = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(s0.asSequence(h0.getAreas()), dev.chrisbanes.haze.RenderNodeImpl.update.1.INSTANCE), new U7.l() {
            final HashMap $currentEffects;

            {
                this.$currentEffects = hashMap0;
                super(1);
            }

            public final n invoke(c c0) {
                A.checkNotNullParameter(c0, "area");
                n n0 = (n)this.$currentEffects.remove(c0);
                return n0 == null ? new n(c0, dev.chrisbanes.haze.l.acquireOrCreate(dev.chrisbanes.haze.b.access$getPathPool()), dev.chrisbanes.haze.l.acquireOrCreate(dev.chrisbanes.haze.b.access$getPathPool()), null, null, null, 0.0f, 0.0f, 0L, null, false, false, false, 0x1FF8, null) : n0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }));
        for(Object object1: hashMap0.entrySet()) {
            n n0 = (n)((Map.Entry)object1).getValue();
            dev.chrisbanes.haze.l.releasePath(dev.chrisbanes.haze.b.access$getPathPool(), n0.getPath());
            dev.chrisbanes.haze.l.releasePath(dev.chrisbanes.haze.b.access$getPathPool(), n0.getContentClipPath());
        }
        hashMap0.clear();
        Iterable iterable1 = this.b;
        if(iterable1 instanceof Collection && ((Collection)iterable1).isEmpty()) {
            return this.b.isEmpty() != z;
        }
        int v1 = 0;
        for(Object object2: iterable1) {
            n n1 = (n)object2;
            l l0 = dev.chrisbanes.haze.f.boundsInLocal-Uv8p0NA(n1.getArea(), v);
            if(l0 == null) {
                l0 = l.Companion.getZero();
            }
            j j1 = dev.chrisbanes.haze.f.resolveStyle(j0, n1.getArea().getStyle());
            float f = e0.toPx-0680j_4(j1.getBlurRadius-D9Ej5fM());
            float f1 = j1.getNoiseFactor();
            long v2 = j1.getTint-0d7_KjU();
            w1 w10 = n1.getArea().getShape();
            if(!n1.getRenderEffectDirty()) {
                n1.setRenderEffectDirty(n1.getBlurRadiusPx() != f || !b0.equals-impl0(n1.getTint-0d7_KjU(), v2) || n1.getNoiseFactor() != f1);
            }
            if(!n1.getRenderNodeDirty()) {
                n1.setRenderNodeDirty(!A.areEqual(n1.getBounds(), l0) || !n1.getRenderNode().hasDisplayList());
            }
            if(!n1.getPathsDirty()) {
                n1.setPathsDirty(!O.r.equals-impl0(n1.getBounds().getSize-NH-jbRc(), l0.getSize-NH-jbRc()) || !A.areEqual(n1.getShape(), w10) || ((r)n1.getPath()).isEmpty());
            }
            n1.setBounds(l0);
            if(!l0.isEmpty()) {
                l l1 = l0.deflate(2.0f);
                if(l1.getWidth() < 0.0f || l1.getHeight() < 0.0f) {
                    l1 = null;
                }
                l0 = l1 == null ? l.Companion.getZero() : l1;
            }
            n1.setContentClipBounds(l0);
            n1.setBlurRadiusPx(f);
            n1.setNoiseFactor(f1);
            n1.setShape(w10);
            n1.setTint-8_81llA(v2);
            if(n1.getRenderEffectDirty() || n1.getRenderNodeDirty() || n1.getPathsDirty()) {
                ++v1;
                if(v1 < 0) {
                    h0.throwCountOverflow();
                }
            }
        }
        return v1 > 0 || this.b.isEmpty() != z;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldev/chrisbanes/haze/c;", "it", "", "invoke", "(Ldev/chrisbanes/haze/c;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class dev.chrisbanes.haze.RenderNodeImpl.update.1 extends Lambda implements U7.l {
            public static final dev.chrisbanes.haze.RenderNodeImpl.update.1 INSTANCE;

            static {
                dev.chrisbanes.haze.RenderNodeImpl.update.1.INSTANCE = new dev.chrisbanes.haze.RenderNodeImpl.update.1();
            }

            public dev.chrisbanes.haze.RenderNodeImpl.update.1() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(c0.isValid());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }
}

