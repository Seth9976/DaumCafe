package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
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
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowKt.ScrollableTabRowWithSubcomposeImpl.1 extends Lambda implements p {
    final p $divider;
    final float $edgePadding;
    final q $indicator;
    final ScrollState $scrollState;
    final int $selectedTabIndex;
    final p $tabs;

    public TabRowKt.ScrollableTabRowWithSubcomposeImpl.1(ScrollState scrollState0, float f, p p0, p p1, q q0, int v) {
        this.$scrollState = scrollState0;
        this.$edgePadding = f;
        this.$tabs = p0;
        this.$divider = p1;
        this.$indicator = q0;
        this.$selectedTabIndex = v;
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
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
        }
        V v1 = ((I)object0).getCoroutineScope();
        boolean z = ((s)o0).changed(this.$scrollState);
        boolean z1 = ((s)o0).changed(v1);
        ScrollState scrollState0 = this.$scrollState;
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == n0.getEmpty()) {
            object1 = new ScrollableTabData(scrollState0, v1);
            ((s)o0).updateRememberedValue(object1);
        }
        w w0 = f.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), g.Companion.getCenterStart(), false, 2, null), this.$scrollState, false, null, false, 14, null)));
        boolean z2 = ((s)o0).changed(this.$edgePadding);
        boolean z3 = ((s)o0).changed(this.$tabs);
        boolean z4 = ((s)o0).changed(this.$divider);
        boolean z5 = ((s)o0).changed(this.$indicator);
        boolean z6 = ((s)o0).changedInstance(((ScrollableTabData)object1));
        boolean z7 = ((s)o0).changed(this.$selectedTabIndex);
        float f = this.$edgePadding;
        p p0 = this.$tabs;
        p p1 = this.$divider;
        int v2 = this.$selectedTabIndex;
        q q0 = this.$indicator;
        Object object2 = ((s)o0).rememberedValue();
        if((z2 | z3 | z4 | z5 | z6 | z7) != 0 || object2 == n0.getEmpty()) {
            object2 = new p(p0, p1, ((ScrollableTabData)object1), v2, q0) {
                final p $divider;
                final float $edgePadding;
                final q $indicator;
                final ScrollableTabData $scrollableTabData;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$edgePadding = f;
                    this.$tabs = p0;
                    this.$divider = p1;
                    this.$scrollableTabData = scrollableTabData0;
                    this.$selectedTabIndex = v;
                    this.$indicator = q0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
                }

                public final o0 invoke-0kLqBqw(Z0 z00, long v) {
                    int v1 = z00.roundToPx-0680j_4(TabRowKt.access$getScrollableTabRowMinimumTabWidth$p());
                    int v2 = z00.roundToPx-0680j_4(this.$edgePadding);
                    List list0 = z00.subcompose(TabSlots.Tabs, this.$tabs);
                    Integer integer0 = 0;
                    int v4 = list0.size();
                    for(int v5 = 0; v5 < v4; ++v5) {
                        integer0 = Math.max(integer0.intValue(), ((m0)list0.get(v5)).maxIntrinsicHeight(0x7FFFFFFF));
                    }
                    int v6 = integer0.intValue();
                    long v7 = c.copy-Zbe2FdA$default(v, v1, 0, v6, v6, 2, null);
                    ArrayList arrayList0 = new ArrayList();
                    ArrayList arrayList1 = new ArrayList();
                    int v8 = list0.size();
                    for(int v9 = 0; v9 < v8; ++v9) {
                        m0 m00 = (m0)list0.get(v9);
                        N0 n00 = m00.measure-BRTryo0(v7);
                        float f = j.constructor-impl(z00.toDp-u2uoSUM(Math.min(m00.maxIntrinsicWidth(n00.getHeight()), n00.getWidth())) - TabKt.getHorizontalTextPadding() * 2.0f);
                        arrayList0.add(n00);
                        arrayList1.add(j.box-impl(f));
                    }
                    Integer integer1 = (int)(v2 * 2);
                    int v10 = arrayList0.size();
                    for(int v3 = 0; v3 < v10; ++v3) {
                        integer1 = (int)(((N0)arrayList0.get(v3)).getWidth() + integer1.intValue());
                    }
                    int v11 = integer1.intValue();
                    return q0.layout$default(z00, v11, v6, null, new l(arrayList0, z00, this.$divider, this.$scrollableTabData, this.$selectedTabIndex, arrayList1, v, v11, v6, this.$indicator) {
                        final long $constraints;
                        final p $divider;
                        final q $indicator;
                        final int $layoutHeight;
                        final int $layoutWidth;
                        final int $padding;
                        final ScrollableTabData $scrollableTabData;
                        final int $selectedTabIndex;
                        final List $tabContentWidths;
                        final List $tabPlaceables;
                        final Z0 $this_SubcomposeLayout;

                        {
                            this.$padding = v;
                            this.$tabPlaceables = list0;
                            this.$this_SubcomposeLayout = z00;
                            this.$divider = p0;
                            this.$scrollableTabData = scrollableTabData0;
                            this.$selectedTabIndex = v1;
                            this.$tabContentWidths = list1;
                            this.$constraints = v2;
                            this.$layoutWidth = v3;
                            this.$layoutHeight = v4;
                            this.$indicator = q0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((M0)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(M0 m00) {
                            ArrayList arrayList0 = new ArrayList();
                            int v = this.$padding;
                            List list0 = this.$tabPlaceables;
                            Z0 z00 = this.$this_SubcomposeLayout;
                            List list1 = this.$tabContentWidths;
                            int v1 = list0.size();
                            for(int v2 = 0; v2 < v1; ++v2) {
                                Object object0 = list0.get(v2);
                                M0.placeRelative$default(m00, ((N0)object0), v, 0, 0.0f, 4, null);
                                arrayList0.add(new A2(z00.toDp-u2uoSUM(v), z00.toDp-u2uoSUM(((N0)object0).getWidth()), ((j)list1.get(v2)).unbox-impl(), null));
                                v += ((N0)object0).getWidth();
                            }
                            List list2 = this.$this_SubcomposeLayout.subcompose(TabSlots.Divider, this.$divider);
                            long v3 = this.$constraints;
                            int v4 = this.$layoutWidth;
                            int v5 = this.$layoutHeight;
                            int v6 = list2.size();
                            for(int v7 = 0; v7 < v6; ++v7) {
                                N0 n00 = ((m0)list2.get(v7)).measure-BRTryo0(c.copy-Zbe2FdA$default(v3, v4, v4, 0, 0, 8, null));
                                M0.placeRelative$default(m00, n00, 0, v5 - n00.getHeight(), 0.0f, 4, null);
                            }
                            a a0 = b.composableLambdaInstance(0x675C0184, true, new p(arrayList0) {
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
                            List list3 = this.$this_SubcomposeLayout.subcompose(TabSlots.Indicator, a0);
                            int v8 = this.$layoutWidth;
                            int v9 = this.$layoutHeight;
                            int v10 = list3.size();
                            for(int v11 = 0; v11 < v10; ++v11) {
                                M0.placeRelative$default(m00, ((m0)list3.get(v11)).measure-BRTryo0(c.Companion.fixed-JhjzzOo(v8, v9)), 0, 0, 0.0f, 4, null);
                            }
                            this.$scrollableTabData.onLaidOut(this.$this_SubcomposeLayout, this.$padding, arrayList0, this.$selectedTabIndex);
                        }
                    }, 4, null);
                }
            };
            ((s)o0).updateRememberedValue(object2);
        }
        SubcomposeLayoutKt.SubcomposeLayout(w0, ((p)object2), ((s)o0), 0, 0);
    }
}

