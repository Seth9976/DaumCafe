package androidx.compose.material3.carousel;

import U7.a;
import U7.p;
import U7.q;
import U7.r;
import W7.d;
import Z7.B;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.u;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import g0.e;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class CarouselKt {
    public static final void Carousel-V-95POc(o o0, Orientation orientation0, p p0, O0 o00, int v, w w0, float f, V v1, r r0, androidx.compose.runtime.o o1, int v2, int v3) {
        w w2;
        int v8;
        boolean z;
        s s0;
        int v6;
        V v5;
        float f1;
        w w1;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-2035733443);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o2).changedInstance(o0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o2).changed(orientation0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(o00) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            w1 = w0;
        }
        else if((0x30000 & v2) == 0) {
            w1 = w0;
            v4 |= (((s)o2).changed(w1) ? 0x20000 : 0x10000);
        }
        else {
            w1 = w0;
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
            f1 = f;
        }
        else if((0x180000 & v2) == 0) {
            f1 = f;
            v4 |= (((s)o2).changed(f1) ? 0x100000 : 0x80000);
        }
        else {
            f1 = f;
        }
        if((0xC00000 & v2) == 0) {
            if((v3 & 0x80) == 0) {
                v5 = v1;
                v6 = ((s)o2).changed(v5) ? 0x800000 : 0x400000;
            }
            else {
                v5 = v1;
                v6 = 0x400000;
            }
            v4 |= v6;
        }
        else {
            v5 = v1;
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v4 |= (((s)o2).changedInstance(r0) ? 0x4000000 : 0x2000000);
        }
        int v7 = v4;
        if((v7 & 0x2492493) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v3 & 0x20) == 0 ? w1 : w.Companion;
                if((v3 & 0x40) != 0) {
                    f1 = 0.0f;
                }
                if((v3 & 0x80) == 0) {
                    s0 = (s)o2;
                    z = false;
                }
                else {
                    s0 = (s)o2;
                    z = false;
                    V v9 = g.INSTANCE.singleAdvanceFlingBehavior(o0, null, ((s)o2), v7 & 14 | 0x180, 2);
                    v7 &= 0xFE3FFFFF;
                    v5 = v9;
                }
                v8 = v7;
                w1 = w3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                s0 = (s)o2;
                z = false;
                v8 = v7;
            }
            s0.endDefaults();
            s0.startReplaceGroup(0x11A20459);
            Orientation orientation1 = Orientation.Vertical;
            float f2 = orientation0 == orientation1 ? o00.calculateTopPadding-D9Ej5fM() : PaddingKt.calculateStartPadding(o00, ((LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection())));
            s0.endReplaceGroup();
            float f3 = ((e)s0.consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f2);
            s0.startReplaceGroup(0xDCF9AF81);
            float f4 = orientation0 == orientation1 ? o00.calculateBottomPadding-D9Ej5fM() : PaddingKt.calculateEndPadding(o00, ((LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection())));
            s0.endReplaceGroup();
            float f5 = ((e)s0.consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(f4);
            if((v8 & 0x380) == 0x100) {
                z = true;
            }
            Object object0 = s0.rememberedValue();
            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new m(p0, f3, f5);
                s0.updateRememberedValue(object0);
            }
            androidx.compose.foundation.gestures.snapping.p p1 = x.KeylineSnapPosition(((m)object0));
            if(orientation0 == Orientation.Horizontal) {
                s0.startReplaceGroup(0x9F85505C);
                PagerKt.HorizontalPager-oI3XNZo(o0.getPagerState$material3_release(), w1, PaddingKt.PaddingValues-a9UjIt4$default(0.0f, o00.calculateTopPadding-D9Ej5fM(), 0.0f, o00.calculateBottomPadding-D9Ej5fM(), 5, null), ((m)object0), v, f1, null, v5, false, false, null, null, p1, b.rememberComposableLambda(0x28F47C20, true, new r(o0, ((m)object0), r0) {
                    final r $content;
                    final m $pageSize;
                    final o $state;

                    {
                        this.$state = o0;
                        this.$pageSize = m0;
                        this.$content = r0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((u)object0), ((Number)object1).intValue(), ((androidx.compose.runtime.o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(u u0, int v, androidx.compose.runtime.o o0, int v1) {
                        s s0 = (s)o0;
                        Object object0 = s0.rememberedValue();
                        n n0 = androidx.compose.runtime.o.Companion;
                        if(object0 == n0.getEmpty()) {
                            object0 = new i();
                            s0.updateRememberedValue(object0);
                        }
                        Object object1 = s0.rememberedValue();
                        if(object1 == n0.getEmpty()) {
                            object1 = new CarouselItemScopeImpl(((i)object0));
                            s0.updateRememberedValue(object1);
                        }
                        Object object2 = s0.rememberedValue();
                        if(object2 == n0.getEmpty()) {
                            object2 = new k(((i)object0));
                            s0.updateRememberedValue(object2);
                        }
                        t t0 = w.Companion;
                        o o1 = this.$state;
                        boolean z = s0.changed(this.$pageSize);
                        m m0 = this.$pageSize;
                        Object object3 = s0.rememberedValue();
                        if(z || object3 == n0.getEmpty()) {
                            object3 = new a() {
                                final m $pageSize;

                                {
                                    this.$pageSize = m0;
                                    super(0);
                                }

                                public final A invoke() {
                                    return this.$pageSize.getStrategy();
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            };
                            s0.updateRememberedValue(object3);
                        }
                        w w0 = CarouselKt.carouselItem(t0, v, o1, ((a)object3), ((i)object0), ((k)object2));
                        r r0 = this.$content;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                        F f0 = s0.getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(s0.getApplier() == null) {
                            androidx.compose.runtime.k.invalidApplier();
                        }
                        s0.startReusableNode();
                        if(s0.getInserting()) {
                            s0.createNode(a0);
                        }
                        else {
                            s0.useNode();
                        }
                        p p0 = z.e(f1, s0, n00, s0, f0);
                        if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v2)) {
                            z.w(v2, s0, v2, p0);
                        }
                        r0.invoke(((CarouselItemScopeImpl)object1), B.e.g(f1, s0, w1, v), s0, ((int)(v1 & 0x70)));
                        s0.endNode();
                    }
                }, s0, 54), s0, v8 >> 12 & 0x70 | 0xE000 & v8 | v8 >> 3 & 0x70000 | v8 & 0x1C00000, 0xC00, 0xF40);
            }
            else if(orientation0 == orientation1) {
                s0.startReplaceGroup(0x9F9F2968);
                PagerKt.VerticalPager-oI3XNZo(o0.getPagerState$material3_release(), w1, PaddingKt.PaddingValues-a9UjIt4$default(PaddingKt.calculateStartPadding(o00, ((LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection()))), 0.0f, PaddingKt.calculateEndPadding(o00, ((LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection()))), 0.0f, 10, null), ((m)object0), v, f1, null, v5, false, false, null, null, p1, b.rememberComposableLambda(-817308503, true, new r(o0, ((m)object0), r0) {
                    final r $content;
                    final m $pageSize;
                    final o $state;

                    {
                        this.$state = o0;
                        this.$pageSize = m0;
                        this.$content = r0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((u)object0), ((Number)object1).intValue(), ((androidx.compose.runtime.o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(u u0, int v, androidx.compose.runtime.o o0, int v1) {
                        s s0 = (s)o0;
                        Object object0 = s0.rememberedValue();
                        n n0 = androidx.compose.runtime.o.Companion;
                        if(object0 == n0.getEmpty()) {
                            object0 = new i();
                            s0.updateRememberedValue(object0);
                        }
                        Object object1 = s0.rememberedValue();
                        if(object1 == n0.getEmpty()) {
                            object1 = new CarouselItemScopeImpl(((i)object0));
                            s0.updateRememberedValue(object1);
                        }
                        Object object2 = s0.rememberedValue();
                        if(object2 == n0.getEmpty()) {
                            object2 = new l(((i)object0));
                            s0.updateRememberedValue(object2);
                        }
                        t t0 = w.Companion;
                        o o1 = this.$state;
                        boolean z = s0.changed(this.$pageSize);
                        m m0 = this.$pageSize;
                        Object object3 = s0.rememberedValue();
                        if(z || object3 == n0.getEmpty()) {
                            object3 = new a() {
                                final m $pageSize;

                                {
                                    this.$pageSize = m0;
                                    super(0);
                                }

                                public final A invoke() {
                                    return this.$pageSize.getStrategy();
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke();
                                }
                            };
                            s0.updateRememberedValue(object3);
                        }
                        w w0 = CarouselKt.carouselItem(t0, v, o1, ((a)object3), ((i)object0), ((l)object2));
                        r r0 = this.$content;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                        F f0 = s0.getCurrentCompositionLocalMap();
                        w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(s0.getApplier() == null) {
                            androidx.compose.runtime.k.invalidApplier();
                        }
                        s0.startReusableNode();
                        if(s0.getInserting()) {
                            s0.createNode(a0);
                        }
                        else {
                            s0.useNode();
                        }
                        p p0 = z.e(f1, s0, n00, s0, f0);
                        if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v2)) {
                            z.w(v2, s0, v2, p0);
                        }
                        r0.invoke(((CarouselItemScopeImpl)object1), B.e.g(f1, s0, w1, v), s0, ((int)(v1 & 0x70)));
                        s0.endNode();
                    }
                }, s0, 54), s0, v8 >> 12 & 0x70 | 0xE000 & v8 | v8 >> 3 & 0x70000 | v8 & 0x1C00000, 0xC00, 0xF40);
            }
            else {
                s0.startReplaceGroup(0x9FB84057);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        w2 = w1;
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(o0, orientation0, p0, o00, v, w2, f1, v5, r0, v2, v3) {
                final int $$changed;
                final int $$default;
                final r $content;
                final O0 $contentPadding;
                final V $flingBehavior;
                final float $itemSpacing;
                final p $keylineList;
                final int $maxNonFocalVisibleItemCount;
                final w $modifier;
                final Orientation $orientation;
                final o $state;

                {
                    this.$state = o0;
                    this.$orientation = orientation0;
                    this.$keylineList = p0;
                    this.$contentPadding = o00;
                    this.$maxNonFocalVisibleItemCount = v;
                    this.$modifier = w0;
                    this.$itemSpacing = f;
                    this.$flingBehavior = v1;
                    this.$content = r0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CarouselKt.Carousel-V-95POc(this.$state, this.$orientation, this.$keylineList, this.$contentPadding, this.$maxNonFocalVisibleItemCount, this.$modifier, this.$itemSpacing, this.$flingBehavior, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void HorizontalMultiBrowseCarousel-zCIJ0Nk(o o0, float f, w w0, float f1, V v0, float f2, float f3, O0 o00, r r0, androidx.compose.runtime.o o1, int v1, int v2) {
        V v7;
        O0 o01;
        float f7;
        float f6;
        w w1;
        s s0;
        O0 o02;
        float f8;
        w w2;
        int v8;
        float f5;
        float f4;
        int v5;
        V v4;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1825706865);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o2).changedInstance(o0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changed(f) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o2).changed(f1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                v4 = v0;
                v5 = ((s)o2).changed(v4) ? 0x4000 : 0x2000;
            }
            else {
                v4 = v0;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            v4 = v0;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            f4 = f2;
        }
        else if((0x30000 & v1) == 0) {
            f4 = f2;
            v3 |= (((s)o2).changed(f4) ? 0x20000 : 0x10000);
        }
        else {
            f4 = f2;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
            f5 = f3;
        }
        else if((v1 & 0x180000) == 0) {
            f5 = f3;
            v3 |= (((s)o2).changed(f5) ? 0x100000 : 0x80000);
        }
        else {
            f5 = f3;
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o2).changedInstance(r0) ? 0x4000000 : 0x2000000);
        }
        int v6 = v3;
        if((0x2492493 & v6) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                f8 = (v2 & 8) == 0 ? f1 : 0.0f;
                if((v2 & 16) == 0) {
                    s0 = (s)o2;
                    v8 = v2 & 0x80;
                }
                else {
                    s0 = (s)o2;
                    v8 = v2 & 0x80;
                    V v9 = g.INSTANCE.singleAdvanceFlingBehavior(o0, null, ((s)o2), v6 & 14 | 0x180, 2);
                    v6 &= 0xFFFF1FFF;
                    v4 = v9;
                }
                if((v2 & 0x20) != 0) {
                    f4 = g.INSTANCE.getMinSmallItemSize-D9Ej5fM$material3_release();
                }
                if((v2 & 0x40) != 0) {
                    f5 = g.INSTANCE.getMaxSmallItemSize-D9Ej5fM$material3_release();
                }
                o02 = v8 == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v6 &= 0xFFFF1FFF;
                }
                w2 = w0;
                f8 = f1;
                o02 = o00;
                s0 = (s)o2;
            }
            s0.endDefaults();
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            Orientation orientation0 = Orientation.Horizontal;
            boolean z = s0.changed(e0);
            int v10 = 1;
            boolean z1 = s0.changedInstance(o0);
            if((0x380000 & v6) != 0x100000) {
                v10 = 0;
            }
            Object object0 = s0.rememberedValue();
            if((z | (v6 & 0x70) == 0x20 | z1 | ((v6 & 0x70000) == 0x20000 ? 1 : 0) | v10) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new p(e0, f, o0, f4, f5) {
                    final e $density;
                    final float $maxSmallItemWidth;
                    final float $minSmallItemWidth;
                    final float $preferredItemWidth;
                    final o $state;

                    {
                        this.$density = e0;
                        this.$preferredItemWidth = f;
                        this.$state = o0;
                        this.$minSmallItemWidth = f1;
                        this.$maxSmallItemWidth = f2;
                        super(2);
                    }

                    public final androidx.compose.material3.carousel.r invoke(float f, float f1) {
                        float f2 = this.$density.toPx-0680j_4(this.$preferredItemWidth);
                        int v = ((Number)((a)this.$state.getItemCountState().getValue()).invoke()).intValue();
                        float f3 = this.$density.toPx-0680j_4(this.$minSmallItemWidth);
                        float f4 = this.$density.toPx-0680j_4(this.$maxSmallItemWidth);
                        return KeylinesKt.multiBrowseKeylineList(this.$density, f, f2, f1, v, f3, f4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                    }
                };
                s0.updateRememberedValue(object0);
            }
            CarouselKt.Carousel-V-95POc(o0, orientation0, ((p)object0), o02, 2, w2, f8, v4, r0, s0, v6 & 14 | 0x6030 | v6 >> 12 & 0x1C00 | 0x70000 & v6 << 9 | 0x380000 & v6 << 9 | v6 << 9 & 0x1C00000 | 0xE000000 & v6, 0);
            v7 = v4;
            f7 = f4;
            w1 = w2;
            f6 = f8;
            o01 = o02;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            f6 = f1;
            f7 = f4;
            o01 = o00;
            v7 = v4;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(o0, f, w1, f6, v7, f7, f5, o01, r0, v1, v2) {
                final int $$changed;
                final int $$default;
                final r $content;
                final O0 $contentPadding;
                final V $flingBehavior;
                final float $itemSpacing;
                final float $maxSmallItemWidth;
                final float $minSmallItemWidth;
                final w $modifier;
                final float $preferredItemWidth;
                final o $state;

                {
                    this.$state = o0;
                    this.$preferredItemWidth = f;
                    this.$modifier = w0;
                    this.$itemSpacing = f1;
                    this.$flingBehavior = v0;
                    this.$minSmallItemWidth = f2;
                    this.$maxSmallItemWidth = f3;
                    this.$contentPadding = o00;
                    this.$content = r0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CarouselKt.HorizontalMultiBrowseCarousel-zCIJ0Nk(this.$state, this.$preferredItemWidth, this.$modifier, this.$itemSpacing, this.$flingBehavior, this.$minSmallItemWidth, this.$maxSmallItemWidth, this.$contentPadding, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void HorizontalUncontainedCarousel-9QcgTRs(o o0, float f, w w0, float f1, V v0, O0 o00, r r0, androidx.compose.runtime.o o1, int v1, int v2) {
        O0 o01;
        V v6;
        float f3;
        w w2;
        boolean z;
        O0 o02;
        V v7;
        int v5;
        V v4;
        float f2;
        w w1;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x1F8CD358);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o2).changedInstance(o0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changed(f) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            f2 = f1;
        }
        else if((v1 & 0xC00) == 0) {
            f2 = f1;
            v3 |= (((s)o2).changed(f2) ? 0x800 : 0x400);
        }
        else {
            f2 = f1;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                v4 = v0;
                v5 = ((s)o2).changed(v4) ? 0x4000 : 0x2000;
            }
            else {
                v4 = v0;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            v4 = v0;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o2).changed(o00) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o2).changedInstance(r0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    f2 = 0.0f;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                    v4 = g.INSTANCE.noSnapFlingBehavior(((s)o2), 6);
                }
                z = false;
                if((v2 & 0x20) == 0) {
                    f3 = f2;
                    v7 = v4;
                    o02 = o00;
                }
                else {
                    o02 = PaddingKt.PaddingValues-0680j_4(0.0f);
                    f3 = f2;
                    v7 = v4;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                f3 = f2;
                v7 = v4;
                o02 = o00;
                z = false;
            }
            w2 = w1;
            ((s)o2).endDefaults();
            e e0 = (e)((s)o2).consume(CompositionLocalsKt.getLocalDensity());
            Orientation orientation0 = Orientation.Horizontal;
            boolean z1 = ((s)o2).changed(e0);
            if((v3 & 0x70) == 0x20) {
                z = true;
            }
            Object object0 = ((s)o2).rememberedValue();
            if((z | z1) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new p(e0, f) {
                    final e $density;
                    final float $itemWidth;

                    {
                        this.$density = e0;
                        this.$itemWidth = f;
                        super(2);
                    }

                    public final androidx.compose.material3.carousel.r invoke(float f, float f1) {
                        float f2 = this.$density.toPx-0680j_4(this.$itemWidth);
                        return KeylinesKt.uncontainedKeylineList(this.$density, f, f2, f1);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                    }
                };
                ((s)o2).updateRememberedValue(object0);
            }
            CarouselKt.Carousel-V-95POc(o0, orientation0, ((p)object0), o02, 0, w2, f3, v7, r0, ((s)o2), v3 & 14 | 0x6030 | v3 >> 6 & 0x1C00 | 0x70000 & v3 << 9 | 0x380000 & v3 << 9 | v3 << 9 & 0x1C00000 | v3 << 6 & 0xE000000, 0);
            v6 = v7;
            o01 = o02;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            f3 = f2;
            v6 = v4;
            o01 = o00;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(o0, f, w2, f3, v6, o01, r0, v1, v2) {
                final int $$changed;
                final int $$default;
                final r $content;
                final O0 $contentPadding;
                final V $flingBehavior;
                final float $itemSpacing;
                final float $itemWidth;
                final w $modifier;
                final o $state;

                {
                    this.$state = o0;
                    this.$itemWidth = f;
                    this.$modifier = w0;
                    this.$itemSpacing = f1;
                    this.$flingBehavior = v0;
                    this.$contentPadding = o00;
                    this.$content = r0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CarouselKt.HorizontalUncontainedCarousel-9QcgTRs(this.$state, this.$itemWidth, this.$modifier, this.$itemSpacing, this.$flingBehavior, this.$contentPadding, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    // 去混淆评级： 低(20)
    public static final float access$getProgress(androidx.compose.material3.carousel.p p0, androidx.compose.material3.carousel.p p1, float f) {
        return kotlin.jvm.internal.A.areEqual(p0, p1) ? 1.0f : (f - p0.getUnadjustedOffset()) / (p1.getUnadjustedOffset() - p0.getUnadjustedOffset());
    }

    public static final float calculateCurrentScrollOffset(o o0, A a0) {
        float f = a0.getItemSpacing() + a0.getItemMainAxisSize();
        float f1 = ((float)o0.getPagerState$material3_release().getCurrentPage()) * f;
        return o0.getPagerState$material3_release().getCurrentPageOffsetFraction() * f + f1 - ((float)x.getSnapPositionOffset(a0, o0.getPagerState$material3_release().getCurrentPage(), o0.getPagerState$material3_release().getPageCount()));
    }

    public static final float calculateMaxScrollOffset(o o0, A a0) {
        float f = (float)o0.getPagerState$material3_release().getPageCount();
        return B.coerceAtLeast(z.a(f, 1.0f, a0.getItemSpacing(), a0.getItemMainAxisSize() * f) - a0.getAvailableSpace(), 0.0f);
    }

    public static final w carouselItem(w w0, int v, o o0, a a0, i i0, w1 w10) {
        return W.layout(w0, new q(a0, o0, v, i0, w10) {
            final i $carouselItemInfo;
            final w1 $clipShape;
            final int $index;
            final o $state;
            final a $strategy;

            {
                this.$strategy = a0;
                this.$state = o0;
                this.$index = v;
                this.$carouselItemInfo = i0;
                this.$clipShape = w10;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
            }

            public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                Object object0 = this.$strategy.invoke();
                if(!((A)object0).isValid()) {
                    return q0.layout$default(q00, 0, 0, null, androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1.INSTANCE, 4, null);
                }
                boolean z = ((androidx.compose.foundation.pager.t)this.$state.getPagerState$material3_release().getLayoutInfo()).getOrientation() == Orientation.Vertical;
                boolean z1 = q00.getLayoutDirection() == LayoutDirection.Rtl;
                float f = ((A)object0).getItemMainAxisSize();
                N0 n00 = m00.measure-BRTryo0((z ? c.copy-Zbe2FdA(v, c.getMinWidth-impl(v), c.getMaxWidth-impl(v), d.roundToInt(f), d.roundToInt(f)) : c.copy-Zbe2FdA(v, d.roundToInt(f), d.roundToInt(f), c.getMinHeight-impl(v), c.getMaxHeight-impl(v))));
                return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new U7.l(this.$state, ((A)object0), this.$index, z, this.$carouselItemInfo, this.$clipShape, z1) {
                    final i $carouselItemInfo;
                    final w1 $clipShape;
                    final int $index;
                    final boolean $isRtl;
                    final boolean $isVertical;
                    final N0 $placeable;
                    final o $state;
                    final A $strategyResult;

                    {
                        this.$placeable = n00;
                        this.$state = o0;
                        this.$strategyResult = a0;
                        this.$index = v;
                        this.$isVertical = z;
                        this.$carouselItemInfo = i0;
                        this.$clipShape = w10;
                        this.$isRtl = z1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        androidx.compose.material3.carousel.CarouselKt.carouselItem.1.2.1 carouselKt$carouselItem$1$2$10 = new U7.l(this.$strategyResult, this.$index, this.$isVertical, this.$carouselItemInfo, this.$clipShape, this.$isRtl) {
                            final i $carouselItemInfo;
                            final w1 $clipShape;
                            final int $index;
                            final boolean $isRtl;
                            final boolean $isVertical;
                            final o $state;
                            final A $strategyResult;

                            {
                                this.$state = o0;
                                this.$strategyResult = a0;
                                this.$index = v;
                                this.$isVertical = z;
                                this.$carouselItemInfo = i0;
                                this.$clipShape = w10;
                                this.$isRtl = z1;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                float f = CarouselKt.calculateCurrentScrollOffset(this.$state, this.$strategyResult);
                                float f1 = CarouselKt.calculateMaxScrollOffset(this.$state, this.$strategyResult);
                                androidx.compose.material3.carousel.r r0 = A.getKeylineListForScrollOffset$material3_release$default(this.$strategyResult, f, f1, false, 4, null);
                                androidx.compose.material3.carousel.r r1 = this.$strategyResult.getKeylineListForScrollOffset$material3_release(f, f1, true);
                                float f2 = this.$strategyResult.getItemMainAxisSize();
                                float f3 = this.$strategyResult.getItemMainAxisSize() / 2.0f + ((float)this.$index) * (this.$strategyResult.getItemSpacing() + f2) - f;
                                androidx.compose.material3.carousel.p p0 = r0.getKeylineBefore(f3);
                                androidx.compose.material3.carousel.p p1 = r0.getKeylineAfter(f3);
                                androidx.compose.material3.carousel.p p2 = androidx.compose.material3.carousel.s.lerp(p0, p1, CarouselKt.access$getProgress(p0, p1, f3));
                                boolean z = kotlin.jvm.internal.A.areEqual(p0, p1);
                                float f4 = this.$isVertical ? O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc()) : this.$strategyResult.getItemMainAxisSize();
                                float f5 = this.$isVertical ? this.$strategyResult.getItemMainAxisSize() : O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc());
                                float f6 = this.$isVertical ? O.r.getWidth-impl(((q1)x00).getSize-NH-jbRc()) : p2.getSize();
                                float f7 = this.$isVertical ? p2.getSize() : O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc());
                                O.l l0 = new O.l(f4 / 2.0f - f6 / 2.0f, f5 / 2.0f - f7 / 2.0f, f4 / 2.0f + f6 / 2.0f, f5 / 2.0f + f7 / 2.0f);
                                this.$carouselItemInfo.setSizeState(p2.getSize());
                                i i0 = this.$carouselItemInfo;
                                Iterator iterator0 = r1.iterator();
                                if(!iterator0.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                Object object0 = iterator0.next();
                                if(iterator0.hasNext()) {
                                    float f8 = ((androidx.compose.material3.carousel.p)object0).getSize();
                                    while(true) {
                                        Object object1 = iterator0.next();
                                        float f9 = ((androidx.compose.material3.carousel.p)object1).getSize();
                                        if(Float.compare(f8, f9) > 0) {
                                            object0 = object1;
                                            f8 = f9;
                                        }
                                        if(!iterator0.hasNext()) {
                                            break;
                                        }
                                    }
                                }
                                i0.setMinSizeState(((androidx.compose.material3.carousel.p)object0).getSize());
                                float f10 = r1.getFirstFocal().getSize();
                                this.$carouselItemInfo.setMaxSizeState(f10);
                                this.$carouselItemInfo.setMaskRectState(l0);
                                ((q1)x00).setClip(!kotlin.jvm.internal.A.areEqual(l0, new O.l(0.0f, 0.0f, O.r.getWidth-impl(((q1)x00).getSize-NH-jbRc()), O.r.getHeight-impl(((q1)x00).getSize-NH-jbRc()))));
                                ((q1)x00).setShape(this.$clipShape);
                                float f11 = z ? p2.getOffset() - f3 + (f3 - p2.getUnadjustedOffset()) / p2.getSize() : p2.getOffset() - f3;
                                if(this.$isVertical) {
                                    ((q1)x00).setTranslationY(f11);
                                    return;
                                }
                                if(this.$isRtl) {
                                    f11 = -f11;
                                }
                                ((q1)x00).setTranslationX(f11);
                            }
                        };
                        M0.placeWithLayer$default(m00, this.$placeable, 0, 0, 0.0f, carouselKt$carouselItem$1$2$10, 4, null);
                    }
                }, 4, null);

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1 extends Lambda implements U7.l {
                    public static final androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1 INSTANCE;

                    static {
                        androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1.INSTANCE = new androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1();
                    }

                    public androidx.compose.material3.carousel.CarouselKt.carouselItem.1.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                    }
                }

            }
        });
    }
}

