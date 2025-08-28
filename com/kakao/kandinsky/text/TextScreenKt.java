package com.kakao.kandinsky.text;

import U7.a;
import U7.l;
import U7.p;
import Z.k;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.MenuButtonKt;
import com.kakao.kandinsky.designsystem.common.MenuListKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.text.contract.TextMode.Input;
import com.kakao.kandinsky.text.contract.TextMode;
import com.kakao.kandinsky.text.contract.TextUiState;
import com.kakao.kandinsky.textedit.TextEditorKt;
import com.kakao.kdtracker.KDTracker;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A9\u0010\b\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001A9\u0010\r\u001A\u00020\u00042\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u0011²\u0006\f\u0010\u0010\u001A\u00020\u000F8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/text/TextViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function0;", "goHomeState", "TextScreen", "(Lcom/kakao/kandinsky/text/TextViewModel;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "onClickModify", "onClickAdd", "onClickRemoveAll", "TextMenu", "(LU7/a;LU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/text/contract/TextUiState;", "uiState", "text_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextScreenKt {
    private static final void TextMenu(a a0, a a1, a a2, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x49DD6B74);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            MenuListKt.MenuList(null, null, b.rememberComposableLambda(0x62549E20, true, new p(a0, a1, a2) {
                final a $onClickAdd;
                final a $onClickModify;
                final a $onClickRemoveAll;

                {
                    this.$onClickModify = a0;
                    this.$onClickAdd = a1;
                    this.$onClickRemoveAll = a2;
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
                    MenuButtonKt.MenuIconTextButton(drawable.modify, k.stringResource(string.modify, o0, 0), this.$onClickModify, o0, 0);
                    MenuButtonKt.MenuIconTextButton(drawable.add, k.stringResource(string.add, o0, 0), this.$onClickAdd, o0, 0);
                    MenuButtonKt.MenuIconTextButton(drawable.remove_all, k.stringResource(string.remove_all, o0, 0), this.$onClickRemoveAll, o0, 0);
                }
            }, o1, 54), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, a1, a2, v) {
                final int $$changed;
                final a $onClickAdd;
                final a $onClickModify;
                final a $onClickRemoveAll;

                {
                    this.$onClickModify = a0;
                    this.$onClickAdd = a1;
                    this.$onClickRemoveAll = a2;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextScreenKt.access$TextMenu(this.$onClickModify, this.$onClickAdd, this.$onClickRemoveAll, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void TextScreen(TextViewModel textViewModel0, l l0, a a0, o o0, int v) {
        A.checkNotNullParameter(textViewModel0, "viewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(-1300331833);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(textViewModel0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            a2 a20 = FlowExtKt.collectAsStateWithLifecycle(textViewModel0.getUiState(), null, null, null, o1, 8, 7);
            TextMode textMode0 = TextScreenKt.TextScreen$lambda$0(a20).getTextMode();
            s s0 = (s)o1;
            s0.startReplaceGroup(0x73F6A55A);
            boolean z = s0.changed(a20);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new a(a20) {
                    final a2 $uiState$delegate;

                    {
                        this.$uiState$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getTextMode() instanceof Input) {
                            TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getChangeModeToControl().invoke();
                            return;
                        }
                        TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                    }
                };
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            BackHandlerKt.BackHandler(false, ((a)object0), s0, 0, 1);
            ConsumeKDEventKt.ConsumeEvent(textViewModel0.getEvent(), l0, a0, s0, v1 & 0x70 | 8 | v1 & 0x380);
            t t0 = w.Companion;
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            w w1 = textMode0 instanceof Input ? ClickableKt.clickable-XHw0xAI$default(androidx.compose.ui.draw.a.alpha(t0, 0.0f), false, null, null, com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1.INSTANCE, 6, null) : t0;
            RotatableScreenKt.RotatableScreen-FHprtrg(w1, null, TextScreenKt.TextScreen$lambda$0(a20).getOnChangedContentBounds(), null, 0L, b.rememberComposableLambda(-1906187539, true, new p(a20) {
                final a2 $uiState$delegate;

                {
                    this.$uiState$delegate = a20;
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
                    s s0 = (s)o0;
                    s0.startReplaceGroup(1040272987);
                    boolean z = s0.changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = s0.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getChangeModeToInput().invoke(Boolean.FALSE);
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(1040273058);
                    boolean z1 = s0.changed(this.$uiState$delegate);
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = s0.rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getChangeModeToInput().invoke(Boolean.TRUE);
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(1040273134);
                    boolean z2 = s0.changed(this.$uiState$delegate);
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = s0.rememberedValue();
                    if(z2 || object2 == o.Companion.getEmpty()) {
                        object2 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getRemoveAllDeco().invoke();
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    TextScreenKt.access$TextMenu(((a)object0), ((a)object1), ((a)object2), s0, 0);
                    s0.startReplaceGroup(1040273240);
                    boolean z3 = s0.changed(this.$uiState$delegate);
                    a2 a23 = this.$uiState$delegate;
                    Object object3 = s0.rememberedValue();
                    if(z3 || object3 == o.Companion.getEmpty()) {
                        object3 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "cancel-text", null, null, 12, null);
                                TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                            }
                        };
                        s0.updateRememberedValue(object3);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0x3E01507F);
                    boolean z4 = s0.changed(this.$uiState$delegate);
                    a2 a24 = this.$uiState$delegate;
                    Object object4 = s0.rememberedValue();
                    if(z4 || object4 == o.Companion.getEmpty()) {
                        object4 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "complete-text", null, null, 12, null);
                                TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getOnClickConfirm().invoke();
                            }
                        };
                        s0.updateRememberedValue(object4);
                    }
                    s0.endReplaceGroup();
                    FeatureBottomBarKt.CommonFeatureBottomBar(false, ((a)object3), ((a)object4), null, ComposableSingletons.TextScreenKt.INSTANCE.getLambda-1$text_release(), s0, 0x6000, 9);
                }
            }, s0, 54), s0, 0x30000, 26);
            s0.startReplaceGroup(0x73F6ABF9);
            if(textMode0 instanceof Input) {
                w w2 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(s0, w2);
                a a2 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                Updater.set-impl(s0, w3, f1.getSetModifier());
                List list0 = TextScreenKt.TextScreen$lambda$0(a20).getFonts();
                TextData textData0 = ((Input)textMode0).getTextData();
                s0.startReplaceGroup(1040274402);
                boolean z1 = s0.changed(a20);
                Object object1 = s0.rememberedValue();
                if(z1 || object1 == o.Companion.getEmpty()) {
                    object1 = new l(a20) {
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((TextData)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(TextData textData0) {
                            TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getUpdateTextData().invoke(textData0);
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                s0.startReplaceGroup(1040274526);
                boolean z2 = s0.changed(a20);
                Object object2 = s0.rememberedValue();
                if(z2 || object2 == o.Companion.getEmpty()) {
                    object2 = new a(a20) {
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            TextScreenKt.access$TextScreen$lambda$0(this.$uiState$delegate).getChangeModeToControl().invoke();
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                s0.endReplaceGroup();
                TextEditorKt.TextDecorationEditor("text-tab", list0, textData0, ((l)object1), ((a)object2), s0, 70);
                s0.endNode();
            }
            boolean z3 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textViewModel0, l0, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final TextViewModel $viewModel;

                {
                    this.$viewModel = textViewModel0;
                    this.$onConfirm = l0;
                    this.$goHomeState = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextScreenKt.TextScreen(this.$viewModel, this.$onConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1 INSTANCE;

            static {
                com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1.INSTANCE = new com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1();
            }

            public com.kakao.kandinsky.text.TextScreenKt.TextScreen.2.1() {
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

    private static final TextUiState TextScreen$lambda$0(a2 a20) {
        return (TextUiState)a20.getValue();
    }

    public static final void access$TextMenu(a a0, a a1, a a2, o o0, int v) {
        TextScreenKt.TextMenu(a0, a1, a2, o0, v);
    }

    public static final TextUiState access$TextScreen$lambda$0(a2 a20) {
        return TextScreenKt.TextScreen$lambda$0(a20);
    }
}

