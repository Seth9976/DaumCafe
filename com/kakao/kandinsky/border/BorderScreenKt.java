package com.kakao.kandinsky.border;

import D8.e;
import U7.a;
import U7.l;
import U7.p;
import U7.r;
import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.base.ui.KDAsyncImageKt;
import com.kakao.kandinsky.border.contract.BorderUiState;
import com.kakao.kandinsky.core.kdphoto.Border;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.ItemSliderKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001AS\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0018\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000B\u0010\f\u001AA\u0010\u0013\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\u00072\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E2\u0006\u0010\u0011\u001A\u00020\u000F2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\f\u0010\u0016\u001A\u00020\u00158\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/border/BorderViewModel;", "borderViewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function2;", "", "onMultipleConfirm", "Lkotlin/Function0;", "goHomeState", "BorderScreen", "(Lcom/kakao/kandinsky/border/BorderViewModel;LU7/l;LU7/p;LU7/a;Landroidx/compose/runtime/o;I)V", "originUri", "LD8/e;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "list", "current", "onClick", "BorderList", "(Ljava/lang/String;LD8/e;Lcom/kakao/kandinsky/core/kdphoto/Border;LU7/l;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/border/contract/BorderUiState;", "uiState", "border_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class BorderScreenKt {
    private static final void BorderList(String s, e e0, Border border0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-510364792);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(e0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(border0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int v2 = e0.size();
            int v3 = border0.getIndex();
            ((s)o1).startReplaceGroup(612546650);
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(l0, e0) {
                    final e $list;
                    final l $onClick;

                    {
                        this.$onClick = l0;
                        this.$list = e0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z, int v) {
                        if(v == 0) {
                            Border border0 = Border.Companion.getORIGIN();
                            this.$onClick.invoke(border0);
                            return;
                        }
                        Border border1 = (Border)s0.getOrNull(this.$list, v - 1);
                        if(border1 != null) {
                            this.$onClick.invoke(border1);
                        }
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ItemSliderKt.ItemSlider(null, v2 + 1, v3, FunctionStateKt.skippableLambda(((p)object0), ((s)o1), 0), FunctionStateKt.skippableReturnLambda(new l(context0, e0) {
                final Context $context;
                final e $list;

                {
                    this.$context = context0;
                    this.$list = e0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }

                public final String invoke(int v) {
                    String s;
                    if(v == 0) {
                        s = this.$context.getString(string.border_item_name_origin);
                    }
                    else {
                        Border border0 = (Border)s0.getOrNull(this.$list, v - 1);
                        Integer integer0 = border0 == null ? null : border0.getIndex();
                        String s1 = this.$context.getString(string.border_item_name);
                        A.checkNotNullExpressionValue(s1, "getString(...)");
                        if(integer0 == null) {
                            integer0 = "";
                        }
                        s = j0.n(1, s1, "format(...)", new Object[]{integer0});
                    }
                    A.checkNotNull(s);
                    return s;
                }
            }, ((s)o1), 0), null, b.rememberComposableLambda(0x5441953A, true, new r(s, e0) {
                final e $list;
                final String $originUri;

                {
                    this.$originUri = s;
                    this.$list = e0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, int v, o o0, int v1) {
                    int v2 = (v1 & 14) == 0 ? v1 | (((s)o0).changed(z) ? 4 : 2) : v1;
                    if((v1 & 0x70) == 0) {
                        v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                    }
                    if((v2 & 731) == 0x92 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    if(v == 0) {
                        ((s)o0).startReplaceGroup(0xD1504E00);
                        w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                        KDAsyncImageKt.AsyncImage(this.$originUri, false, null, w0, null, B.Companion.getCrop(), ((s)o0), 200064, 18);
                    }
                    else {
                        ((s)o0).startReplaceGroup(0xD1504EB7);
                        Border border0 = (Border)s0.getOrNull(this.$list, v - 1);
                        if(border0 == null) {
                            ((s)o0).endReplaceGroup();
                            return;
                        }
                        String s = this.$originUri;
                        t t0 = w.Companion;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                        int v3 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = n.materializeModifier(((s)o0), t0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            k.invalidApplier();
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
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        KDAsyncImageKt.AsyncImage(s, false, null, SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), null, B.Companion.getCrop(), ((s)o0), 200064, 18);
                        ImageKt.Image(Z.g.painterResource(border0.getIconLeftTop(), ((s)o0), 0), null, SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), null, B.Companion.getCrop(), 0.0f, null, ((s)o0), 25016, 104);
                        ((s)o0).endNode();
                    }
                    ((s)o0).endReplaceGroup();
                    if(z) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(o0, W0.$stable).getScrim-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), o0, 0);
                    }
                }
            }, ((s)o1), 54), ((s)o1), 0x180000, 33);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, e0, border0, l0, v) {
                final int $$changed;
                final Border $current;
                final e $list;
                final l $onClick;
                final String $originUri;

                {
                    this.$originUri = s;
                    this.$list = e0;
                    this.$current = border0;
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
                    BorderScreenKt.access$BorderList(this.$originUri, this.$list, this.$current, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void BorderScreen(BorderViewModel borderViewModel0, l l0, p p0, a a0, o o0, int v) {
        A.checkNotNullParameter(borderViewModel0, "borderViewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(p0, "onMultipleConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(-101091621);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(borderViewModel0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            a2 a20 = FlowExtKt.collectAsStateWithLifecycle(borderViewModel0.getUiState(), null, null, null, o1, 8, 7);
            ((s)o1).startReplaceGroup(0x767FB84E);
            boolean z = ((s)o1).changed(a20);
            Object object0 = ((s)o1).rememberedValue();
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
                        BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            BackHandlerKt.BackHandler(false, ((a)object0), ((s)o1), 0, 1);
            ConsumeKDEventKt.ConsumeEvent(borderViewModel0.getEvent(), l0, a0, ((s)o1), v1 & 0x70 | 8 | v1 >> 3 & 0x380);
            RotatableScreenKt.RotatableScreen-FHprtrg(null, null, BorderScreenKt.BorderScreen$lambda$0(a20).getOnChangedContentBounds(), null, 0L, b.rememberComposableLambda(0x6A3D22FB, true, new p(a20, l0, a0, p0) {
                final a $goHomeState;
                final l $onConfirm;
                final p $onMultipleConfirm;
                final a2 $uiState$delegate;

                {
                    this.$uiState$delegate = a20;
                    this.$onConfirm = l0;
                    this.$goHomeState = a0;
                    this.$onMultipleConfirm = p0;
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
                    BorderScreenKt.access$BorderList(BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getPhoto().getOriginalUri(), BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getBorderList(), BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getPhoto().getBorder(), BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getOnSelectBorder(), o0, 0);
                    boolean z = BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).isSingleImage();
                    ((s)o0).startReplaceGroup(0x1CD6F3A1);
                    boolean z1 = ((s)o0).changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z1 || object0 == o.Companion.getEmpty()) {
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
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "cancel-frame", null, null, 12, null);
                                BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    ((s)o0).endReplaceGroup();
                    ((s)o0).startReplaceGroup(0x1CD6F4AE);
                    boolean z2 = ((s)o0).changed(this.$onConfirm);
                    boolean z3 = ((s)o0).changed(this.$uiState$delegate);
                    boolean z4 = ((s)o0).changed(this.$goHomeState);
                    l l0 = this.$onConfirm;
                    a a0 = this.$goHomeState;
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = ((s)o0).rememberedValue();
                    if((z2 | z3 | z4) != 0 || object1 == o.Companion.getEmpty()) {
                        object1 = new a(a0, a21) {
                            final a $goHomeState;
                            final l $onConfirm;
                            final a2 $uiState$delegate;

                            {
                                this.$onConfirm = l0;
                                this.$goHomeState = a0;
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "complete-frame", null, null, 12, null);
                                KDPhoto kDPhoto0 = BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                this.$onConfirm.invoke(kDPhoto0);
                                this.$goHomeState.invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    ((s)o0).endReplaceGroup();
                    ((s)o0).startReplaceGroup(0x1CD6F5E8);
                    boolean z5 = ((s)o0).changed(this.$onMultipleConfirm);
                    boolean z6 = ((s)o0).changed(this.$uiState$delegate);
                    p p0 = this.$onMultipleConfirm;
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = ((s)o0).rememberedValue();
                    if((z5 | z6) != 0 || object2 == o.Companion.getEmpty()) {
                        object2 = new a(a22) {
                            final p $onMultipleConfirm;
                            final a2 $uiState$delegate;

                            {
                                this.$onMultipleConfirm = p0;
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "frame-tab", "frame-tab", null, "applymultiple", 4, null);
                                KDPhoto kDPhoto0 = BorderScreenKt.access$BorderScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                this.$onMultipleConfirm.invoke(kDPhoto0, "frame");
                            }
                        };
                        ((s)o0).updateRememberedValue(object2);
                    }
                    ((s)o0).endReplaceGroup();
                    FeatureBottomBarKt.CommonFeatureBottomBar(z, ((a)object0), ((a)object1), ((a)object2), ComposableSingletons.BorderScreenKt.INSTANCE.getLambda-1$border_release(), ((s)o0), 0x6000, 0);
                }
            }, ((s)o1), 54), ((s)o1), 0x30000, 27);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(borderViewModel0, l0, p0, a0, v) {
                final int $$changed;
                final BorderViewModel $borderViewModel;
                final a $goHomeState;
                final l $onConfirm;
                final p $onMultipleConfirm;

                {
                    this.$borderViewModel = borderViewModel0;
                    this.$onConfirm = l0;
                    this.$onMultipleConfirm = p0;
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
                    BorderScreenKt.BorderScreen(this.$borderViewModel, this.$onConfirm, this.$onMultipleConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final BorderUiState BorderScreen$lambda$0(a2 a20) {
        return (BorderUiState)a20.getValue();
    }

    public static final void access$BorderList(String s, e e0, Border border0, l l0, o o0, int v) {
        BorderScreenKt.BorderList(s, e0, border0, l0, o0, v);
    }

    public static final BorderUiState access$BorderScreen$lambda$0(a2 a20) {
        return BorderScreenKt.BorderScreen$lambda$0(a20);
    }
}

