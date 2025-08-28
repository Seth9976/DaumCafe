package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class FlowRowOverflow.Companion {
    public FlowRowOverflow.Companion(s s0) {
        super();
    }

    public final y0 expandIndicator(q q0) {
        androidx.compose.foundation.layout.FlowRowOverflow.Companion.expandIndicator.seeMoreGetter.1 flowRowOverflow$Companion$expandIndicator$seeMoreGetter$10 = new l() {
            final q $content;

            {
                this.$content = q0;
                super(1);
            }

            public final p invoke(FlowLayoutOverflowState flowLayoutOverflowState0) {
                return b.composableLambdaInstance(0xFB12FED, true, new p(this.$content) {
                    final q $content;
                    final FlowLayoutOverflowState $state;

                    {
                        this.$state = flowLayoutOverflowState0;
                        this.$content = q0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                            return;
                        }
                        A0 a00 = new A0(this.$state);
                        this.$content.invoke(a00, o0, 0);
                    }
                });
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FlowLayoutOverflowState)object0));
            }
        };
        return new y0(FlowLayoutOverflow.OverflowType.ExpandIndicator, flowRowOverflow$Companion$expandIndicator$seeMoreGetter$10, 22);
    }

    public final y0 expandOrCollapseIndicator--jt2gSs(q q0, q q1, int v, float f, o o0, int v1, int v2) {
        int v3 = 1;
        if((v2 & 4) != 0) {
            v = 1;
        }
        if((v2 & 8) != 0) {
            f = 0.0f;
        }
        int v4 = ((e)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalDensity())).roundToPx-0680j_4(f);
        boolean z = (v1 & 0x380 ^ 0x180) > 0x100 && ((androidx.compose.runtime.s)o0).changed(v) || (v1 & 0x180) == 0x100;
        boolean z1 = ((androidx.compose.runtime.s)o0).changed(v4);
        int v5 = ((v1 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(q0)) && (v1 & 6) != 4 ? 0 : 1;
        if(((v1 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(q1)) && (v1 & 0x30) != 0x20) {
            v3 = 0;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z | z1 | v5 | v3) != 0 || object0 == o.Companion.getEmpty()) {
            androidx.compose.foundation.layout.FlowRowOverflow.Companion.expandOrCollapseIndicator.1.seeMoreGetter.1 flowRowOverflow$Companion$expandOrCollapseIndicator$1$seeMoreGetter$10 = new l() {
                final q $expandIndicator;

                {
                    this.$expandIndicator = q0;
                    super(1);
                }

                public final p invoke(FlowLayoutOverflowState flowLayoutOverflowState0) {
                    return b.composableLambdaInstance(2094557836, true, new p(this.$expandIndicator) {
                        final q $expandIndicator;
                        final FlowLayoutOverflowState $state;

                        {
                            this.$state = flowLayoutOverflowState0;
                            this.$expandIndicator = q0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                                ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                                return;
                            }
                            A0 a00 = new A0(this.$state);
                            this.$expandIndicator.invoke(a00, o0, 0);
                        }
                    });
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((FlowLayoutOverflowState)object0));
                }
            };
            androidx.compose.foundation.layout.FlowRowOverflow.Companion.expandOrCollapseIndicator.1.collapseGetter.1 flowRowOverflow$Companion$expandOrCollapseIndicator$1$collapseGetter$10 = new l() {
                final q $collapseIndicator;

                {
                    this.$collapseIndicator = q0;
                    super(1);
                }

                public final p invoke(FlowLayoutOverflowState flowLayoutOverflowState0) {
                    return b.composableLambdaInstance(0xC60C196B, true, new p(this.$collapseIndicator) {
                        final q $collapseIndicator;
                        final FlowLayoutOverflowState $state;

                        {
                            this.$state = flowLayoutOverflowState0;
                            this.$collapseIndicator = q0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                                ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                                return;
                            }
                            A0 a00 = new A0(this.$state);
                            this.$collapseIndicator.invoke(a00, o0, 0);
                        }
                    });
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((FlowLayoutOverflowState)object0));
                }
            };
            y0 y00 = new y0(FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator, v, v4, flowRowOverflow$Companion$expandOrCollapseIndicator$1$seeMoreGetter$10, flowRowOverflow$Companion$expandOrCollapseIndicator$1$collapseGetter$10, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(y00);
            object0 = y00;
        }
        return (y0)object0;
    }

    public final y0 getClip() {
        return y0.access$getClip$cp();
    }

    public static void getClip$annotations() {
    }

    public final y0 getVisible() {
        return y0.access$getVisible$cp();
    }

    public static void getVisible$annotations() {
    }
}

