package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import O.r;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.Arrangement.Absolute;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.text.Handle;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.a;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.C0;
import androidx.compose.ui.graphics.D0;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.u;
import com.google.common.base.z;
import g0.q;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class AndroidSelectionHandles_androidKt {
    public static final void HandlePopup(k k0, g g0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(476043083);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(k0) : ((s)o1).changedInstance(k0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(g0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        int v2 = 0;
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 14) == 4 || (v1 & 8) != 0 && ((s)o1).changed(k0)) {
                v2 = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | v2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new f(g0, k0);
                ((s)o1).updateRememberedValue(object0);
            }
            AndroidPopup_androidKt.Popup(((f)object0), null, new u(false, false, false, null, true, false, 15, null), p0, ((s)o1), v1 << 3 & 0x1C00 | 0x180, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(k0, g0, p0, v) {
                final int $$changed;
                final p $content;
                final g $handleReferencePoint;
                final k $positionProvider;

                {
                    this.$positionProvider = k0;
                    this.$handleReferencePoint = g0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidSelectionHandles_androidKt.HandlePopup(this.$positionProvider, this.$handleReferencePoint, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SelectionHandle-pzduO1o(k k0, boolean z, ResolvedTextDirection resolvedTextDirection0, boolean z1, long v, w w0, o o0, int v1, int v2) {
        int v5;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-843755800);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((v1 & 8) == 0 ? ((s)o1).changed(k0) : ((s)o1).changedInstance(k0)) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(resolvedTextDirection0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x4000 : 0x2000;
            }
            else {
                v4 = v;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
            }
            else if((v2 & 16) != 0) {
                v4 = q.Companion.getUnspecified-MYxV2XQ();
                v3 &= 0xFFFF1FFF;
            }
            ((s)o1).endDefaults();
            boolean z2 = y.isLeftSelectionHandle(z, resolvedTextDirection0, z1);
            g g0 = z2 ? a.INSTANCE.getTopRight() : a.INSTANCE.getTopLeft();
            int v6 = (v3 & 14) == 4 || (v3 & 8) != 0 && ((s)o1).changedInstance(k0) ? 1 : 0;
            boolean z3 = ((s)o1).changed(z2);
            Object object0 = ((s)o1).rememberedValue();
            if((((v3 & 0x70) == 0x20 ? 1 : 0) | v6 | z3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(k0, z, z2) {
                    final boolean $isLeft;
                    final boolean $isStartHandle;
                    final k $offsetProvider;

                    {
                        this.$offsetProvider = k0;
                        this.$isStartHandle = z;
                        this.$isLeft = z1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        long v = this.$offsetProvider.provide-F1C5BW0();
                        ((androidx.compose.ui.semantics.o)w0).set(y.getSelectionHandleInfoKey(), new x((this.$isStartHandle ? Handle.SelectionStart : Handle.SelectionEnd), v, (this.$isLeft ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right), j.isSpecified-k-4lQ0M(v), null));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null);
            AndroidSelectionHandles_androidKt.HandlePopup(k0, g0, b.rememberComposableLambda(0x10B320D1, true, new p(((F1)((s)o1).consume(CompositionLocalsKt.getLocalViewConfiguration())), v4, z2, w1, k0) {
                final boolean $isLeft;
                final long $minTouchTargetSize;
                final k $offsetProvider;
                final w $semanticsModifier;
                final F1 $viewConfiguration;

                {
                    this.$viewConfiguration = f10;
                    this.$minTouchTargetSize = v;
                    this.$isLeft = z;
                    this.$semanticsModifier = w0;
                    this.$offsetProvider = k0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalViewConfiguration().provides(this.$viewConfiguration), b.rememberComposableLambda(0xAAFA5591, true, new p(this.$isLeft, this.$semanticsModifier, this.$offsetProvider) {
                        final boolean $isLeft;
                        final long $minTouchTargetSize;
                        final k $offsetProvider;
                        final w $semanticsModifier;

                        {
                            this.$minTouchTargetSize = v;
                            this.$isLeft = z;
                            this.$semanticsModifier = w0;
                            this.$offsetProvider = k0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            if(Long.compare(this.$minTouchTargetSize, 0x7FC000007FC00000L) != 0) {
                                ((s)o0).startReplaceGroup(0xCE114C68);
                                w w0 = SizeKt.requiredSizeIn-qDBjuR0$default(this.$semanticsModifier, q.getWidth-D9Ej5fM(this.$minTouchTargetSize), q.getHeight-D9Ej5fM(this.$minTouchTargetSize), 0.0f, 0.0f, 12, null);
                                k k0 = this.$offsetProvider;
                                boolean z = this.$isLeft;
                                n0 n00 = W0.rowMeasurePolicy((this.$isLeft ? Arrangement.Absolute.INSTANCE.getRight() : Arrangement.Absolute.INSTANCE.getLeft()), g.Companion.getTop(), ((s)o0), 0);
                                int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o0), 0);
                                F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                w w1 = n.materializeModifier(((s)o0), w0);
                                androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                                U7.a a0 = f1.getConstructor();
                                if(((s)o0).getApplier() == null) {
                                    androidx.compose.runtime.k.invalidApplier();
                                }
                                ((s)o0).startReusableNode();
                                if(((s)o0).getInserting()) {
                                    ((s)o0).createNode(a0);
                                }
                                else {
                                    ((s)o0).useNode();
                                }
                                o o1 = Updater.constructor-impl(((s)o0));
                                p p0 = z.e(f1, o1, n00, o1, f0);
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p0);
                                }
                                Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                                t t0 = w.Companion;
                                boolean z1 = ((s)o0).changedInstance(k0);
                                Object object0 = ((s)o0).rememberedValue();
                                if(z1 || object0 == o.Companion.getEmpty()) {
                                    object0 = new U7.a() {
                                        final k $offsetProvider;

                                        {
                                            this.$offsetProvider = k0;
                                            super(0);
                                        }

                                        public final Boolean invoke() {
                                            return Boolean.valueOf(j.isSpecified-k-4lQ0M(this.$offsetProvider.provide-F1C5BW0()));
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    };
                                    ((s)o0).updateRememberedValue(object0);
                                }
                                AndroidSelectionHandles_androidKt.SelectionHandleIcon(t0, ((U7.a)object0), z, ((s)o0), 6);
                                ((s)o0).endNode();
                                ((s)o0).endReplaceGroup();
                                return;
                            }
                            ((s)o0).startReplaceGroup(0xCE1E6B10);
                            w w2 = this.$semanticsModifier;
                            boolean z2 = ((s)o0).changedInstance(this.$offsetProvider);
                            k k1 = this.$offsetProvider;
                            Object object1 = ((s)o0).rememberedValue();
                            if(z2 || object1 == o.Companion.getEmpty()) {
                                object1 = new U7.a() {
                                    final k $offsetProvider;

                                    {
                                        this.$offsetProvider = k0;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        return Boolean.valueOf(j.isSpecified-k-4lQ0M(this.$offsetProvider.provide-F1C5BW0()));
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                };
                                ((s)o0).updateRememberedValue(object1);
                            }
                            AndroidSelectionHandles_androidKt.SelectionHandleIcon(w2, ((U7.a)object1), this.$isLeft, ((s)o0), 0);
                            ((s)o0).endReplaceGroup();
                        }
                    }, o0, 54), o0, a1.$stable | 0x30);
                }
            }, ((s)o1), 54), ((s)o1), v3 & 14 | 0x180);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(k0, z, resolvedTextDirection0, z1, v4, w0, v1, v2) {
                final int $$changed;
                final int $$default;
                final ResolvedTextDirection $direction;
                final boolean $handlesCrossed;
                final boolean $isStartHandle;
                final long $minTouchTargetSize;
                final w $modifier;
                final k $offsetProvider;

                {
                    this.$offsetProvider = k0;
                    this.$isStartHandle = z;
                    this.$direction = resolvedTextDirection0;
                    this.$handlesCrossed = z1;
                    this.$minTouchTargetSize = v;
                    this.$modifier = w0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidSelectionHandles_androidKt.SelectionHandle-pzduO1o(this.$offsetProvider, this.$isStartHandle, this.$direction, this.$handlesCrossed, this.$minTouchTargetSize, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SelectionHandleIcon(w w0, U7.a a0, boolean z, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7DDD909A);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            i1.Spacer(AndroidSelectionHandles_androidKt.drawSelectionHandle(SizeKt.size-VpY3zN4(w0, y.getHandleWidth(), y.getHandleHeight()), a0, z), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, a0, z, v) {
                final int $$changed;
                final U7.a $iconVisible;
                final boolean $isLeft;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$iconVisible = a0;
                    this.$isLeft = z;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidSelectionHandles_androidKt.SelectionHandleIcon(this.$modifier, this.$iconVisible, this.$isLeft, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final A0 createHandleImage(CacheDrawScope cacheDrawScope0, float f) {
        int v = ((int)(((float)Math.ceil(f)))) * 2;
        e e0 = e.INSTANCE;
        A0 a00 = e0.getImageBitmap();
        T t0 = e0.getCanvas();
        c c0 = e0.getCanvasDrawScope();
        if(a00 == null || t0 == null || v > ((androidx.compose.ui.graphics.l)a00).getWidth() || v > ((androidx.compose.ui.graphics.l)a00).getHeight()) {
            a00 = D0.ImageBitmap-x__-hDU$default(v, v, C0.Companion.getAlpha8-_sVssgQ(), false, null, 24, null);
            e0.setImageBitmap(a00);
            t0 = V.Canvas(a00);
            e0.setCanvas(t0);
        }
        if(c0 == null) {
            c0 = new c();
            e0.setCanvasDrawScope(c0);
        }
        LayoutDirection layoutDirection0 = cacheDrawScope0.getLayoutDirection();
        long v1 = O.s.Size(((androidx.compose.ui.graphics.l)a00).getWidth(), ((androidx.compose.ui.graphics.l)a00).getHeight());
        androidx.compose.ui.graphics.drawscope.a a0 = c0.getDrawParams();
        androidx.compose.ui.graphics.drawscope.a a1 = c0.getDrawParams();
        a1.setDensity(cacheDrawScope0);
        a1.setLayoutDirection(layoutDirection0);
        a1.setCanvas(t0);
        a1.setSize-uvyYCjk(v1);
        t0.save();
        DrawScope.drawRect-n-J9OG0$default(c0, b0.Companion.getBlack-0d7_KjU(), 0L, c0.getSize-NH-jbRc(), 0.0f, null, null, K.Companion.getClear-0nO6VwU(), 58, null);
        DrawScope.drawRect-n-J9OG0$default(c0, e0.Color(0xFF000000L), i.Companion.getZero-F1C5BW0(), O.s.Size(f, f), 0.0f, null, null, 0, 120, null);
        DrawScope.drawCircle-VaOC9Bg$default(c0, e0.Color(0xFF000000L), f, j.Offset(f, f), 0.0f, null, null, 0, 120, null);
        t0.restore();
        androidx.compose.ui.graphics.drawscope.a a2 = c0.getDrawParams();
        a2.setDensity(a0.component1());
        a2.setLayoutDirection(a0.component2());
        a2.setCanvas(a0.component3());
        a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
        return (androidx.compose.ui.graphics.l)a00;
    }

    public static final w drawSelectionHandle(w w0, U7.a a0, boolean z) {
        return n.composed$default(w0, null, new U7.q(a0, z) {
            final U7.a $iconVisible;
            final boolean $isLeft;

            {
                this.$iconVisible = a0;
                this.$isLeft = z;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xF44568FA);
                long v1 = ((W)((s)o0).consume(X.getLocalTextSelectionColors())).getHandleColor-0d7_KjU();
                boolean z = ((s)o0).changed(v1);
                boolean z1 = ((s)o0).changed(this.$iconVisible);
                boolean z2 = ((s)o0).changed(this.$isLeft);
                U7.a a0 = this.$iconVisible;
                boolean z3 = this.$isLeft;
                Object object0 = ((s)o0).rememberedValue();
                if((z | z1 | z2) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(a0, z3) {
                        final long $handleColor;
                        final U7.a $iconVisible;
                        final boolean $isLeft;

                        {
                            this.$handleColor = v;
                            this.$iconVisible = a0;
                            this.$isLeft = z;
                            super(1);
                        }

                        public final androidx.compose.ui.draw.j invoke(CacheDrawScope cacheDrawScope0) {
                            A0 a00 = AndroidSelectionHandles_androidKt.createHandleImage(cacheDrawScope0, r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc()) / 2.0f);
                            d0 d00 = c0.tint-xETnrds$default(d0.Companion, this.$handleColor, 0, 2, null);
                            return cacheDrawScope0.onDrawWithContent(new l(this.$isLeft, a00, d00) {
                                final d0 $colorFilter;
                                final A0 $handleImage;
                                final U7.a $iconVisible;
                                final boolean $isLeft;

                                {
                                    this.$iconVisible = a0;
                                    this.$isLeft = z;
                                    this.$handleImage = a00;
                                    this.$colorFilter = d00;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                                    Y y0 = (Y)f0;
                                    y0.drawContent();
                                    if(!((Boolean)this.$iconVisible.invoke()).booleanValue()) {
                                        return;
                                    }
                                    if(this.$isLeft) {
                                        long v = y0.getCenter-F1C5BW0();
                                        androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)y0.getDrawContext();
                                        long v1 = b0.getSize-NH-jbRc();
                                        b0.getCanvas().save();
                                        try {
                                            ((d)b0.getTransform()).scale-0AR0LA0(-1.0f, 1.0f, v);
                                            DrawScope.drawImage-gbVJVH8$default(y0, this.$handleImage, 0L, 0.0f, null, this.$colorFilter, 0, 46, null);
                                        }
                                        catch(Throwable throwable0) {
                                            B.e.A(b0, v1);
                                            throw throwable0;
                                        }
                                        B.e.A(b0, v1);
                                        return;
                                    }
                                    DrawScope.drawImage-gbVJVH8$default(y0, this.$handleImage, 0L, 0.0f, null, this.$colorFilter, 0, 46, null);
                                }
                            });
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((CacheDrawScope)object0));
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = androidx.compose.ui.draw.i.drawWithCache(w0, ((l)object0));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null);
    }
}

