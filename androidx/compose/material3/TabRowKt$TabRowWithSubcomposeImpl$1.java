package androidx.compose.material3;

import B.e;
import M7.f;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.w;
import g0.c;
import g0.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowKt.TabRowWithSubcomposeImpl.1 extends Lambda implements p {
    final p $divider;
    final q $indicator;
    final p $tabs;

    public TabRowKt.TabRowWithSubcomposeImpl.1(p p0, p p1, q q0) {
        this.$tabs = p0;
        this.$divider = p1;
        this.$indicator = q0;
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
        w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
        boolean z = ((s)o0).changed(this.$tabs);
        boolean z1 = ((s)o0).changed(this.$divider);
        boolean z2 = ((s)o0).changed(this.$indicator);
        p p0 = this.$tabs;
        p p1 = this.$divider;
        q q0 = this.$indicator;
        Object object0 = ((s)o0).rememberedValue();
        if((z | z1 | z2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new p(p1, q0) {
                final p $divider;
                final q $indicator;
                final p $tabs;

                {
                    this.$tabs = p0;
                    this.$divider = p1;
                    this.$indicator = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
                }

                public final o0 invoke-0kLqBqw(Z0 z00, long v) {
                    int v1 = c.getMaxWidth-impl(v);
                    List list0 = z00.subcompose(TabSlots.Tabs, this.$tabs);
                    int v2 = list0.size();
                    Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                    if(v2 > 0) {
                        ref$IntRef0.element = v1 / v2;
                    }
                    Integer integer0 = 0;
                    int v4 = list0.size();
                    for(int v5 = 0; v5 < v4; ++v5) {
                        integer0 = Math.max(((m0)list0.get(v5)).maxIntrinsicHeight(ref$IntRef0.element), integer0.intValue());
                    }
                    int v6 = integer0.intValue();
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    int v7 = list0.size();
                    for(int v8 = 0; v8 < v7; v8 = e.d(((m0)list0.get(v8)), c.copy-Zbe2FdA(v, ref$IntRef0.element, ref$IntRef0.element, v6, v6), arrayList0, v8, 1)) {
                    }
                    ArrayList arrayList1 = new ArrayList(v2);
                    for(int v3 = 0; v3 < v2; ++v3) {
                        float f = ((j)f.maxOf(j.box-impl(j.constructor-impl(z00.toDp-u2uoSUM(Math.min(((m0)list0.get(v3)).maxIntrinsicWidth(v6), ref$IntRef0.element)) - TabKt.getHorizontalTextPadding() * 2.0f)), j.box-impl(24.0f))).unbox-impl();
                        arrayList1.add(new A2(j.constructor-impl(z00.toDp-u2uoSUM(ref$IntRef0.element) * ((float)v3)), z00.toDp-u2uoSUM(ref$IntRef0.element), f, null));
                    }
                    return q0.layout$default(z00, v1, v6, null, new l(z00, this.$divider, ref$IntRef0, v, v6, this.$indicator, arrayList1, v1) {
                        final long $constraints;
                        final p $divider;
                        final q $indicator;
                        final List $tabPlaceables;
                        final List $tabPositions;
                        final int $tabRowHeight;
                        final int $tabRowWidth;
                        final Ref.IntRef $tabWidth;
                        final Z0 $this_SubcomposeLayout;

                        {
                            this.$tabPlaceables = list0;
                            this.$this_SubcomposeLayout = z00;
                            this.$divider = p0;
                            this.$tabWidth = ref$IntRef0;
                            this.$constraints = v;
                            this.$tabRowHeight = v1;
                            this.$indicator = q0;
                            this.$tabPositions = list1;
                            this.$tabRowWidth = v2;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((M0)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(M0 m00) {
                            List list0 = this.$tabPlaceables;
                            Ref.IntRef ref$IntRef0 = this.$tabWidth;
                            int v = list0.size();
                            for(int v1 = 0; v1 < v; ++v1) {
                                M0.placeRelative$default(m00, ((N0)list0.get(v1)), v1 * ref$IntRef0.element, 0, 0.0f, 4, null);
                            }
                            List list1 = this.$this_SubcomposeLayout.subcompose(TabSlots.Divider, this.$divider);
                            long v2 = this.$constraints;
                            int v3 = this.$tabRowHeight;
                            int v4 = list1.size();
                            for(int v5 = 0; v5 < v4; ++v5) {
                                N0 n00 = ((m0)list1.get(v5)).measure-BRTryo0(c.copy-Zbe2FdA$default(v2, 0, 0, 0, 0, 11, null));
                                M0.placeRelative$default(m00, n00, 0, v3 - n00.getHeight(), 0.0f, 4, null);
                            }
                            a a0 = b.composableLambdaInstance(0x60ADA49C, true, new p(this.$tabPositions) {
                                final q $indicator;
                                final List $tabPositions;

                                {
                                    this.$indicator = q0;
                                    this.$tabPositions = list0;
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
                                    this.$indicator.invoke(this.$tabPositions, o0, 0);
                                }
                            });
                            List list2 = this.$this_SubcomposeLayout.subcompose(TabSlots.Indicator, a0);
                            int v6 = this.$tabRowWidth;
                            int v7 = this.$tabRowHeight;
                            int v8 = list2.size();
                            for(int v9 = 0; v9 < v8; ++v9) {
                                M0.placeRelative$default(m00, ((m0)list2.get(v9)).measure-BRTryo0(c.Companion.fixed-JhjzzOo(v6, v7)), 0, 0, 0.0f, 4, null);
                            }
                        }
                    }, 4, null);
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        SubcomposeLayoutKt.SubcomposeLayout(w0, ((p)object0), ((s)o0), 6, 0);
    }
}

