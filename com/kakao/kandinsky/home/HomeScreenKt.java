package com.kakao.kandinsky.home;

import B.j;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.k;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.r;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.feature.home.R.drawable;
import com.kakao.kandinsky.designsystem.common.KDButtonDefaults;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.common.MenuButtonKt;
import com.kakao.kandinsky.designsystem.common.MenuListKt;
import com.kakao.kandinsky.designsystem.common.PreviewSpacerKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.designsystem.theme.ColorKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import com.kakao.kandinsky.home.contract.HomeMenu;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001A\u0089\u0001\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00000\u000B2\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00000\u000B2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00000\u000E2\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00000\u000B2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00000\u000EH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001A\u001D\u0010\u0016\u001A\u00020\u00002\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00000\u000BH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001A\u001D\u0010\u0018\u001A\u00020\u00002\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00000\u000BH\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001A-\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00000\u000BH\u0003¢\u0006\u0004\b\u0019\u0010\u001A\u001A;\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\f\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00000\u000EH\u0003¢\u0006\u0004\b\u001C\u0010\u001D¨\u0006\u001E"}, d2 = {"Lkotlin/L;", "PreviewHomeScreen", "(Landroidx/compose/runtime/o;I)V", "Landroidx/compose/foundation/ScrollState;", "scrollStable", "", "currentIndex", "totalCount", "", "Lcom/kakao/kandinsky/home/contract/HomeMenu;", "menu", "Lkotlin/Function0;", "onClickConfirm", "onClickFinish", "Lkotlin/Function1;", "onClickMenu", "onClickImagePick", "LO/l;", "updatePreviewBounds", "HomeScreen", "(Landroidx/compose/foundation/ScrollState;IILjava/util/List;LU7/a;LU7/a;LU7/l;LU7/a;LU7/l;Landroidx/compose/runtime/o;II)V", "onClick", "CancelButton", "(LU7/a;Landroidx/compose/runtime/o;I)V", "ConfirmButton", "ImageIndex", "(IILU7/a;Landroidx/compose/runtime/o;I)V", "menuList", "BottomBar", "(Landroidx/compose/foundation/ScrollState;Ljava/util/List;LU7/l;Landroidx/compose/runtime/o;II)V", "home_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class HomeScreenKt {
    private static final void BottomBar(ScrollState scrollState0, List list0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x7EA29A31);
        if((v1 & 1) == 0) {
            v2 = v;
        }
        else {
            scrollState0 = ScrollKt.rememberScrollState(0, o1, 0, 1);
            v2 = v & -15;
        }
        MenuListKt.MenuList(OrientationKt.byOrientation$default(w.Companion, com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1.INSTANCE, null, 2, null), scrollState0, b.rememberComposableLambda(0x965E87DD, true, new p(list0, l0) {
            final List $menuList;
            final l $onClickMenu;

            {
                this.$menuList = list0;
                this.$onClickMenu = l0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                l l0 = this.$onClickMenu;
                for(Object object0: this.$menuList) {
                    HomeMenu homeMenu0 = (HomeMenu)object0;
                    String s = k.stringResource(homeMenu0.getTitle(), o0, 0);
                    int v1 = homeMenu0.getIcon();
                    ((s)o0).startReplaceGroup(0x2405DC3E);
                    boolean z = ((s)o0).changed(l0);
                    boolean z1 = ((s)o0).changed(homeMenu0);
                    Object object1 = ((s)o0).rememberedValue();
                    if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                        object1 = new a(homeMenu0) {
                            final HomeMenu $it;
                            final l $onClickMenu;

                            {
                                this.$onClickMenu = l0;
                                this.$it = homeMenu0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onClickMenu.invoke(this.$it);
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    ((s)o0).endReplaceGroup();
                    MenuButtonKt.MenuIconTextButton(v1, s, ((a)object1), ((s)o0), 0);
                }
            }
        }, o1, 54), o1, v2 << 3 & 0x70 | 0x180, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(scrollState0, list0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final List $menuList;
                final l $onClickMenu;
                final ScrollState $scrollStable;

                {
                    this.$scrollStable = scrollState0;
                    this.$menuList = list0;
                    this.$onClickMenu = l0;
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
                    HomeScreenKt.access$BottomBar(this.$scrollStable, this.$menuList, this.$onClickMenu, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1.INSTANCE = new com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1();
            }

            public com.kakao.kandinsky.home.HomeScreenKt.BottomBar.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x61E9AC0E);
                w w1 = SizeKt.height-3ABfNKs(w0, 108.0f);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    private static final void CancelButton(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(2078700040);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 11) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.defaultMinSize-VpY3zN4(w.Companion, 48.0f, 28.0f);
            j j0 = B.k.RoundedCornerShape(100);
            long v2 = ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable));
            w w1 = androidx.compose.ui.draw.q.shadow-s4CzXII$default(w0, 4.0f, j0, false, ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable)), v2, 4, null);
            j j1 = B.k.RoundedCornerShape(100);
            r r0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnBackground-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, null));
            long v3 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
            long v4 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getBackground-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
            KDButtonKt.KDButton(a0, w1, false, j1, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, v4, v3, 0L, 0L, o1, KDButtonDefaults.$stable << 15, 25), r0, PaddingKt.PaddingValues-YgX7TsA(12.0f, 5.0f), null, ComposableSingletons.HomeScreenKt.INSTANCE.getLambda-2$home_release(), o1, v1 & 14 | 0x6180000, 0x84);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, v) {
                final int $$changed;
                final a $onClick;

                {
                    this.$onClick = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    HomeScreenKt.access$CancelButton(this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void ConfirmButton(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xF1F2569E);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 11) != 2 || !((s)o1).getSkipping()) {
            j j0 = B.k.RoundedCornerShape(100);
            w w0 = SizeKt.defaultMinSize-VpY3zN4(w.Companion, 48.0f, 28.0f);
            long v2 = ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable));
            w w1 = androidx.compose.ui.draw.q.shadow-s4CzXII$default(w0, 4.0f, j0, false, ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable)), v2, 4, null);
            O0 o00 = PaddingKt.PaddingValues-YgX7TsA(12.0f, 5.0f);
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getSecondary-0d7_KjU();
            long v4 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getPrimary-0d7_KjU();
            KDButtonKt.KDButton(a0, w1, false, j0, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, v4, v3, 0L, 0L, o1, KDButtonDefaults.$stable << 15, 25), null, o00, null, ComposableSingletons.HomeScreenKt.INSTANCE.getLambda-3$home_release(), o1, v1 & 14 | 0x6180000, 0xA4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, v) {
                final int $$changed;
                final a $onClick;

                {
                    this.$onClick = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    HomeScreenKt.access$ConfirmButton(this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void HomeScreen(ScrollState scrollState0, int v, int v1, List list0, a a0, a a1, l l0, a a2, l l1, o o0, int v2, int v3) {
        A.checkNotNullParameter(list0, "menu");
        A.checkNotNullParameter(a0, "onClickConfirm");
        A.checkNotNullParameter(a1, "onClickFinish");
        A.checkNotNullParameter(l0, "onClickMenu");
        A.checkNotNullParameter(a2, "onClickImagePick");
        A.checkNotNullParameter(l1, "updatePreviewBounds");
        o o1 = ((s)o0).startRestartGroup(-1857205947);
        ScrollState scrollState1 = (v3 & 1) == 0 ? scrollState0 : ScrollKt.rememberScrollState(0, o1, 0, 1);
        ((s)o1).startReplaceGroup(0xD08101B8);
        if(((s)o1).consume(OrientationKt.getLocalOrientation()) == Orientation.Landscape) {
            BoxKt.Box(PreviewSpacerKt.onBoundsChanged(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), l1), ((s)o1), 0);
        }
        ((s)o1).endReplaceGroup();
        l l2 = ((s)o1).consume(OrientationKt.getLocalOrientation()) == Orientation.Portrait ? l1 : com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1.INSTANCE;
        RotatableScreenKt.RotatableScreen-FHprtrg(null, null, l2, b.rememberComposableLambda(-2072219101, true, new p(a1, v1, v, a2, a0) {
            final int $currentIndex;
            final a $onClickConfirm;
            final a $onClickFinish;
            final a $onClickImagePick;
            final int $totalCount;

            {
                this.$onClickFinish = a0;
                this.$totalCount = v;
                this.$currentIndex = v1;
                this.$onClickImagePick = a1;
                this.$onClickConfirm = a2;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 50.0f), 20.0f, 0.0f, 2, null);
                a a0 = this.$onClickFinish;
                int v1 = this.$totalCount;
                int v2 = this.$currentIndex;
                a a1 = this.$onClickImagePick;
                a a2 = this.$onClickConfirm;
                n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), g.Companion.getCenterVertically(), o0, 54);
                int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                F f0 = ((s)o0).getCurrentCompositionLocalMap();
                w w1 = n.materializeModifier(((s)o0), w0);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a3 = f1.getConstructor();
                if(((s)o0).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)o0).startReusableNode();
                if(((s)o0).getInserting()) {
                    ((s)o0).createNode(a3);
                }
                else {
                    ((s)o0).useNode();
                }
                o o1 = Updater.constructor-impl(((s)o0));
                p p0 = z.e(f1, o1, n00, o1, f0);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v3)) {
                    z.w(v3, ((s)o1), v3, p0);
                }
                Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                HomeScreenKt.access$CancelButton(a0, ((s)o0), 0);
                ((s)o0).startReplaceGroup(0xDB3D6B7A);
                if(v1 > 1) {
                    HomeScreenKt.access$ImageIndex(v2, v1, a1, ((s)o0), 0);
                }
                ((s)o0).endReplaceGroup();
                HomeScreenKt.access$ConfirmButton(a2, ((s)o0), 0);
                ((s)o0).endNode();
            }
        }, ((s)o1), 54), b0.Companion.getTransparent-0d7_KjU(), b.rememberComposableLambda(0x11D9F925, true, new p(scrollState1, list0, l0) {
            final List $menu;
            final l $onClickMenu;
            final ScrollState $scrollStable;

            {
                this.$scrollStable = scrollState0;
                this.$menu = list0;
                this.$onClickMenu = l0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                HomeScreenKt.access$BottomBar(this.$scrollStable, this.$menu, this.$onClickMenu, o0, 0x40, 0);
            }
        }, ((s)o1), 54), ((s)o1), 0x36C00, 3);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(scrollState1, v, v1, list0, a0, a1, l0, a2, l1, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $currentIndex;
                final List $menu;
                final a $onClickConfirm;
                final a $onClickFinish;
                final a $onClickImagePick;
                final l $onClickMenu;
                final ScrollState $scrollStable;
                final int $totalCount;
                final l $updatePreviewBounds;

                {
                    this.$scrollStable = scrollState0;
                    this.$currentIndex = v;
                    this.$totalCount = v1;
                    this.$menu = list0;
                    this.$onClickConfirm = a0;
                    this.$onClickFinish = a1;
                    this.$onClickMenu = l0;
                    this.$onClickImagePick = a2;
                    this.$updatePreviewBounds = l1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    HomeScreenKt.HomeScreen(this.$scrollStable, this.$currentIndex, this.$totalCount, this.$menu, this.$onClickConfirm, this.$onClickFinish, this.$onClickMenu, this.$onClickImagePick, this.$updatePreviewBounds, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1 INSTANCE;

            static {
                com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1.INSTANCE = new com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1();
            }

            public com.kakao.kandinsky.home.HomeScreenKt.HomeScreen.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((O.l)object0));
                return L.INSTANCE;
            }

            public final void invoke(O.l l0) {
                A.checkNotNullParameter(l0, "<anonymous parameter 0>");
            }
        }

    }

    private static final void ImageIndex(int v, int v1, a a0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-2096984905);
        int v3 = (v2 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x70) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v3 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.defaultMinSize-VpY3zN4(w.Companion, 48.0f, 28.0f);
            j j0 = B.k.RoundedCornerShape(100);
            long v4 = ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable));
            w w1 = androidx.compose.ui.draw.q.shadow-s4CzXII$default(w0, 4.0f, j0, false, ColorKt.getShadow(W0.INSTANCE.getColorScheme(o1, W0.$stable)), v4, 4, null);
            j j1 = B.k.RoundedCornerShape(100);
            r r0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnBackground-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, null));
            long v5 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getBackground-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
            long v6 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
            KDButtonKt.KDButton(a0, w1, false, j1, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, v5, v6, 0L, 0L, o1, KDButtonDefaults.$stable << 15, 25), r0, PaddingKt.PaddingValues-YgX7TsA(20.0f, 7.0f), null, b.rememberComposableLambda(0xADF0B5EE, true, new q(v1, v) {
                final int $currentIndex;
                final int $totalCount;

                {
                    this.$totalCount = v;
                    this.$currentIndex = v1;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$KDButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    int v1 = this.$totalCount;
                    int v2 = this.$currentIndex;
                    t t0 = w.Companion;
                    n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o0, 0x30);
                    int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w0 = n.materializeModifier(((s)o0), t0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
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
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v3)) {
                        z.w(v3, ((s)o1), v3, p0);
                    }
                    Updater.set-impl(((s)o1), w0, f1.getSetModifier());
                    ((s)o0).startReplaceGroup(-715412308);
                    e e0 = new e(0, 1, null);
                    W0 w00 = W0.INSTANCE;
                    int v4 = W0.$stable;
                    int v5 = e0.pushStyle(new S(w00.getColorScheme(((s)o0), v4).getSecondary-0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
                    try {
                        e0.append(String.valueOf(v2 + 1));
                    }
                    catch(Throwable throwable0) {
                        e0.pop(v5);
                        throw throwable0;
                    }
                    e0.pop(v5);
                    e0.append(" / " + v1);
                    i i0 = e0.toAnnotatedString();
                    ((s)o0).endReplaceGroup();
                    k0 k00 = w00.getTypography(((s)o0), v4).getBodySmall();
                    TextKt.Text-IbK3jfQ(i0, PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, 1.0f, 7, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k00, ((s)o0), 0x30, 0, 0x1FFFC);
                    i1.Spacer(SizeKt.width-3ABfNKs(t0, 6.0f), ((s)o0), 6);
                    IconKt.Icon-ww6aTOc(Z.g.painterResource(drawable.action_fold_small, ((s)o0), 0), null, null, 0L, ((s)o0), 56, 12);
                    ((s)o0).endNode();
                }
            }, o1, 54), o1, v3 >> 6 & 14 | 0x6180000, 0x84);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, v1, a0, v2) {
                final int $$changed;
                final int $currentIndex;
                final a $onClickImagePick;
                final int $totalCount;

                {
                    this.$currentIndex = v;
                    this.$totalCount = v1;
                    this.$onClickImagePick = a0;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    HomeScreenKt.access$ImageIndex(this.$currentIndex, this.$totalCount, this.$onClickImagePick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void PreviewHomeScreen(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7D3D8D8F);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.HomeScreenKt.INSTANCE.getLambda-1$home_release(), o1, 6);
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
                    HomeScreenKt.access$PreviewHomeScreen(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$BottomBar(ScrollState scrollState0, List list0, l l0, o o0, int v, int v1) {
        HomeScreenKt.BottomBar(scrollState0, list0, l0, o0, v, v1);
    }

    public static final void access$CancelButton(a a0, o o0, int v) {
        HomeScreenKt.CancelButton(a0, o0, v);
    }

    public static final void access$ConfirmButton(a a0, o o0, int v) {
        HomeScreenKt.ConfirmButton(a0, o0, v);
    }

    public static final void access$ImageIndex(int v, int v1, a a0, o o0, int v2) {
        HomeScreenKt.ImageIndex(v, v1, a0, o0, v2);
    }

    public static final void access$PreviewHomeScreen(o o0, int v) {
        HomeScreenKt.PreviewHomeScreen(o0, v);
    }
}

