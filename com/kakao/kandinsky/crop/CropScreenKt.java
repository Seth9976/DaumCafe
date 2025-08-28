package com.kakao.kandinsky.crop;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.k;
import Z7.h;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.x;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import androidx.lifecycle.compose.FlowExtKt;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.crop.contract.CropUiState;
import com.kakao.kandinsky.crop.contract.CropViewType;
import com.kakao.kandinsky.crop.contract.TouchDragPoint;
import com.kakao.kandinsky.crop.ui.CropBoxKt;
import com.kakao.kandinsky.crop.ui.CropMenuKt;
import com.kakao.kandinsky.crop.ui.RotateMenuKt;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.utils.Logger;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001AQ\u0010\u000B\u001A\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0004\b\u000B\u0010\f¨\u0006\u000F²\u0006\f\u0010\u000E\u001A\u00020\r8\nX\u008A\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/layout/C;", "Lcom/kakao/kandinsky/crop/CropViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "", "updateEnableAnimation", "Lkotlin/Function0;", "goHomeState", "CropScreen", "(Landroidx/compose/foundation/layout/C;Lcom/kakao/kandinsky/crop/CropViewModel;LU7/l;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/crop/contract/CropUiState;", "uiState", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CropScreenKt {
    public static final void CropScreen(C c0, CropViewModel cropViewModel0, l l0, l l1, a a0, o o0, int v) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(cropViewModel0, "viewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(l1, "updateEnableAnimation");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(1005095947);
        a2 a20 = FlowExtKt.collectAsStateWithLifecycle(cropViewModel0.getUiState(), null, null, null, o1, 8, 7);
        CropUiState cropUiState0 = CropScreenKt.CropScreen$lambda$0(a20);
        Logger.INSTANCE.log("uiState " + cropUiState0);
        ((s)o1).startReplaceGroup(221340892);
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
                    CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                }
            };
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceGroup();
        BackHandlerKt.BackHandler(false, ((a)object0), ((s)o1), 0, 1);
        ConsumeKDEventKt.ConsumeEvent(cropViewModel0.getEvent(), l0, a0, ((s)o1), v >> 3 & 0x70 | 8 | v >> 6 & 0x380);
        x x0 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null);
        androidx.compose.animation.A a1 = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null);
        AnimatedVisibilityKt.AnimatedVisibility(CropScreenKt.CropScreen$lambda$0(a20).getShowCropBox(), null, x0, a1, null, b.rememberComposableLambda(1520309299, true, new q(l1, a20) {
            final a2 $uiState$delegate;
            final l $updateEnableAnimation;

            {
                this.$updateEnableAnimation = l0;
                this.$uiState$delegate = a20;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
                A.checkNotNullParameter(animatedVisibilityScope0, "$this$AnimatedVisibility");
                O.l l0 = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getDraggingRubberRect();
                if(l0 == null) {
                    l0 = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getDraggingCropRect();
                }
                Object object0 = AnimateAsStateKt.animateRectAsState(l0, null, "", null, o0, 0x180, 10).getValue();
                boolean z = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getShowGuideLine();
                boolean z1 = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getEnabledDrag();
                s s0 = (s)o0;
                s0.startReplaceGroup(979803901);
                boolean z2 = s0.changed(this.$updateEnableAnimation);
                boolean z3 = s0.changed(this.$uiState$delegate);
                l l1 = this.$updateEnableAnimation;
                a2 a20 = this.$uiState$delegate;
                Object object1 = s0.rememberedValue();
                if((z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new l(a20) {
                        final a2 $uiState$delegate;
                        final l $updateEnableAnimation;

                        {
                            this.$updateEnableAnimation = l0;
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Number)object0).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(float f) {
                            this.$updateEnableAnimation.invoke(Boolean.FALSE);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnZoom().invoke(f);
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                l l2 = FunctionStateKt.skippableLambda(((l)object1), s0, 0);
                s0.startReplaceGroup(979804045);
                boolean z4 = s0.changed(this.$updateEnableAnimation);
                boolean z5 = s0.changed(this.$uiState$delegate);
                l l3 = this.$updateEnableAnimation;
                a2 a21 = this.$uiState$delegate;
                Object object2 = s0.rememberedValue();
                if((z4 | z5) != 0 || object2 == o.Companion.getEmpty()) {
                    object2 = new l(a21) {
                        final a2 $uiState$delegate;
                        final l $updateEnableAnimation;

                        {
                            this.$updateEnableAnimation = l0;
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-k-4lQ0M(long v) {
                            this.$updateEnableAnimation.invoke(Boolean.FALSE);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnMove().invoke(i.box-impl(v));
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                s0.endReplaceGroup();
                l l4 = FunctionStateKt.skippableLambda(((l)object2), s0, 0);
                s0.startReplaceGroup(0x3A66A021);
                boolean z6 = s0.changed(this.$updateEnableAnimation);
                boolean z7 = s0.changed(this.$uiState$delegate);
                l l5 = this.$updateEnableAnimation;
                a2 a22 = this.$uiState$delegate;
                Object object3 = s0.rememberedValue();
                if((z6 | z7) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = new p(a22) {
                        final a2 $uiState$delegate;
                        final l $updateEnableAnimation;

                        {
                            this.$updateEnableAnimation = l0;
                            this.$uiState$delegate = a20;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke-3MmeM6k(((i)object0).unbox-impl(), ((TouchDragPoint)object1));
                            return L.INSTANCE;
                        }

                        public final void invoke-3MmeM6k(long v, TouchDragPoint touchDragPoint0) {
                            A.checkNotNullParameter(touchDragPoint0, "touchPoint");
                            this.$updateEnableAnimation.invoke(Boolean.FALSE);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnDrag().invoke(i.box-impl(v), touchDragPoint0);
                        }
                    };
                    s0.updateRememberedValue(object3);
                }
                s0.endReplaceGroup();
                p p0 = FunctionStateKt.skippableLambda(((p)object3), s0, 0);
                s0.startReplaceGroup(0x3A66A0DA);
                boolean z8 = s0.changed(this.$updateEnableAnimation);
                boolean z9 = s0.changed(this.$uiState$delegate);
                l l6 = this.$updateEnableAnimation;
                a2 a23 = this.$uiState$delegate;
                Object object4 = s0.rememberedValue();
                if((z8 | z9) != 0 || object4 == o.Companion.getEmpty()) {
                    object4 = new a(a23) {
                        final a2 $uiState$delegate;
                        final l $updateEnableAnimation;

                        {
                            this.$updateEnableAnimation = l0;
                            this.$uiState$delegate = a20;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$updateEnableAnimation.invoke(Boolean.TRUE);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnFinishInteraction().invoke();
                        }
                    };
                    s0.updateRememberedValue(object4);
                }
                s0.endReplaceGroup();
                CropBoxKt.CropBox(((O.l)object0), z, z1, l2, l4, p0, FunctionStateKt.skippableLambda(((a)object4), s0, 0), s0, 0, 0);
            }
        }, ((s)o1), 54), ((s)o1), 200064, 18);
        l l2 = CropScreenKt.CropScreen$lambda$0(a20).getOnChangedContentBounds();
        RotatableScreenKt.RotatableScreen-FHprtrg(null, PaddingKt.PaddingValues-0680j_4(50.0f), l2, null, b0.Companion.getTransparent-0d7_KjU(), b.rememberComposableLambda(0xD41A63EB, true, new p(c0, a20) {
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
            public final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] arr_v = new int[CropViewType.values().length];
                    try {
                        arr_v[CropViewType.Crop.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[CropViewType.Rotate.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                }
            }

            final C $this_CropScreen;
            final a2 $uiState$delegate;

            {
                this.$this_CropScreen = c0;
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
                s0.startReplaceGroup(979804716);
                if(CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType() == CropViewType.Rotate) {
                    w w0 = this.$this_CropScreen.align(w.Companion, g.Companion.getBottomCenter());
                    float f = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getAngle();
                    l l0 = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnRotate();
                    h h0 = Z7.A.rangeTo(-50.0f, 50.0f);
                    KDSliderKt.KDSlider(w0, false, f, l0, 0.0f, com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1.INSTANCE, false, null, 0, h0, s0, 0x30000, 466);
                }
                s0.endReplaceGroup();
                switch(WhenMappings.$EnumSwitchMapping$0[CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType().ordinal()]) {
                    case 1: {
                        s0.startReplaceGroup(979805370);
                        CropMenuKt.CropMenu(CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getCropRatioType(), CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnChangeCropRatioType(), s0, 0);
                        KDSliderKt.SliderBoundBox(null, null, s0, 0, 3);
                        s0.endReplaceGroup();
                        break;
                    }
                    case 2: {
                        s0.startReplaceGroup(979805550);
                        RotateMenuKt.RotateMenu(CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnClickRotate(), CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnClickFlip(), s0, 0, 0);
                        s0.endReplaceGroup();
                        break;
                    }
                    default: {
                        s0.startReplaceGroup(979805736);
                        s0.endReplaceGroup();
                    }
                }
                s0.startReplaceGroup(979805822);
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
                            String s = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType() == CropViewType.Crop ? "cancel-cut" : "cancel-rotate";
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", s, null, null, 12, null);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                        }
                    };
                    s0.updateRememberedValue(object0);
                }
                s0.endReplaceGroup();
                a a0 = FunctionStateKt.skippableLambda(((a)object0), s0, 0);
                s0.startReplaceGroup(979806169);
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
                            String s = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType() == CropViewType.Crop ? "complete-cut" : "complete-rotate";
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", s, null, null, 12, null);
                            CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnClickConfirm().invoke();
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                FeatureBottomBarKt.CommonFeatureBottomBar(false, a0, FunctionStateKt.skippableLambda(((a)object1), s0, 0), null, b.rememberComposableLambda(-1524203879, true, new p() {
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
                        String s = k.stringResource(string.crop_feature_name, o0, 0);
                        boolean z = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType() == CropViewType.Crop;
                        ((s)o0).startReplaceGroup(0xA86BB8C7);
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
                                    CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnChangeViewType().invoke(CropViewType.Crop);
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        FeatureBottomBarKt.BottomBarFeatureTypeText(s, false, z, FunctionStateKt.skippableLambda(((a)object0), ((s)o0), 0), ((s)o0), 0, 2);
                        String s1 = k.stringResource(string.crop_feature_rotate_name, ((s)o0), 0);
                        boolean z2 = CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getViewType() == CropViewType.Rotate;
                        ((s)o0).startReplaceGroup(0xA86BBA47);
                        boolean z3 = ((s)o0).changed(this.$uiState$delegate);
                        a2 a21 = this.$uiState$delegate;
                        Object object1 = ((s)o0).rememberedValue();
                        if(z3 || object1 == o.Companion.getEmpty()) {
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
                                    CropScreenKt.access$CropScreen$lambda$0(this.$uiState$delegate).getOnChangeViewType().invoke(CropViewType.Rotate);
                                }
                            };
                            ((s)o0).updateRememberedValue(object1);
                        }
                        ((s)o0).endReplaceGroup();
                        FeatureBottomBarKt.BottomBarFeatureTypeText(s1, false, z2, FunctionStateKt.skippableLambda(((a)object1), ((s)o0), 0), ((s)o0), 0, 2);
                    }
                }, s0, 54), s0, 0x6000, 9);

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "", "it", "Lkotlin/L;", "invoke", "(Lkotlinx/coroutines/V;F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                final class com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1 extends Lambda implements p {
                    public static final com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1 INSTANCE;

                    static {
                        com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1.INSTANCE = new com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1();
                    }

                    public com.kakao.kandinsky.crop.CropScreenKt.CropScreen.3.1() {
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((V)object0), ((Number)object1).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(V v0, float f) {
                        A.checkNotNullParameter(v0, "$this$KDSlider");
                        KDTracker.clickEvent$default(KDTracker.INSTANCE, "crop-tab", "rotate-angle", null, null, 12, null);
                    }
                }

            }
        }, ((s)o1), 54), ((s)o1), 0x36030, 9);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(c0, cropViewModel0, l0, l1, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final C $this_CropScreen;
                final l $updateEnableAnimation;
                final CropViewModel $viewModel;

                {
                    this.$this_CropScreen = c0;
                    this.$viewModel = cropViewModel0;
                    this.$onConfirm = l0;
                    this.$updateEnableAnimation = l1;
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
                    CropScreenKt.CropScreen(this.$this_CropScreen, this.$viewModel, this.$onConfirm, this.$updateEnableAnimation, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final CropUiState CropScreen$lambda$0(a2 a20) {
        return (CropUiState)a20.getValue();
    }

    public static final CropUiState access$CropScreen$lambda$0(a2 a20) {
        return CropScreenKt.CropScreen$lambda$0(a20);
    }
}

