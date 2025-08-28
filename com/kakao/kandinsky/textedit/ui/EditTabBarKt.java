package com.kakao.kandinsky.textedit.ui;

import O.j;
import O.r;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.textedit.R.drawable;
import com.kakao.kandinsky.textedit.R.string;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001Ak\u0010\u000E\u001A\u00020\u00002\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00000\b2\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00000\n2\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\n2\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00000\bH\u0001¢\u0006\u0004\b\u000E\u0010\u000F\u001A\u000F\u0010\u0010\u001A\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0002\u001A-\u0010\u0014\u001A\u00020\u00002\u0006\u0010\u0011\u001A\u00020\u00032\u0006\u0010\u0012\u001A\u00020\u00052\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00000\bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001A\u001D\u0010\u0016\u001A\u00020\u00002\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00000\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001A+\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u00052\u0012\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001A\u001AE\u0010\u001F\u001A\u00020\u00002\b\b\u0002\u0010\u001B\u001A\u00020\u00052\b\b\u0002\u0010\u0012\u001A\u00020\u00052\b\b\u0001\u0010\u001D\u001A\u00020\u001C2\b\b\u0001\u0010\u001E\u001A\u00020\u001C2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00000\bH\u0003¢\u0006\u0004\b\u001F\u0010 ¨\u0006!"}, d2 = {"Lkotlin/L;", "PreviewEditTabBar", "(Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/textedit/ui/EditState;", "currentEditState", "", "showWaterMark", "selectWaterMark", "Lkotlin/Function0;", "onKeyboardClick", "Lkotlin/Function1;", "onMenuClick", "onClickWaterMark", "onClickFold", "EditTabBar", "(Lcom/kakao/kandinsky/textedit/ui/EditState;ZZLU7/a;LU7/l;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "PreviewTabButton", "editState", "selected", "onClick", "MenuButton", "(Lcom/kakao/kandinsky/textedit/ui/EditState;ZLU7/a;Landroidx/compose/runtime/o;I)V", "FoldButton", "(LU7/a;Landroidx/compose/runtime/o;I)V", "onToggle", "WaterMarkButton", "(ZLU7/l;Landroidx/compose/runtime/o;I)V", "enabled", "", "icon", "contentDescription", "TabButton", "(ZZIILU7/a;Landroidx/compose/runtime/o;II)V", "textedit_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class EditTabBarKt {
    public static final void EditTabBar(EditState editState0, boolean z, boolean z1, a a0, l l0, l l1, a a1, o o0, int v) {
        A.checkNotNullParameter(editState0, "currentEditState");
        A.checkNotNullParameter(a0, "onKeyboardClick");
        A.checkNotNullParameter(l0, "onMenuClick");
        A.checkNotNullParameter(l1, "onClickWaterMark");
        A.checkNotNullParameter(a1, "onClickFold");
        o o1 = ((s)o0).startRestartGroup(947287002);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(editState0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0xE000) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x70000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((0x380000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v1) != 0x92492 || !((s)o1).getSkipping()) {
            w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 44.0f), 9.0f, 0.0f, 2, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            EditTabBarKt.MenuButton(EditState.KEYBOARD, editState0 == EditState.KEYBOARD, a0, s0, v1 >> 3 & 0x380 | 6);
            s0.startReplaceGroup(0x3F1664A5);
            for(Object object0: h0.listOf(new EditState[]{EditState.FONT, EditState.TEXT_COLOR, EditState.BACKGROUND_COLOR})) {
                EditState editState1 = (EditState)object0;
                s0.startReplaceGroup(294410056);
                boolean z2 = s0.changed(editState1);
                Object object1 = s0.rememberedValue();
                if(((v1 & 0xE000) == 0x4000 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new a(l0, editState1) {
                        final EditState $it;
                        final l $onMenuClick;

                        {
                            this.$onMenuClick = l0;
                            this.$it = editState0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$onMenuClick.invoke(this.$it);
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                EditTabBarKt.MenuButton(editState1, editState0 == editState1, ((a)object1), s0, 0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x3F16656A);
            if(z) {
                EditTabBarKt.WaterMarkButton(z1, l1, s0, v1 >> 6 & 14 | v1 >> 12 & 0x70);
            }
            s0.endReplaceGroup();
            i1.Spacer(X0.weight$default(y00, w.Companion, 1.0f, false, 2, null), s0, 0);
            EditTabBarKt.FoldButton(a1, s0, v1 >> 18 & 14);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(editState0, z, z1, a0, l0, l1, a1, v) {
                final int $$changed;
                final EditState $currentEditState;
                final a $onClickFold;
                final l $onClickWaterMark;
                final a $onKeyboardClick;
                final l $onMenuClick;
                final boolean $selectWaterMark;
                final boolean $showWaterMark;

                {
                    this.$currentEditState = editState0;
                    this.$showWaterMark = z;
                    this.$selectWaterMark = z1;
                    this.$onKeyboardClick = a0;
                    this.$onMenuClick = l0;
                    this.$onClickWaterMark = l1;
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
                    EditTabBarKt.EditTabBar(this.$currentEditState, this.$showWaterMark, this.$selectWaterMark, this.$onKeyboardClick, this.$onMenuClick, this.$onClickWaterMark, this.$onClickFold, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void FoldButton(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xF0A51F4C);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 11) != 2 || !((s)o1).getSkipping()) {
            EditTabBarKt.TabButton(false, false, drawable.tab_fold, string.cd_menu_fold, a0, o1, v1 << 12 & 0xE000, 3);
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
                    EditTabBarKt.access$FoldButton(this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void MenuButton(EditState editState0, boolean z, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x34C968E1);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(editState0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            EditTabBarKt.TabButton(false, z, (z ? editState0.getSelectedIcon() : editState0.getDefaultIcon()), editState0.getContentDescription(), a0, o1, v1 & 0x70 | v1 << 6 & 0xE000, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(editState0, z, a0, v) {
                final int $$changed;
                final EditState $editState;
                final a $onClick;
                final boolean $selected;

                {
                    this.$editState = editState0;
                    this.$selected = z;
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
                    EditTabBarKt.access$MenuButton(this.$editState, this.$selected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void PreviewEditTabBar(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1432050751);
        if(v != 0 || !((s)o1).getSkipping()) {
            EditTabBarKt.EditTabBar(EditState.KEYBOARD, true, false, com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1.INSTANCE, com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2.INSTANCE, com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3.INSTANCE, com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4.INSTANCE, o1, 0x1B6DB6);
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
                    EditTabBarKt.access$PreviewEditTabBar(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1.INSTANCE = new com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1();
            }

            public com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/textedit/ui/EditState;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/textedit/ui/EditState;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2.INSTANCE = new com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2();
            }

            public com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((EditState)object0));
                return L.INSTANCE;
            }

            public final void invoke(EditState editState0) {
                A.checkNotNullParameter(editState0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3 extends Lambda implements l {
            public static final com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3.INSTANCE = new com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3();
            }

            public com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4 extends Lambda implements a {
            public static final com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4.INSTANCE = new com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4();
            }

            public com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewEditTabBar.4() {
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

    private static final void PreviewTabButton(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC22DF496);
        if(v != 0 || !((s)o1).getSkipping()) {
            EditTabBarKt.MenuButton(EditState.KEYBOARD, false, com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1.INSTANCE, o1, 438);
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
                    EditTabBarKt.access$PreviewTabButton(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1.INSTANCE = new com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1();
            }

            public com.kakao.kandinsky.textedit.ui.EditTabBarKt.PreviewTabButton.1() {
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

    private static final void TabButton(boolean z, boolean z1, int v, int v1, a a0, o o0, int v2, int v3) {
        boolean z4;
        boolean z3;
        w w2;
        boolean z2;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xE07BDBC2);
        if((v3 & 1) != 0) {
            v4 = v2 | 6;
            z2 = z;
        }
        else if((v2 & 14) == 0) {
            z2 = z;
            v4 = (((s)o1).changed(z2) ? 4 : 2) | v2;
        }
        else {
            z2 = z;
            v4 = v2;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x70) == 0) {
            v4 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x380) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0x1C00) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((0xE000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v4) != 9362 || !((s)o1).getSkipping()) {
            if((v3 & 1) != 0) {
                z2 = true;
            }
            z4 = (v3 & 2) == 0 ? z1 : false;
            float f = ((e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(2.0f);
            long v5 = androidx.compose.material3.W0.INSTANCE.getColorScheme(((s)o1), androidx.compose.material3.W0.$stable).getPrimary-0d7_KjU();
            w w0 = w.Companion;
            w w1 = PaddingKt.padding-VpY3zN4(w0, 3.0f, 2.0f);
            ((s)o1).startReplaceGroup(355951660);
            if(z4) {
                ((s)o1).startReplaceGroup(0x15376464);
                boolean z5 = ((s)o1).changed(v5);
                boolean z6 = ((s)o1).changed(f);
                Object object0 = ((s)o1).rememberedValue();
                if((z5 | z6) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(v5, f) {
                        final long $lineColor;
                        final float $lineHeight;

                        {
                            this.$lineColor = v;
                            this.$lineHeight = f;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((DrawScope)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(DrawScope drawScope0) {
                            A.checkNotNullParameter(drawScope0, "$this$drawBehind");
                            long v = j.Offset(0.0f, r.getHeight-impl(drawScope0.getSize-NH-jbRc()) - this.$lineHeight);
                            DrawScope.drawRect-n-J9OG0$default(drawScope0, this.$lineColor, v, 0L, 0.0f, null, null, 0, 0x7C, null);
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                ((s)o1).endReplaceGroup();
                w2 = i.drawBehind(w0, ((l)object0));
            }
            else {
                w2 = w0;
            }
            ((s)o1).endReplaceGroup();
            w w3 = PaddingKt.padding-3ABfNKs(w1.then(w2), 6.0f);
            if(!z2) {
                w0 = androidx.compose.ui.draw.a.alpha(w0, 0.7f);
            }
            KDButtonKt.KDIconButton(a0, SizeKt.size-3ABfNKs(w3.then(w0), 28.0f), z2, null, null, b.rememberComposableLambda(0x10B3D038, true, new p(v, v1) {
                final int $contentDescription;
                final int $icon;

                {
                    this.$icon = v;
                    this.$contentDescription = v1;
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
                    Painter painter0 = Z.g.painterResource(this.$icon, o0, 0);
                    w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                    ImageKt.Image(painter0, Z.k.stringResource(this.$contentDescription, o0, 0), w0, null, null, 0.0f, null, o0, 392, 120);
                }
            }, ((s)o1), 54), ((s)o1), v4 >> 12 & 14 | 0x30000 | v4 << 6 & 0x380, 24);
            z3 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z3 = z2;
            z4 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z3, z4, v, v1, a0, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $contentDescription;
                final boolean $enabled;
                final int $icon;
                final a $onClick;
                final boolean $selected;

                {
                    this.$enabled = z;
                    this.$selected = z1;
                    this.$icon = v;
                    this.$contentDescription = v1;
                    this.$onClick = a0;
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
                    EditTabBarKt.access$TabButton(this.$enabled, this.$selected, this.$icon, this.$contentDescription, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void WaterMarkButton(boolean z, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7F538C90);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            int v2 = z ? drawable.tab_watermark_on : drawable.tab_watermark;
            int v3 = string.cd_menu_watermark;
            ((s)o1).startReplaceGroup(0x8386B79);
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new a(l0, z) {
                    final l $onToggle;
                    final boolean $selected;

                    {
                        this.$onToggle = l0;
                        this.$selected = z;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$onToggle.invoke(Boolean.valueOf(!this.$selected));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            EditTabBarKt.TabButton(false, z, v2, v3, ((a)object0), ((s)o1), v1 << 3 & 0x70, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, v) {
                final int $$changed;
                final l $onToggle;
                final boolean $selected;

                {
                    this.$selected = z;
                    this.$onToggle = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    EditTabBarKt.access$WaterMarkButton(this.$selected, this.$onToggle, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$FoldButton(a a0, o o0, int v) {
        EditTabBarKt.FoldButton(a0, o0, v);
    }

    public static final void access$MenuButton(EditState editState0, boolean z, a a0, o o0, int v) {
        EditTabBarKt.MenuButton(editState0, z, a0, o0, v);
    }

    public static final void access$PreviewEditTabBar(o o0, int v) {
        EditTabBarKt.PreviewEditTabBar(o0, v);
    }

    public static final void access$PreviewTabButton(o o0, int v) {
        EditTabBarKt.PreviewTabButton(o0, v);
    }

    public static final void access$TabButton(boolean z, boolean z1, int v, int v1, a a0, o o0, int v2, int v3) {
        EditTabBarKt.TabButton(z, z1, v, v1, a0, o0, v2, v3);
    }

    public static final void access$WaterMarkButton(boolean z, l l0, o o0, int v) {
        EditTabBarKt.WaterMarkButton(z, l0, o0, v);
    }
}

