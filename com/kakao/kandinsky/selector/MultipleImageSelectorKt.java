package com.kakao.kandinsky.selector;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ui.KDAsyncImageKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import com.kakao.kdtracker.KDTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001AY\u0010\u000E\u001A\u00020\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\u0018\u0010\u000B\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0004\u0012\u00020\u00000\n2\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00000\fH\u0007¢\u0006\u0004\b\u000E\u0010\u000F\u001A5\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0010\u001A\u00020\u00062\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00000\f2\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00000\fH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001A+\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u00152\u0012\u0010\u0017\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00000\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001A)\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00020\b2\u0006\u0010\u001D\u001A\u00020\u0015H\u0003¢\u0006\u0004\b\u001E\u0010\u001F\u001A\u0019\u0010 \u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b \u0010!\u001A\u0019\u0010\"\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\"\u0010!\u001A\u0019\u0010#\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b#\u0010!\u001A\u0019\u0010$\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b$\u0010!¨\u0006%"}, d2 = {"Lkotlin/L;", "PreviewMultipleImageSelector", "(Landroidx/compose/runtime/o;I)V", "", "Lcom/kakao/kandinsky/selector/SelectorImageDate;", "imageList", "", "fixedImageIndex", "", "selectState", "Lkotlin/Function1;", "onComplete", "Lkotlin/Function0;", "onDismiss", "MultipleImageSelector", "(Ljava/util/List;ILjava/lang/String;LU7/l;LU7/a;Landroidx/compose/runtime/o;II)V", "selectedCount", "onClickCancel", "onClickComplete", "TopBar", "(ILU7/a;LU7/a;Landroidx/compose/runtime/o;II)V", "", "isAllSelected", "onClickAddAll", "BottomBar", "(ZLU7/l;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "uri", "isSelected", "ImageItem", "(Landroidx/compose/ui/w;Ljava/lang/String;ZLandroidx/compose/runtime/o;II)V", "cancelTrackerClickEvent", "(Ljava/lang/String;)V", "confirmTrackerClickEvent", "selectAllClickEvent", "selectImageClickEvent", "selector_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MultipleImageSelectorKt {
    private static final void BottomBar(boolean z, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(874163086);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w.Companion, 52.0f), 0.0f, 1, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenterStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            e.B(f1, ((s)o2), w1, ((s)o1), 0xEAED47BE);
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new a(l0, z) {
                    final boolean $isAllSelected;
                    final l $onClickAddAll;

                    {
                        this.$onClickAddAll = l0;
                        this.$isAllSelected = z;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onClickAddAll.invoke(Boolean.valueOf(this.$isAllSelected));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ButtonKt.TextButton(((a)object0), null, false, null, null, null, null, null, null, b.rememberComposableLambda(246064337, true, new q(z) {
                final boolean $isAllSelected;

                {
                    this.$isAllSelected = z;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(X0 x00, o o0, int v) {
                    A.checkNotNullParameter(x00, "$this$TextButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 7.0f, 0.0f, 10, null);
                    IconKt.Icon-ww6aTOc(Z.g.painterResource((this.$isAllSelected ? drawable.icon_check_ok : drawable.icon_check_all_off), o0, 0), null, w0, b0.Companion.getUnspecified-0d7_KjU(), o0, 0xDB8, 0);
                    String s = Z.k.stringResource(string.multiple_selector_all, o0, 0);
                    k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getBodyLarge();
                    TextKt.Text--4IGK_g(s, null, W0.INSTANCE.getColorScheme(o0, W0.$stable).getOnSecondary-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFFA);
                }
            }, ((s)o1), 54), ((s)o1), 0x30000000, 510);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, v) {
                final int $$changed;
                final boolean $isAllSelected;
                final l $onClickAddAll;

                {
                    this.$isAllSelected = z;
                    this.$onClickAddAll = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MultipleImageSelectorKt.access$BottomBar(this.$isAllSelected, this.$onClickAddAll, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void ImageItem(w w0, String s, boolean z, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x38390A01);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            KDAsyncImageKt.AsyncImage(s, false, null, SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), null, B.Companion.getCrop(), ((s)o1), v2 >> 3 & 14 | 200064, 18);
            ((s)o1).startReplaceGroup(0xE3B99BFC);
            t t0 = w.Companion;
            if(z) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getOnTertiaryContainer-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), ((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            w w4 = PaddingKt.padding-3ABfNKs(boxScopeInstance0.align(t0, d0.getTopEnd()), 8.0f);
            IconKt.Icon-ww6aTOc(Z.g.painterResource((z ? drawable.icon_check_ok : drawable.icon_check_off), ((s)o1), 0), null, w4, b0.Companion.getUnspecified-0d7_KjU(), ((s)o1), 0xC38, 0);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, s, z, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $isSelected;
                final w $modifier;
                final String $uri;

                {
                    this.$modifier = w0;
                    this.$uri = s;
                    this.$isSelected = z;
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
                    MultipleImageSelectorKt.access$ImageItem(this.$modifier, this.$uri, this.$isSelected, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void MultipleImageSelector(List list0, int v, String s, l l0, a a0, o o0, int v1, int v2) {
        A.checkNotNullParameter(list0, "imageList");
        A.checkNotNullParameter(l0, "onComplete");
        o o1 = ((s)o0).startRestartGroup(0xF28D8CF0);
        a a1 = (v2 & 16) == 0 ? a0 : com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1.INSTANCE;
        ((s)o1).startReplaceGroup(0x6DE6FFA4);
        Object object0 = ((s)o1).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = N1.mutableStateListOf(new Integer[]{v});
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceGroup();
        SelectorBottomSheetKt.SelectorBottomSheet(a1, b.rememberComposableLambda(-661769301, true, new r(((SnapshotStateList)object0), s, l0) {
            final l $onComplete;
            final String $selectState;
            final SnapshotStateList $selectedIndexList;

            {
                this.$selectedIndexList = snapshotStateList0;
                this.$selectState = s;
                this.$onComplete = l0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((G)object0), ((a)object1), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(G g0, a a0, o o0, int v) {
                A.checkNotNullParameter(g0, "$this$SelectorBottomSheet");
                A.checkNotNullParameter(a0, "dismiss");
                if((v & 0x70) == 0) {
                    v |= (((s)o0).changedInstance(a0) ? 0x20 : 16);
                }
                if((v & 721) == 0x90 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                int v1 = this.$selectedIndexList.size();
                ((s)o0).startReplaceGroup(1011168313);
                boolean z = ((s)o0).changed(this.$selectState);
                int v2 = 0;
                String s = this.$selectState;
                Object object0 = ((s)o0).rememberedValue();
                if((z | (v & 0x70) == 0x20) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new a(a0) {
                        final a $dismiss;
                        final String $selectState;

                        {
                            this.$selectState = s;
                            this.$dismiss = a0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            MultipleImageSelectorKt.access$cancelTrackerClickEvent(this.$selectState);
                            this.$dismiss.invoke();
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                ((s)o0).startReplaceGroup(1011168455);
                boolean z1 = ((s)o0).changed(this.$selectState);
                boolean z2 = ((s)o0).changed(this.$onComplete);
                if((v & 0x70) == 0x20) {
                    v2 = 1;
                }
                String s1 = this.$selectState;
                l l0 = this.$onComplete;
                SnapshotStateList snapshotStateList0 = this.$selectedIndexList;
                Object object1 = ((s)o0).rememberedValue();
                if((z1 | z2 | v2) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new a(l0, snapshotStateList0, a0) {
                        final a $dismiss;
                        final l $onComplete;
                        final String $selectState;
                        final SnapshotStateList $selectedIndexList;

                        {
                            this.$selectState = s;
                            this.$onComplete = l0;
                            this.$selectedIndexList = snapshotStateList0;
                            this.$dismiss = a0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            MultipleImageSelectorKt.access$confirmTrackerClickEvent(this.$selectState);
                            this.$onComplete.invoke(this.$selectedIndexList);
                            this.$dismiss.invoke();
                        }
                    };
                    ((s)o0).updateRememberedValue(object1);
                }
                ((s)o0).endReplaceGroup();
                MultipleImageSelectorKt.access$TopBar(v1, ((a)object0), ((a)object1), ((s)o0), 0, 0);
            }
        }, ((s)o1), 54), b.rememberComposableLambda(0x75CA4B0A, true, new r(list0, s, v, ((SnapshotStateList)object0)) {
            final int $fixedImageIndex;
            final List $imageList;
            final String $selectState;
            final SnapshotStateList $selectedIndexList;

            {
                this.$imageList = list0;
                this.$selectState = s;
                this.$fixedImageIndex = v;
                this.$selectedIndexList = snapshotStateList0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((G)object0), ((a)object1), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(G g0, a a0, o o0, int v) {
                A.checkNotNullParameter(g0, "$this$SelectorBottomSheet");
                A.checkNotNullParameter(a0, "dismiss");
                if((v & 14) == 0) {
                    v |= (((s)o0).changed(g0) ? 4 : 2);
                }
                if((v & 651) == 130 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                w w0 = G.weight$default(g0, w.Companion, 1.0f, false, 2, null);
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xD4ED2A49, true, new r(this.$fixedImageIndex, this.$selectedIndexList) {
                    final int $fixedImageIndex;
                    final String $selectState;
                    final SnapshotStateList $selectedIndexList;

                    {
                        this.$selectState = s;
                        this.$fixedImageIndex = v;
                        this.$selectedIndexList = snapshotStateList0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((w)object0), ((SelectorImageDate)object1), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(w w0, SelectorImageDate selectorImageDate0, o o0, int v) {
                        A.checkNotNullParameter(w0, "modifier");
                        A.checkNotNullParameter(selectorImageDate0, "item");
                        int v1 = (v & 14) == 0 ? v | (((s)o0).changed(w0) ? 4 : 2) : v;
                        if((v & 0x70) == 0) {
                            v1 |= (((s)o0).changed(selectorImageDate0) ? 0x20 : 16);
                        }
                        if((v1 & 731) == 0x92 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        ((s)o0).startReplaceGroup(0x8856006B);
                        boolean z = ((s)o0).changed(this.$selectState);
                        boolean z1 = ((s)o0).changed(this.$fixedImageIndex);
                        String s = this.$selectState;
                        int v2 = this.$fixedImageIndex;
                        SnapshotStateList snapshotStateList0 = this.$selectedIndexList;
                        Object object0 = ((s)o0).rememberedValue();
                        if((((v1 & 0x70) == 0x20 ? 1 : 0) | (z | z1)) != 0 || object0 == o.Companion.getEmpty()) {
                            object0 = new a(v2, selectorImageDate0, snapshotStateList0) {
                                final int $fixedImageIndex;
                                final SelectorImageDate $item;
                                final String $selectState;
                                final SnapshotStateList $selectedIndexList;

                                {
                                    this.$selectState = s;
                                    this.$fixedImageIndex = v;
                                    this.$item = selectorImageDate0;
                                    this.$selectedIndexList = snapshotStateList0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    String s = this.$selectState;
                                    if(s != null) {
                                        MultipleImageSelectorKt.access$selectImageClickEvent(s);
                                    }
                                    if(this.$fixedImageIndex == this.$item.getIndex()) {
                                        return;
                                    }
                                    if(this.$selectedIndexList.contains(this.$item.getIndex())) {
                                        this.$selectedIndexList.remove(Integer.valueOf(this.$item.getIndex()));
                                        return;
                                    }
                                    this.$selectedIndexList.add(this.$item.getIndex());
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        MultipleImageSelectorKt.access$ImageItem(ClickableKt.clickable-XHw0xAI$default(w0, false, null, null, ((a)object0), 7, null), selectorImageDate0.getUri(), this.$selectedIndexList.contains(selectorImageDate0.getIndex()), ((s)o0), 0, 0);
                    }
                }, o0, 54);
                SelectorGridKt.SelectorGrid(w0, this.$imageList, a1, o0, 0x1C0);
            }
        }, ((s)o1), 54), b.rememberComposableLambda(0x2F14E667, true, new q(((SnapshotStateList)object0), list0, s, v) {
            final int $fixedImageIndex;
            final List $imageList;
            final String $selectState;
            final SnapshotStateList $selectedIndexList;

            {
                this.$selectedIndexList = snapshotStateList0;
                this.$imageList = list0;
                this.$selectState = s;
                this.$fixedImageIndex = v;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((G)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(G g0, o o0, int v) {
                A.checkNotNullParameter(g0, "$this$SelectorBottomSheet");
                if((v & 81) == 16 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                MultipleImageSelectorKt.access$BottomBar(this.$selectedIndexList.size() == this.$imageList.size(), new l(this.$selectedIndexList, this.$fixedImageIndex, this.$imageList) {
                    final int $fixedImageIndex;
                    final List $imageList;
                    final String $selectState;
                    final SnapshotStateList $selectedIndexList;

                    {
                        this.$selectState = s;
                        this.$selectedIndexList = snapshotStateList0;
                        this.$fixedImageIndex = v;
                        this.$imageList = list0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Boolean)object0).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        String s = this.$selectState;
                        if(s != null) {
                            MultipleImageSelectorKt.access$selectAllClickEvent(s);
                        }
                        this.$selectedIndexList.clear();
                        if(z) {
                            this.$selectedIndexList.add(this.$fixedImageIndex);
                            return;
                        }
                        SnapshotStateList snapshotStateList0 = this.$selectedIndexList;
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$imageList, 10));
                        for(Object object0: this.$imageList) {
                            arrayList0.add(((SelectorImageDate)object0).getIndex());
                        }
                        snapshotStateList0.addAll(arrayList0);
                    }
                }, o0, 0);
            }
        }, ((s)o1), 54), ((s)o1), v1 >> 12 & 14 | 0xDB0, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, v, s, l0, a1, v1, v2) {
                final int $$changed;
                final int $$default;
                final int $fixedImageIndex;
                final List $imageList;
                final l $onComplete;
                final a $onDismiss;
                final String $selectState;

                {
                    this.$imageList = list0;
                    this.$fixedImageIndex = v;
                    this.$selectState = s;
                    this.$onComplete = l0;
                    this.$onDismiss = a0;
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
                    MultipleImageSelectorKt.MultipleImageSelector(this.$imageList, this.$fixedImageIndex, this.$selectState, this.$onComplete, this.$onDismiss, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1 INSTANCE;

            static {
                com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1.INSTANCE = new com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1();
            }

            public com.kakao.kandinsky.selector.MultipleImageSelectorKt.MultipleImageSelector.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    private static final void PreviewMultipleImageSelector(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xCFDD185F);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.MultipleImageSelectorKt.INSTANCE.getLambda-1$selector_release(), o1, 6);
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
                    MultipleImageSelectorKt.access$PreviewMultipleImageSelector(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TopBar(int v, a a0, a a1, o o0, int v1, int v2) {
        a a2;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-947220590);
        if((v2 & 1) == 0) {
            v3 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x70) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x380) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v3 & 731) != 0x92 || !((s)o1).getSkipping()) {
            a a3 = (v2 & 2) == 0 ? a0 : com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1.INSTANCE;
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, 50.0f), 0.0f, 1, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a4 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a4);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            ButtonKt.TextButton(a3, PaddingKt.padding-qDBjuR0$default(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterStart()), 6.0f, 0.0f, 0.0f, 0.0f, 14, null), false, null, null, null, null, null, null, ComposableSingletons.MultipleImageSelectorKt.INSTANCE.getLambda-2$selector_release(), ((s)o1), v3 >> 3 & 14 | 0x30000000, 508);
            w w2 = BoxScopeInstance.INSTANCE.align(t0, d0.getCenter());
            k0 k00 = W0.INSTANCE.getTypography(((s)o1), W0.$stable).getHeadlineLarge();
            long v5 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getInverseOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g(Z.k.stringResource(string.multiple_selector_title, ((s)o1), 0), w2, v5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 0, 0, 0xFFF8);
            ButtonKt.TextButton(a1, PaddingKt.padding-qDBjuR0$default(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterEnd()), 6.0f, 0.0f, 0.0f, 0.0f, 14, null), false, null, null, null, null, null, null, b.rememberComposableLambda(0xDE5EFF98, true, new q(v) {
                final int $selectedCount;

                {
                    this.$selectedCount = v;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(X0 x00, o o0, int v) {
                    A.checkNotNullParameter(x00, "$this$TextButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    String s = Z.k.stringResource(string.multiple_selector_adjust, new Object[]{this.$selectedCount}, o0, 0x40);
                    k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getHeadlineMedium();
                    TextKt.Text--4IGK_g(s, null, W0.INSTANCE.getColorScheme(o0, W0.$stable).getPrimary-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFFA);
                }
            }, ((s)o1), 54), ((s)o1), v3 >> 6 & 14 | 0x30000000, 508);
            ((s)o1).endNode();
            a2 = a3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            a2 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, a2, a1, v1, v2) {
                final int $$changed;
                final int $$default;
                final a $onClickCancel;
                final a $onClickComplete;
                final int $selectedCount;

                {
                    this.$selectedCount = v;
                    this.$onClickCancel = a0;
                    this.$onClickComplete = a1;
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
                    MultipleImageSelectorKt.access$TopBar(this.$selectedCount, this.$onClickCancel, this.$onClickComplete, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1.INSTANCE = new com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1();
            }

            public com.kakao.kandinsky.selector.MultipleImageSelectorKt.TopBar.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final void access$BottomBar(boolean z, l l0, o o0, int v) {
        MultipleImageSelectorKt.BottomBar(z, l0, o0, v);
    }

    public static final void access$ImageItem(w w0, String s, boolean z, o o0, int v, int v1) {
        MultipleImageSelectorKt.ImageItem(w0, s, z, o0, v, v1);
    }

    public static final void access$PreviewMultipleImageSelector(o o0, int v) {
        MultipleImageSelectorKt.PreviewMultipleImageSelector(o0, v);
    }

    public static final void access$TopBar(int v, a a0, a a1, o o0, int v1, int v2) {
        MultipleImageSelectorKt.TopBar(v, a0, a1, o0, v1, v2);
    }

    public static final void access$cancelTrackerClickEvent(String s) {
        MultipleImageSelectorKt.cancelTrackerClickEvent(s);
    }

    public static final void access$confirmTrackerClickEvent(String s) {
        MultipleImageSelectorKt.confirmTrackerClickEvent(s);
    }

    public static final void access$selectAllClickEvent(String s) {
        MultipleImageSelectorKt.selectAllClickEvent(s);
    }

    public static final void access$selectImageClickEvent(String s) {
        MultipleImageSelectorKt.selectImageClickEvent(s);
    }

    private static final void cancelTrackerClickEvent(String s) {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "cancel-multi-" + s, null, null, 12, null);
    }

    private static final void confirmTrackerClickEvent(String s) {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "applyall-multi-" + s, null, "applyall", 4, null);
    }

    private static final void selectAllClickEvent(String s) {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "selectall-" + s, null, "selectall", 4, null);
    }

    private static final void selectImageClickEvent(String s) {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "selectimage-" + s, null, "selectimage", 4, null);
    }
}

