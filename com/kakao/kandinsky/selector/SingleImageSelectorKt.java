package com.kakao.kandinsky.selector;

import U7.a;
import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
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
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001AG\u0010\f\u001A\u00020\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001A\u00020\u00062\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\b2\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00000\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001A\u001F\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00000\nH\u0003¢\u0006\u0004\b\u000F\u0010\u0010\u001A1\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0017\u001A\u00020\u0015H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001A"}, d2 = {"Lkotlin/L;", "PreviewSingleImageSelector", "(Landroidx/compose/runtime/o;I)V", "", "Lcom/kakao/kandinsky/selector/SelectorImageDate;", "imageList", "", "selectedIndex", "Lkotlin/Function1;", "onSelect", "Lkotlin/Function0;", "onDismiss", "SingleImageSelector", "(Ljava/util/List;ILU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "onClickCancel", "TopBar", "(LU7/a;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/ui/w;", "modifier", "", "uri", "", "isSelected", "isEdited", "ImageItem", "(Landroidx/compose/ui/w;Ljava/lang/String;ZZLandroidx/compose/runtime/o;II)V", "selector_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SingleImageSelectorKt {
    private static final void ImageItem(w w0, String s, boolean z, boolean z1, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x1B5DB695);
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
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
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
            t t0 = w.Companion;
            KDAsyncImageKt.AsyncImage(s, false, null, SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), null, B.Companion.getCrop(), ((s)o1), v2 >> 3 & 14 | 200064, 18);
            ((s)o1).startReplaceGroup(0xE3B992CA);
            if(z) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getPrimary-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), ((s)o1), 0);
                w w4 = boxScopeInstance0.align(t0, d0.getCenter());
                IconKt.Icon-ww6aTOc(Z.g.painterResource(drawable.icon_action_check_color_white, ((s)o1), 0), null, w4, b0.Companion.getUnspecified-0d7_KjU(), ((s)o1), 0xC38, 0);
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).startReplaceGroup(0xB02B16);
            if(z1) {
                w w5 = PaddingKt.padding-3ABfNKs(boxScopeInstance0.align(t0, d0.getBottomEnd()), 7.0f);
                IconKt.Icon-ww6aTOc(Z.g.painterResource(drawable.icon_edited_notice_dot, ((s)o1), 0), null, w5, b0.Companion.getUnspecified-0d7_KjU(), ((s)o1), 0xC38, 0);
            }
            boolean z2 = !z.B(((s)o1));
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, s, z, z1, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $isEdited;
                final boolean $isSelected;
                final w $modifier;
                final String $uri;

                {
                    this.$modifier = w0;
                    this.$uri = s;
                    this.$isSelected = z;
                    this.$isEdited = z1;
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
                    SingleImageSelectorKt.access$ImageItem(this.$modifier, this.$uri, this.$isSelected, this.$isEdited, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void PreviewSingleImageSelector(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x41C34FCF);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.SingleImageSelectorKt.INSTANCE.getLambda-1$selector_release(), o1, 6);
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
                    SingleImageSelectorKt.access$PreviewSingleImageSelector(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SingleImageSelector(List list0, int v, l l0, a a0, o o0, int v1) {
        A.checkNotNullParameter(list0, "imageList");
        A.checkNotNullParameter(l0, "onSelect");
        A.checkNotNullParameter(a0, "onDismiss");
        o o1 = ((s)o0).startRestartGroup(0xE5F801BD);
        SelectorBottomSheetKt.SelectorBottomSheet(a0, ComposableSingletons.SingleImageSelectorKt.INSTANCE.getLambda-2$selector_release(), b.rememberComposableLambda(0xE4050FE3, true, new r(list0, l0, v) {
            final List $imageList;
            final l $onSelect;
            final int $selectedIndex;

            {
                this.$imageList = list0;
                this.$onSelect = l0;
                this.$selectedIndex = v;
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
                int v1 = (v & 14) == 0 ? (((s)o0).changed(g0) ? 4 : 2) | v : v;
                if((v & 0x70) == 0) {
                    v1 |= (((s)o0).changedInstance(a0) ? 0x20 : 16);
                }
                if((v1 & 731) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                w w0 = G.weight$default(g0, w.Companion, 1.0f, false, 2, null);
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0x2B154204, true, new r(a0, this.$selectedIndex) {
                    final a $dismiss;
                    final l $onSelect;
                    final int $selectedIndex;

                    {
                        this.$onSelect = l0;
                        this.$dismiss = a0;
                        this.$selectedIndex = v;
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
                        ((s)o0).startReplaceGroup(0xC90DA567);
                        boolean z = ((s)o0).changed(this.$onSelect);
                        boolean z1 = false;
                        boolean z2 = ((s)o0).changed(this.$dismiss);
                        l l0 = this.$onSelect;
                        a a0 = this.$dismiss;
                        Object object0 = ((s)o0).rememberedValue();
                        if(((v1 & 0x70) == 0x20 | z | z2) != 0 || object0 == o.Companion.getEmpty()) {
                            object0 = new a(selectorImageDate0, a0) {
                                final a $dismiss;
                                final SelectorImageDate $item;
                                final l $onSelect;

                                {
                                    this.$onSelect = l0;
                                    this.$item = selectorImageDate0;
                                    this.$dismiss = a0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", "selectimage", null, "selectimage", 4, null);
                                    this.$onSelect.invoke(this.$item.getIndex());
                                    this.$dismiss.invoke();
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        w w1 = ClickableKt.clickable-XHw0xAI$default(w0, false, null, null, ((a)object0), 7, null);
                        String s = selectorImageDate0.getUri();
                        if(selectorImageDate0.getIndex() == this.$selectedIndex) {
                            z1 = true;
                        }
                        SingleImageSelectorKt.access$ImageItem(w1, s, z1, selectorImageDate0.isEdited(), ((s)o0), 0, 0);
                    }
                }, o0, 54);
                SelectorGridKt.SelectorGrid(w0, this.$imageList, a1, o0, 0x1C0);
            }
        }, o1, 54), null, o1, v1 >> 9 & 14 | 0x1B0, 8);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, v, l0, a0, v1) {
                final int $$changed;
                final List $imageList;
                final a $onDismiss;
                final l $onSelect;
                final int $selectedIndex;

                {
                    this.$imageList = list0;
                    this.$selectedIndex = v;
                    this.$onSelect = l0;
                    this.$onDismiss = a0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SingleImageSelectorKt.SingleImageSelector(this.$imageList, this.$selectedIndex, this.$onSelect, this.$onDismiss, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TopBar(a a0, o o0, int v, int v1) {
        a a1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1946600603);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 11) != 2 || !((s)o1).getSkipping()) {
            a1 = (v1 & 1) == 0 ? a0 : com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1.INSTANCE;
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, 50.0f), 0.0f, 1, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a2 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a2);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            ButtonKt.TextButton(a1, PaddingKt.padding-qDBjuR0$default(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterStart()), 6.0f, 0.0f, 0.0f, 0.0f, 14, null), false, null, null, null, null, null, null, ComposableSingletons.SingleImageSelectorKt.INSTANCE.getLambda-3$selector_release(), ((s)o1), v2 & 14 | 0x30000000, 508);
            w w2 = BoxScopeInstance.INSTANCE.align(t0, d0.getCenter());
            k0 k00 = W0.INSTANCE.getTypography(((s)o1), W0.$stable).getHeadlineLarge();
            long v4 = W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getInverseOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g(Z.k.stringResource(string.single_selector_title, ((s)o1), 0), w2, v4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 0, 0, 0xFFF8);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $onClickCancel;

                {
                    this.$onClickCancel = a0;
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
                    SingleImageSelectorKt.access$TopBar(this.$onClickCancel, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1.INSTANCE = new com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1();
            }

            public com.kakao.kandinsky.selector.SingleImageSelectorKt.TopBar.1() {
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

    public static final void access$ImageItem(w w0, String s, boolean z, boolean z1, o o0, int v, int v1) {
        SingleImageSelectorKt.ImageItem(w0, s, z, z1, o0, v, v1);
    }

    public static final void access$PreviewSingleImageSelector(o o0, int v) {
        SingleImageSelectorKt.PreviewSingleImageSelector(o0, v);
    }

    public static final void access$TopBar(a a0, o o0, int v, int v1) {
        SingleImageSelectorKt.TopBar(a0, o0, v, v1);
    }
}

