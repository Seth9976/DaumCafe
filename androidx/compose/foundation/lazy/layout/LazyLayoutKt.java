package androidx.compose.foundation.lazy.layout;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.w;
import g0.c;
import kotlin.L;
import kotlin.f;

public abstract class LazyLayoutKt {
    public static final void LazyLayout(a a0, w w0, c0 c00, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(2002163445);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(c00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 4) != 0) {
                c00 = null;
            }
            LazySaveableStateHolderKt.LazySaveableStateHolderProvider(b.rememberComposableLambda(0xA73FB41D, true, new q(c00, w0, p0, N1.rememberUpdatedState(a0, o1, v2 & 14)) {
                final a2 $currentItemProvider;
                final p $measurePolicy;
                final w $modifier;
                final c0 $prefetchState;

                {
                    this.$prefetchState = c00;
                    this.$modifier = w0;
                    this.$measurePolicy = p0;
                    this.$currentItemProvider = a20;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((androidx.compose.runtime.saveable.a)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.saveable.a a0, o o0, int v) {
                    a2 a20 = this.$currentItemProvider;
                    s s0 = (s)o0;
                    Object object0 = s0.rememberedValue();
                    n n0 = o.Companion;
                    if(object0 == n0.getEmpty()) {
                        object0 = new H(a0, new a() {
                            final a2 $currentItemProvider;

                            {
                                this.$currentItemProvider = a20;
                                super(0);
                            }

                            public final J invoke() {
                                return (J)((a)this.$currentItemProvider.getValue()).invoke();
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        });
                        s0.updateRememberedValue(object0);
                    }
                    Object object1 = s0.rememberedValue();
                    if(object1 == n0.getEmpty()) {
                        object1 = new SubcomposeLayoutState(new androidx.compose.foundation.lazy.layout.L(((H)object0)));
                        s0.updateRememberedValue(object1);
                    }
                    if(this.$prefetchState == null) {
                        s0.startReplaceGroup(205858881);
                    }
                    else {
                        s0.startReplaceGroup(205264983);
                        r0 r00 = this.$prefetchState.getPrefetchScheduler$foundation_release();
                        if(r00 == null) {
                            s0.startReplaceGroup(0x650EC3);
                            r00 = t0.rememberDefaultPrefetchScheduler(s0, 0);
                        }
                        else {
                            s0.startReplaceGroup(0x650A86);
                        }
                        s0.endReplaceGroup();
                        Object[] arr_object = {this.$prefetchState, ((H)object0), ((SubcomposeLayoutState)object1), r00};
                        boolean z = s0.changed(this.$prefetchState);
                        boolean z1 = s0.changedInstance(((H)object0));
                        boolean z2 = s0.changedInstance(((SubcomposeLayoutState)object1));
                        boolean z3 = s0.changedInstance(r00);
                        c0 c00 = this.$prefetchState;
                        Object object2 = s0.rememberedValue();
                        if((z | z1 | z2 | z3) != 0 || object2 == n0.getEmpty()) {
                            object2 = new l(((H)object0), ((SubcomposeLayoutState)object1), r00) {
                                final r0 $executor;
                                final H $itemContentFactory;
                                final c0 $prefetchState;
                                final SubcomposeLayoutState $subcomposeLayoutState;

                                {
                                    this.$prefetchState = c00;
                                    this.$itemContentFactory = h0;
                                    this.$subcomposeLayoutState = subcomposeLayoutState0;
                                    this.$executor = r00;
                                    super(1);
                                }

                                public final Y invoke(a0 a00) {
                                    n0 n00 = new n0(this.$itemContentFactory, this.$subcomposeLayoutState, this.$executor);
                                    this.$prefetchState.setPrefetchHandleProvider$foundation_release(n00);
                                    return new O(this.$prefetchState);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return this.invoke(((a0)object0));
                                }
                            };
                            s0.updateRememberedValue(object2);
                        }
                        EffectsKt.DisposableEffect(arr_object, ((l)object2), s0, 0);
                    }
                    s0.endReplaceGroup();
                    w w0 = d0.traversablePrefetchState(this.$modifier, this.$prefetchState);
                    boolean z4 = s0.changed(((H)object0));
                    boolean z5 = s0.changed(this.$measurePolicy);
                    p p0 = this.$measurePolicy;
                    Object object3 = s0.rememberedValue();
                    if((z4 | z5) != 0 || object3 == n0.getEmpty()) {
                        object3 = new p(p0) {
                            final H $itemContentFactory;
                            final p $measurePolicy;

                            {
                                this.$itemContentFactory = h0;
                                this.$measurePolicy = p0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
                            }

                            public final o0 invoke-0kLqBqw(Z0 z00, long v) {
                                Q q0 = new Q(this.$itemContentFactory, z00);
                                c c0 = c.box-impl(v);
                                return (o0)this.$measurePolicy.invoke(q0, c0);
                            }
                        };
                        s0.updateRememberedValue(object3);
                    }
                    SubcomposeLayoutKt.SubcomposeLayout(((SubcomposeLayoutState)object1), w0, ((p)object3), s0, SubcomposeLayoutState.$stable, 0);
                }
            }, o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w0, c00, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final a $itemProvider;
                final p $measurePolicy;
                final w $modifier;
                final c0 $prefetchState;

                {
                    this.$itemProvider = a0;
                    this.$modifier = w0;
                    this.$prefetchState = c00;
                    this.$measurePolicy = p0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyLayoutKt.LazyLayout(this.$itemProvider, this.$modifier, this.$prefetchState, this.$measurePolicy, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LazyLayout(J j0, w w0, c0 c00, p p0, o o0, int v, int v1) {
        c0 c01;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x32D52BD3);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(j0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(c00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            c0 c02 = (v1 & 4) == 0 ? c00 : null;
            Object object0 = ((s)o1).rememberedValue();
            if((v2 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new a(j0) {
                    final J $itemProvider;

                    {
                        this.$itemProvider = j0;
                        super(0);
                    }

                    public final J invoke() {
                        return this.$itemProvider;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            LazyLayoutKt.LazyLayout(((a)object0), w2, c02, p0, ((s)o1), v2 & 0x1FF0, 0);
            w1 = w2;
            c01 = c02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            c01 = c00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(j0, w1, c01, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final J $itemProvider;
                final p $measurePolicy;
                final w $modifier;
                final c0 $prefetchState;

                {
                    this.$itemProvider = j0;
                    this.$modifier = w0;
                    this.$prefetchState = c00;
                    this.$measurePolicy = p0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyLayoutKt.LazyLayout(this.$itemProvider, this.$modifier, this.$prefetchState, this.$measurePolicy, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

