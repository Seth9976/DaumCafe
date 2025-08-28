package androidx.activity.compose;

import U7.a;
import U7.l;
import U7.p;
import androidx.activity.B;
import androidx.activity.C;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class ReportDrawnKt {
    public static final void ReportDrawn(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAF1DA058);
        if(v != 0 || !((s)o1).getSkipping()) {
            ReportDrawnKt.ReportDrawnWhen(androidx.activity.compose.ReportDrawnKt.ReportDrawn.1.INSTANCE, o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReportDrawnKt.ReportDrawn(o0, this.$$changed | 1);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.compose.ReportDrawnKt.ReportDrawn.1 extends Lambda implements a {
            public static final androidx.activity.compose.ReportDrawnKt.ReportDrawn.1 INSTANCE;

            static {
                androidx.activity.compose.ReportDrawnKt.ReportDrawn.1.INSTANCE = new androidx.activity.compose.ReportDrawnKt.ReportDrawn.1();
            }

            public androidx.activity.compose.ReportDrawnKt.ReportDrawn.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final void ReportDrawnAfter(l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x38584E28);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(l0) ? 4 : 2) | v : v;
        if((v1 & 3) == 2 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            goto label_18;
        }
        C c0 = h.INSTANCE.getCurrent(o1, 6);
        if(c0 != null) {
            B b0 = c0.getFullyDrawnReporter();
            if(b0 != null) {
                ((s)o1).startReplaceableGroup(-100805929);
                boolean z = ((s)o1).changed(b0);
                boolean z1 = ((s)o1).changed(l0);
                Object object0 = ((s)o1).rememberedValue();
                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new p(b0, l0, null) {
                        final l $block;
                        final B $fullyDrawnReporter;
                        Object L$0;
                        int label;

                        {
                            this.$fullyDrawnReporter = b0;
                            this.$block = l0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.activity.compose.ReportDrawnKt.ReportDrawnAfter.1.1(this.$fullyDrawnReporter, this.$block, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.activity.compose.ReportDrawnKt.ReportDrawnAfter.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Throwable throwable1;
                            B b1;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    B b0 = this.$fullyDrawnReporter;
                                    l l0 = this.$block;
                                    b0.addReporter();
                                    if(!b0.isFullyDrawnReported()) {
                                        try {
                                            this.L$0 = b0;
                                            this.label = 1;
                                            if(l0.invoke(this) == object1) {
                                                return object1;
                                            }
                                        }
                                        catch(Throwable throwable0) {
                                            b1 = b0;
                                            throwable1 = throwable0;
                                            b1.removeReporter();
                                            throw throwable1;
                                        }
                                        b0.removeReporter();
                                        return L.INSTANCE;
                                    }
                                    break;
                                }
                                case 1: {
                                    b1 = (B)this.L$0;
                                    try {
                                        r.throwOnFailure(object0);
                                    }
                                    catch(Throwable throwable1) {
                                        b1.removeReporter();
                                        throw throwable1;
                                    }
                                    b1.removeReporter();
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            return L.INSTANCE;
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                ((s)o1).endReplaceableGroup();
                EffectsKt.LaunchedEffect(l0, b0, ((p)object0), ((s)o1), v1 & 14);
            label_18:
                u1 u10 = ((s)o1).endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new p(l0, v) {
                        final int $$changed;
                        final l $block;

                        {
                            this.$block = l0;
                            this.$$changed = v;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            ReportDrawnKt.ReportDrawnAfter(this.$block, o0, this.$$changed | 1);
                        }
                    });
                }
                return;
            }
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(l0, v) {
                final int $$changed;
                final l $block;

                {
                    this.$block = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReportDrawnKt.ReportDrawnAfter(this.$block, o0, this.$$changed | 1);
                }
            });
        }
    }

    public static final void ReportDrawnWhen(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x85FB6D86);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(a0) ? 4 : 2) | v : v;
        if((v1 & 3) == 2 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            goto label_18;
        }
        C c0 = h.INSTANCE.getCurrent(o1, 6);
        if(c0 != null) {
            B b0 = c0.getFullyDrawnReporter();
            if(b0 != null) {
                ((s)o1).startReplaceableGroup(-537074000);
                boolean z = ((s)o1).changed(b0);
                boolean z1 = ((s)o1).changed(a0);
                Object object0 = ((s)o1).rememberedValue();
                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(b0, a0) {
                        final B $fullyDrawnReporter;
                        final a $predicate;

                        {
                            this.$fullyDrawnReporter = b0;
                            this.$predicate = a0;
                            super(1);
                        }

                        public final Y invoke(a0 a00) {
                            return this.$fullyDrawnReporter.isFullyDrawnReported() ? new m() : new n(new ReportDrawnComposition(this.$fullyDrawnReporter, this.$predicate));
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((a0)object0));
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                ((s)o1).endReplaceableGroup();
                EffectsKt.DisposableEffect(b0, a0, ((l)object0), ((s)o1), v1 << 3 & 0x70);
            label_18:
                u1 u10 = ((s)o1).endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new p(a0, v) {
                        final int $$changed;
                        final a $predicate;

                        {
                            this.$predicate = a0;
                            this.$$changed = v;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            ReportDrawnKt.ReportDrawnWhen(this.$predicate, o0, this.$$changed | 1);
                        }
                    });
                }
                return;
            }
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(a0, v) {
                final int $$changed;
                final a $predicate;

                {
                    this.$predicate = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReportDrawnKt.ReportDrawnWhen(this.$predicate, o0, this.$$changed | 1);
                }
            });
        }
    }
}

