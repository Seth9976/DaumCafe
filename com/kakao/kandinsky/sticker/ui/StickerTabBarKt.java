package com.kakao.kandinsky.sticker.ui;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.g;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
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
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.common.KDButtonDefaults;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.sticker.contract.StickerGroup;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\b\u001AU\u0010\n\u001A\u00020\u00052\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000B\u001AU\u0010\r\u001A\u00020\u00052\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0003\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000E\u001AU\u0010\u000F\u001A\u00020\u00052\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0003\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u000F\u0010\u000E\u001A3\u0010\u0014\u001A\u00020\u00052\u0006\u0010\u0010\u001A\u00020\u00012\u0006\u0010\u0012\u001A\u00020\u00112\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001A\u001D\u0010\u0016\u001A\u00020\u00052\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001A\u001D\u0010\u0018\u001A\u00020\u00052\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"LD8/e;", "Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "groupList", "selectedGroup", "Lkotlin/Function1;", "Lkotlin/L;", "onClickGroup", "Lkotlin/Function0;", "onClickDelete", "onClickFold", "StickerTabBar", "(LD8/e;Lcom/kakao/kandinsky/sticker/contract/StickerGroup;LU7/l;LU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "", "StickerHorizontalTabBar", "(Ljava/util/List;Lcom/kakao/kandinsky/sticker/contract/StickerGroup;LU7/l;LU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "StickerVerticalTabBar", "stickerGroup", "", "isSelected", "onClick", "StickerGroupButton", "(Lcom/kakao/kandinsky/sticker/contract/StickerGroup;ZLU7/l;Landroidx/compose/runtime/o;I)V", "DeleteAllButton", "(LU7/a;Landroidx/compose/runtime/o;I)V", "FoldButton", "sticker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class StickerTabBarKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[Orientation.values().length];
            try {
                arr_v[Orientation.Portrait.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Orientation.Landscape.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private static final void DeleteAllButton(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD6EFA486);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 11) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-VpY3zN4(w.Companion, 40.0f, 44.0f);
            long v2 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            KDButtonKt.KDIconButton(a0, w0, false, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v2, 0L, 0L, o1, KDButtonDefaults.$stable << 15, 27), null, ComposableSingletons.StickerTabBarKt.INSTANCE.getLambda-1$sticker_release(), o1, v1 & 14 | 0x30030, 20);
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
                    StickerTabBarKt.access$DeleteAllButton(this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void FoldButton(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-800369939);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 11) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-3ABfNKs(w.Companion, 40.0f);
            long v2 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getOnSecondaryContainer-0d7_KjU();
            KDButtonKt.KDIconButton(a0, w0, false, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v2, 0L, 0L, o1, KDButtonDefaults.$stable << 15, 27), null, ComposableSingletons.StickerTabBarKt.INSTANCE.getLambda-2$sticker_release(), o1, v1 & 14 | 0x30030, 20);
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
                    StickerTabBarKt.access$FoldButton(this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void StickerGroupButton(StickerGroup stickerGroup0, boolean z, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE2B114CD);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(stickerGroup0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-3ABfNKs(w.Companion, 40.0f);
            ((s)o1).startReplaceGroup(0xB05731CD);
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new a(l0, stickerGroup0) {
                    final l $onClick;
                    final StickerGroup $stickerGroup;

                    {
                        this.$onClick = l0;
                        this.$stickerGroup = stickerGroup0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onClick.invoke(this.$stickerGroup);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            KDButtonKt.KDButton(((a)object0), w0, !z, null, null, null, null, null, b.rememberComposableLambda(0x7F3483C4, true, new q(z, stickerGroup0) {
                final boolean $isSelected;
                final StickerGroup $stickerGroup;

                {
                    this.$isSelected = z;
                    this.$stickerGroup = stickerGroup0;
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
                    Painter painter0 = g.painterResource((this.$isSelected ? this.$stickerGroup.getMenuIconOn() : this.$stickerGroup.getMenuIcon()), o0, 0);
                    w w0 = SizeKt.size-3ABfNKs(w.Companion, 28.0f);
                    ImageKt.Image(painter0, this.$stickerGroup.getName(), w0, null, null, 0.0f, null, o0, 392, 120);
                }
            }, ((s)o1), 54), ((s)o1), 0x6000030, 0xF8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(stickerGroup0, z, l0, v) {
                final int $$changed;
                final boolean $isSelected;
                final l $onClick;
                final StickerGroup $stickerGroup;

                {
                    this.$stickerGroup = stickerGroup0;
                    this.$isSelected = z;
                    this.$onClick = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerTabBarKt.access$StickerGroupButton(this.$stickerGroup, this.$isSelected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void StickerHorizontalTabBar(List list0, StickerGroup stickerGroup0, l l0, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(list0, "groupList");
        A.checkNotNullParameter(stickerGroup0, "selectedGroup");
        A.checkNotNullParameter(l0, "onClickGroup");
        A.checkNotNullParameter(a0, "onClickDelete");
        A.checkNotNullParameter(a1, "onClickFold");
        o o1 = ((s)o0).startRestartGroup(0x22A7BA9A);
        t t0 = w.Companion;
        w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(t0, 44.0f), 0.0f, 1, null);
        d d0 = androidx.compose.ui.g.Companion;
        Arrangement arrangement0 = Arrangement.INSTANCE;
        n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), o1, 0x30);
        int v1 = k.getCurrentCompositeKeyHash(o1, 0);
        s s0 = (s)o1;
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a2 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a2);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        w w2 = ScrollKt.horizontalScroll$default(t0, ScrollKt.rememberScrollState(0, s0, 0, 1), false, null, false, 14, null);
        w w3 = PaddingKt.padding-VpY3zN4$default(Y0.INSTANCE.weight(w2, 1.0f, true), 8.0f, 0.0f, 2, null);
        n0 n01 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(6.0f), d0.getTop(), s0, 6);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f2 = s0.getCurrentCompositionLocalMap();
        w w4 = n.materializeModifier(s0, w3);
        a a3 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a3);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f1, s0, n01, s0, f2);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p1);
        }
        e.B(f1, s0, w4, s0, 0x8F4A3528);
        for(Object object0: list0) {
            StickerTabBarKt.StickerGroupButton(((StickerGroup)object0), A.areEqual(((StickerGroup)object0), stickerGroup0), l0, s0, v & 0x380);
        }
        s0.endReplaceGroup();
        s0.endNode();
        StickerTabBarKt.DeleteAllButton(a0, s0, v >> 9 & 14);
        StickerTabBarKt.FoldButton(a1, s0, v >> 12 & 14);
        i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 8.0f), s0, 6);
        s0.endNode();
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, stickerGroup0, l0, a0, a1, v) {
                final int $$changed;
                final List $groupList;
                final a $onClickDelete;
                final a $onClickFold;
                final l $onClickGroup;
                final StickerGroup $selectedGroup;

                {
                    this.$groupList = list0;
                    this.$selectedGroup = stickerGroup0;
                    this.$onClickGroup = l0;
                    this.$onClickDelete = a0;
                    this.$onClickFold = a1;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerTabBarKt.StickerHorizontalTabBar(this.$groupList, this.$selectedGroup, this.$onClickGroup, this.$onClickDelete, this.$onClickFold, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void StickerTabBar(D8.e e0, StickerGroup stickerGroup0, l l0, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(e0, "groupList");
        A.checkNotNullParameter(stickerGroup0, "selectedGroup");
        A.checkNotNullParameter(l0, "onClickGroup");
        A.checkNotNullParameter(a0, "onClickDelete");
        A.checkNotNullParameter(a1, "onClickFold");
        o o1 = ((s)o0).startRestartGroup(0x1647128A);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(e0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(stickerGroup0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v1) != 9362 || !((s)o1).getSkipping()) {
            switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)((s)o1).consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    ((s)o1).startReplaceGroup(1303159956);
                    StickerTabBarKt.StickerHorizontalTabBar(e0, stickerGroup0, l0, a0, a1, ((s)o1), v1 & 0xFFFE);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                case 2: {
                    ((s)o1).startReplaceGroup(1303160225);
                    StickerTabBarKt.StickerVerticalTabBar(e0, stickerGroup0, l0, a0, a1, ((s)o1), v1 & 0xFFFE);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                default: {
                    ((s)o1).startReplaceGroup(1303160463);
                    ((s)o1).endReplaceGroup();
                }
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(e0, stickerGroup0, l0, a0, a1, v) {
                final int $$changed;
                final D8.e $groupList;
                final a $onClickDelete;
                final a $onClickFold;
                final l $onClickGroup;
                final StickerGroup $selectedGroup;

                {
                    this.$groupList = e0;
                    this.$selectedGroup = stickerGroup0;
                    this.$onClickGroup = l0;
                    this.$onClickDelete = a0;
                    this.$onClickFold = a1;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerTabBarKt.StickerTabBar(this.$groupList, this.$selectedGroup, this.$onClickGroup, this.$onClickDelete, this.$onClickFold, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void StickerVerticalTabBar(List list0, StickerGroup stickerGroup0, l l0, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(list0, "groupList");
        A.checkNotNullParameter(stickerGroup0, "selectedGroup");
        A.checkNotNullParameter(l0, "onClickGroup");
        A.checkNotNullParameter(a0, "onClickDelete");
        A.checkNotNullParameter(a1, "onClickFold");
        o o1 = ((s)o0).startRestartGroup(0x22C040AC);
        t t0 = w.Companion;
        w w0 = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(t0, 44.0f), 0.0f, 1, null);
        d d0 = androidx.compose.ui.g.Companion;
        Arrangement arrangement0 = Arrangement.INSTANCE;
        n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getCenterHorizontally(), o1, 0x30);
        int v1 = k.getCurrentCompositeKeyHash(o1, 0);
        s s0 = (s)o1;
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a2 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a2);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        w w2 = ScrollKt.verticalScroll$default(t0, ScrollKt.rememberScrollState(0, s0, 0, 1), false, null, false, 14, null);
        w w3 = PaddingKt.padding-VpY3zN4$default(H.INSTANCE.weight(w2, 1.0f, true), 0.0f, 8.0f, 1, null);
        n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(6.0f), d0.getStart(), s0, 6);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f2 = s0.getCurrentCompositionLocalMap();
        w w4 = n.materializeModifier(s0, w3);
        a a3 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a3);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f1, s0, n01, s0, f2);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p1);
        }
        e.B(f1, s0, w4, s0, 1370949204);
        for(Object object0: list0) {
            StickerTabBarKt.StickerGroupButton(((StickerGroup)object0), A.areEqual(((StickerGroup)object0), stickerGroup0), l0, s0, v & 0x380);
        }
        s0.endReplaceGroup();
        s0.endNode();
        StickerTabBarKt.DeleteAllButton(a0, s0, v >> 9 & 14);
        StickerTabBarKt.FoldButton(a1, s0, v >> 12 & 14);
        i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 8.0f), s0, 6);
        s0.endNode();
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, stickerGroup0, l0, a0, a1, v) {
                final int $$changed;
                final List $groupList;
                final a $onClickDelete;
                final a $onClickFold;
                final l $onClickGroup;
                final StickerGroup $selectedGroup;

                {
                    this.$groupList = list0;
                    this.$selectedGroup = stickerGroup0;
                    this.$onClickGroup = l0;
                    this.$onClickDelete = a0;
                    this.$onClickFold = a1;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerTabBarKt.StickerVerticalTabBar(this.$groupList, this.$selectedGroup, this.$onClickGroup, this.$onClickDelete, this.$onClickFold, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$DeleteAllButton(a a0, o o0, int v) {
        StickerTabBarKt.DeleteAllButton(a0, o0, v);
    }

    public static final void access$FoldButton(a a0, o o0, int v) {
        StickerTabBarKt.FoldButton(a0, o0, v);
    }

    public static final void access$StickerGroupButton(StickerGroup stickerGroup0, boolean z, l l0, o o0, int v) {
        StickerTabBarKt.StickerGroupButton(stickerGroup0, z, l0, o0, v);
    }
}

