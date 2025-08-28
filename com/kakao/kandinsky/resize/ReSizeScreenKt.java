package com.kakao.kandinsky.resize;

import D8.e;
import T.c;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.B0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.layout.m0;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.D;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.base.ConsumeDialogKt;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.KDButtonDefaults;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import com.kakao.kandinsky.resize.contract.ResizeEvent.BounceAnimation;
import com.kakao.kandinsky.resize.contract.ResizeEvent.Go;
import com.kakao.kandinsky.resize.contract.ResizeEvent.ShowDialog;
import com.kakao.kandinsky.resize.contract.ResizeEvent.ShowToast;
import com.kakao.kandinsky.resize.contract.ResizeEvent;
import com.kakao.kandinsky.resize.contract.ResizeUiState;
import com.kakao.kdtracker.KDTracker;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.text.M;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0001\u0010\u0002\u001A\u000F\u0010\u0003\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0003\u0010\u0002\u001A\u0013\u0010\u0006\u001A\u00020\u0005*\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0006\u0010\u0007\u001Am\u0010\u0013\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\b2\u0018\u0010\u000B\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\n2\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00000\f2\u0018\u0010\u0010\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u00000\n2\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0007\u00A2\u0006\u0004\b\u0013\u0010\u0014\u001A\u009C\u0001\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u00052\f\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00050\u001A2\u0006\u0010\u001D\u001A\u00020\u001C2\f\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\f2\f\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010#\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00F8\u0001\u0000\u00A2\u0006\u0004\b$\u0010%\u001A\u0092\u0001\u0010)\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u00052\f\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00050\u001A2\u0006\u0010\u001D\u001A\u00020\u001C2\f\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\f2\f\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\f\u0010#\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00F8\u0001\u0000\u00A2\u0006\u0004\b\'\u0010(\u001AI\u0010.\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010*\u001A\u00020\u001C2\u0006\u0010+\u001A\u00020\u00042\u0012\u0010,\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\f2\f\u0010-\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00A2\u0006\u0004\b.\u0010/\u001AL\u00102\u001A\u00020\u00002\b\b\u0002\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0019\u001A\u00020\u00052\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\u000E\b\u0002\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00F8\u0001\u0000\u00A2\u0006\u0004\b0\u00101\u001A<\u00108\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u00172\f\u00104\u001A\b\u0012\u0004\u0012\u00020\u0005032\u0012\u00105\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\fH\u0003\u00F8\u0001\u0000\u00A2\u0006\u0004\b6\u00107\u001A?\u0010<\u001A\u00020\u00002\b\b\u0002\u0010\u0016\u001A\u00020\u00152\u0006\u00109\u001A\u00020\u000F2\u0006\u0010:\u001A\u00020\u001C2\u0006\u0010;\u001A\u00020\u001C2\f\u00105\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00A2\u0006\u0004\b<\u0010=\u001AK\u0010>\u001A\u00020\u00002\b\b\u0002\u0010\u0016\u001A\u00020\u00152\u0006\u0010*\u001A\u00020\u001C2\u0006\u0010+\u001A\u00020\u00042\u0012\u0010,\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\f2\f\u0010-\u001A\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0003\u00A2\u0006\u0004\b>\u0010?\u001AE\u0010D\u001A\u00020\u00002\f\u0010B\u001A\b\u0012\u0004\u0012\u00020A0@2\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00000\u00112\u0018\u0010C\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00000\nH\u0007\u00A2\u0006\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006J\u00B2\u0006\f\u0010G\u001A\u00020F8\nX\u008A\u0084\u0002\u00B2\u0006\u000E\u0010H\u001A\u00020\u00048\n@\nX\u008A\u008E\u0002\u00B2\u0006\f\u0010I\u001A\u00020\u001C8\nX\u008A\u0084\u0002"}, d2 = {"Lkotlin/L;", "ResizePreview", "(Landroidx/compose/runtime/o;I)V", "ResizePreview2", "Landroidx/compose/ui/text/input/Y;", "", "toIntOrZero", "(Landroidx/compose/ui/text/input/Y;)I", "Lcom/kakao/kandinsky/resize/ResizeViewModel;", "viewModel", "Lkotlin/Function2;", "startBounceAnimation", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "onConfirm", "", "onMultipleConfirm", "Lkotlin/Function0;", "goHomeState", "ResizeScreen", "(Lcom/kakao/kandinsky/resize/ResizeViewModel;LU7/p;LU7/l;LU7/p;LU7/a;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "Lg0/A;", "originalSize", "modifiedWidth", "LD8/e;", "fixedSizeList", "", "isSingleImage", "onClickOriginal", "onClickCustom", "onClickFixedSize", "onClickCancel", "onClickConfirm", "onClickMultipleConfirm", "DefaultTypeToolbar-SUCSAKA", "(Landroidx/compose/ui/w;JILD8/e;ZLU7/a;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;Landroidx/compose/runtime/o;III)V", "DefaultTypeToolbar", "DefaultTypeToolbarContent-QAiesUA", "(JILD8/e;ZLU7/a;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "DefaultTypeToolbarContent", "isConfirmEnable", "value", "onValueChange", "onDone", "CustomTypeToolbar", "(Landroidx/compose/ui/w;ZLandroidx/compose/ui/text/input/Y;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "ResizeController-IzotuRw", "(Landroidx/compose/ui/w;JILU7/a;LU7/a;Landroidx/compose/runtime/o;II)V", "ResizeController", "", "stringResList", "onClick", "FixedSizeSelector-03bzQGs", "(JLjava/util/List;LU7/l;Landroidx/compose/runtime/o;I)V", "FixedSizeSelector", "text", "selected", "enabled", "ResizeTypeButton", "(Landroidx/compose/ui/w;Ljava/lang/String;ZZLU7/a;Landroidx/compose/runtime/o;II)V", "CustomSizeInputField", "(Landroidx/compose/ui/w;ZLandroidx/compose/ui/text/input/Y;LU7/l;LU7/a;Landroidx/compose/runtime/o;II)V", "Lkotlinx/coroutines/flow/U;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "event", "startBonceAnimation", "ConsumeEvent", "(Lkotlinx/coroutines/flow/U;LU7/a;LU7/p;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/resize/contract/ResizeUiState;", "uiState", "input", "isValidInput", "resize_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ReSizeScreenKt {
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

    public static final void ConsumeEvent(U u0, a a0, p p0, o o0, int v) {
        A.checkNotNullParameter(u0, "event");
        A.checkNotNullParameter(a0, "goHomeState");
        A.checkNotNullParameter(p0, "startBonceAnimation");
        o o1 = ((s)o0).startRestartGroup(0x6D530A3F);
        ConsumeDialogKt.ConsumeDialog(new h(new h(u0) {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2 reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1 reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1) {
                            reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = (com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1)d0;
                            int v = reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof ShowDialog) {
                                    reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = 1;
                                    if(i0.emit(object0, reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10) == object2) {
                                        return object2;
                                    }
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(reSizeScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }) {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2 reSizeScreenKt$ConsumeEvent$$inlined$map$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.1 reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.1) {
                            reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10 = (com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.1)d0;
                            int v = reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.this = reSizeScreenKt$ConsumeEvent$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.this = reSizeScreenKt$ConsumeEvent$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                DialogUiState dialogUiState0 = ((ShowDialog)object0).getDialog();
                                reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10.label = 1;
                                return this.$this_unsafeFlow.emit(dialogUiState0, reSizeScreenKt$ConsumeEvent$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(reSizeScreenKt$ConsumeEvent$$inlined$map$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }, o1, 8);
        EffectsKt.LaunchedEffect(u0, new p(u0, a0, ((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext())), p0, null) {
            final Context $context;
            final U $event;
            final a $goHomeState;
            final p $startBonceAnimation;
            int label;

            {
                this.$event = u0;
                this.$goHomeState = a0;
                this.$context = context0;
                this.$startBonceAnimation = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2(this.$event, this.$goHomeState, this.$context, this.$startBonceAnimation, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1 reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10 = new h() {
                            final h $this_unsafeTransform$inlined;

                            {
                                this.$this_unsafeTransform$inlined = h0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.h
                            public Object collect(i i0, d d0) {
                                com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2 reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20 = new i() {
                                    final i $this_unsafeFlow;

                                    {
                                        this.$this_unsafeFlow = i0;
                                        super();
                                    }

                                    @Override  // kotlinx.coroutines.flow.i
                                    public final Object emit(Object object0, d d0) {
                                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1 reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10;
                                        if(d0 instanceof com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1) {
                                            reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = (com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1)d0;
                                            int v = reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label;
                                            if((v & 0x80000000) == 0) {
                                                reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                    Object L$0;
                                                    Object L$1;
                                                    int label;
                                                    Object result;

                                                    {
                                                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                        super(d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        this.result = object0;
                                                        this.label |= 0x80000000;
                                                        return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                    }
                                                };
                                            }
                                            else {
                                                reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = v ^ 0x80000000;
                                            }
                                        }
                                        else {
                                            reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                Object L$0;
                                                Object L$1;
                                                int label;
                                                Object result;

                                                {
                                                    com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                    super(d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    this.result = object0;
                                                    this.label |= 0x80000000;
                                                    return com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                }
                                            };
                                        }
                                        Object object1 = reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.result;
                                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label) {
                                            case 0: {
                                                r.throwOnFailure(object1);
                                                i i0 = this.$this_unsafeFlow;
                                                if(!(((ResizeEvent)object0) instanceof ShowDialog)) {
                                                    reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = 1;
                                                    if(i0.emit(object0, reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10) == object2) {
                                                        return object2;
                                                    }
                                                }
                                                return L.INSTANCE;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object1);
                                                return L.INSTANCE;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                Object object0 = this.$this_unsafeTransform$inlined.collect(reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20, d0);
                                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                            }
                        };
                        com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2 reSizeScreenKt$ConsumeEvent$2$20 = new p(this.$context, this.$startBonceAnimation, null) {
                            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                            public final class com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2.WhenMappings {
                                public static final int[] $EnumSwitchMapping$0;

                                static {
                                    int[] arr_v = new int[Destination.values().length];
                                    try {
                                        arr_v[Destination.HOME.ordinal()] = 1;
                                    }
                                    catch(NoSuchFieldError unused_ex) {
                                    }
                                    com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                                }
                            }

                            final Context $context;
                            final a $goHomeState;
                            final p $startBonceAnimation;
                            Object L$0;
                            int label;

                            {
                                this.$goHomeState = a0;
                                this.$context = context0;
                                this.$startBonceAnimation = p0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2(this.$goHomeState, this.$context, this.$startBonceAnimation, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(ResizeEvent resizeEvent0, d d0) {
                                return ((com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2)this.create(resizeEvent0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((ResizeEvent)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                ResizeEvent resizeEvent0 = (ResizeEvent)this.L$0;
                                if(!(resizeEvent0 instanceof Go)) {
                                    if(resizeEvent0 instanceof ShowToast) {
                                        CharSequence charSequence0 = this.$context.getResources().getText(((ShowToast)resizeEvent0).getStringRes());
                                        Toast.makeText(this.$context, charSequence0, 0).show();
                                        return L.INSTANCE;
                                    }
                                    if(resizeEvent0 instanceof BounceAnimation) {
                                        Integer integer0 = O7.a.boxInt(((BounceAnimation)resizeEvent0).getFrom());
                                        Integer integer1 = O7.a.boxInt(((BounceAnimation)resizeEvent0).getTo());
                                        this.$startBonceAnimation.invoke(integer0, integer1);
                                    }
                                }
                                else if(com.kakao.kandinsky.resize.ReSizeScreenKt.ConsumeEvent.2.2.WhenMappings.$EnumSwitchMapping$0[((Go)resizeEvent0).getDestination().ordinal()] == 1) {
                                    this.$goHomeState.invoke();
                                    return L.INSTANCE;
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return j.collectLatest(reSizeScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10, reSizeScreenKt$ConsumeEvent$2$20, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, ((s)o1), 72);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, a0, p0, v) {
                final int $$changed;
                final U $event;
                final a $goHomeState;
                final p $startBonceAnimation;

                {
                    this.$event = u0;
                    this.$goHomeState = a0;
                    this.$startBonceAnimation = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReSizeScreenKt.ConsumeEvent(this.$event, this.$goHomeState, this.$startBonceAnimation, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void CustomSizeInputField(w w0, boolean z, Y y0, l l0, a a0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xED42BFAA);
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
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0xE000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v2) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            long v3 = W0.INSTANCE.getColorScheme(o1, W0.$stable).getSecondary-0d7_KjU();
            k0 k00 = W0.INSTANCE.getTypography(o1, W0.$stable).getBodyLarge();
            w w3 = PaddingKt.padding-qDBjuR0$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.background-bw27NRU$default(w2, W0.INSTANCE.getColorScheme(o1, W0.$stable).getBackground-0d7_KjU(), null, 2, null), 0.0f, 1, null), 50.0f), 18.0f, 0.0f, 6.0f, 0.0f, 10, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenterStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            D d0 = new D(0, null, C.Companion.getNumberPassword-PjHm6EE(), t.Companion.getDone-eUduSuo(), null, null, null, 0x73, null);
            ((s)o1).startReplaceGroup(1229071593);
            Object object0 = ((s)o1).rememberedValue();
            if((0xE000 & v2) == 0x4000 || object0 == o.Companion.getEmpty()) {
                object0 = new l(a0) {
                    final a $onDone;

                    {
                        this.$onDone = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.foundation.text.z)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.text.z z0) {
                        A.checkNotNullParameter(z0, "$this$$receiver");
                        this.$onDone.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            B b0 = new B(((l)object0), null, null, null, null, null, 62, null);
            BasicTextFieldKt.BasicTextField(y0, l0, null, false, false, k0.copy-p1EtxEg$default(k00, v3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null), d0, b0, true, 0, 0, null, null, null, new x1(v3, null), b.rememberComposableLambda(0x8B44273A, true, new q(a0, z, y0, v3, k00) {
                final boolean $isConfirmEnable;
                final a $onDone;
                final long $textColor;
                final k0 $textStyle;
                final Y $value;

                {
                    this.$onDone = a0;
                    this.$isConfirmEnable = z;
                    this.$value = y0;
                    this.$textColor = v;
                    this.$textStyle = k00;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((p)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(p p0, o o0, int v) {
                    boolean z1;
                    A.checkNotNullParameter(p0, "innerTextField");
                    int v1 = (v & 14) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
                    if((v1 & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    androidx.compose.ui.d d0 = g.Companion;
                    a a0 = this.$onDone;
                    boolean z = this.$isConfirmEnable;
                    Y y0 = this.$value;
                    long v2 = this.$textColor;
                    androidx.compose.ui.t t0 = w.Companion;
                    n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), o0, 0x30);
                    int v3 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w0 = n.materializeModifier(s0, t0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    k0 k00 = this.$textStyle;
                    a a1 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a1);
                    }
                    else {
                        s0.useNode();
                    }
                    p p1 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting()) {
                        z1 = z;
                        z.w(v3, s0, v3, p1);
                    }
                    else {
                        z1 = z;
                        if(!A.areEqual(s0.rememberedValue(), v3)) {
                            z.w(v3, s0, v3, p1);
                        }
                    }
                    Updater.set-impl(s0, w0, f1.getSetModifier());
                    w w1 = X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null);
                    n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenterStart(), false);
                    int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f2 = s0.getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(s0, w1);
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
                    p p2 = z.e(f1, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p2);
                    }
                    Updater.set-impl(s0, w2, f1.getSetModifier());
                    BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
                    s0.startReplaceGroup(0x4466EECD);
                    if(y0.getText().length() == 0) {
                        w w3 = boxScopeInstance0.align(t0, d0.getCenterStart());
                        TextKt.Text--4IGK_g(Z.k.stringResource(string.resize_custom_input_hint, s0, 0), w3, b0.copy-wmQWz5c$default(v2, 0.43f, 0.0f, 0.0f, 0.0f, 14, null), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFF8);
                    }
                    s0.endReplaceGroup();
                    j0.x(v1 & 14, p0, s0);
                    long v5 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getPrimary-0d7_KjU();
                    long v6 = b0.copy-wmQWz5c$default(W0.INSTANCE.getColorScheme(s0, W0.$stable).getSecondary-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null);
                    KDButtonKt.KDIconButton(a0, null, z1, KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, v5, 0L, v6, s0, KDButtonDefaults.$stable << 15, 11), null, ComposableSingletons.ReSizeScreenKt.INSTANCE.getLambda-6$resize_release(), s0, 0x30000, 18);
                    s0.endNode();
                }
            }, ((s)o1), 54), ((s)o1), v2 >> 6 & 14 | 0x6180000 | v2 >> 6 & 0x70, 0x30000, 15900);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z, y0, l0, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $isConfirmEnable;
                final w $modifier;
                final a $onDone;
                final l $onValueChange;
                final Y $value;

                {
                    this.$modifier = w0;
                    this.$isConfirmEnable = z;
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$onDone = a0;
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
                    ReSizeScreenKt.access$CustomSizeInputField(this.$modifier, this.$isConfirmEnable, this.$value, this.$onValueChange, this.$onDone, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void CustomTypeToolbar(w w0, boolean z, Y y0, l l0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-210454824);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(y0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0xE000) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v1) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startReplaceGroup(1315592909);
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new FocusRequester();
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w1 = androidx.compose.ui.focus.A.focusRequester(WindowInsetsPadding_androidKt.imePadding(w0), ((FocusRequester)object0));
            ((s)o1).startReplaceGroup(0x4E6A5BE3);
            Object object1 = ((s)o1).rememberedValue();
            if((0xE000 & v1) == 0x4000 || object1 == n0.getEmpty()) {
                object1 = new a(a0) {
                    final a $onDone;

                    {
                        this.$onDone = a0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        KDTracker.clickEvent$default(KDTracker.INSTANCE, "size-tab", "customsize", null, "customsize", 4, null);
                        this.$onDone.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            ReSizeScreenKt.CustomSizeInputField(w1, z, y0, l0, ((a)object1), ((s)o1), v1 & 0x1FF0, 0);
            L l1 = L.INSTANCE;
            ((s)o1).startReplaceGroup(0x4E6A5CDE);
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new p(((FocusRequester)object0), null) {
                    final FocusRequester $focusRequester;
                    int label;

                    {
                        this.$focusRequester = focusRequester0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.kandinsky.resize.ReSizeScreenKt.CustomTypeToolbar.2.1(this.$focusRequester, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.resize.ReSizeScreenKt.CustomTypeToolbar.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$focusRequester.requestFocus();
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            ((s)o1).endReplaceGroup();
            EffectsKt.LaunchedEffect(l1, ((p)object2), ((s)o1), 70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, z, y0, l0, a0, v) {
                final int $$changed;
                final boolean $isConfirmEnable;
                final w $modifier;
                final a $onDone;
                final l $onValueChange;
                final Y $value;

                {
                    this.$modifier = w0;
                    this.$isConfirmEnable = z;
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$onDone = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReSizeScreenKt.access$CustomTypeToolbar(this.$modifier, this.$isConfirmEnable, this.$value, this.$onValueChange, this.$onDone, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void DefaultTypeToolbar-SUCSAKA(w w0, long v, int v1, e e0, boolean z, a a0, a a1, l l0, a a2, a a3, a a4, o o0, int v2, int v3, int v4) {
        int v8;
        int v7;
        int v6;
        w w1;
        o o1 = ((s)o0).startRestartGroup(1802642327);
        int v5 = 4;
        if((v2 & 14) == 0) {
            if((v4 & 1) == 0) {
                w1 = w0;
                v6 = ((s)o1).changed(w1) ? 4 : 2;
            }
            else {
                w1 = w0;
                v6 = 2;
            }
            v7 = v6 | v2;
        }
        else {
            w1 = w0;
            v7 = v2;
        }
        if((v4 & 2) != 0) {
            v7 |= 0x30;
        }
        else if((v2 & 0x70) == 0) {
            v7 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v7 |= 0x180;
        }
        else if((v2 & 0x380) == 0) {
            v7 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v7 |= 0xC00;
        }
        else if((v2 & 0x1C00) == 0) {
            v7 |= (((s)o1).changed(e0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v7 |= 0x6000;
        }
        else if((0xE000 & v2) == 0) {
            v7 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v7 |= 0x30000;
        }
        else if((0x70000 & v2) == 0) {
            v7 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v7 |= 0x180000;
        }
        else if((0x380000 & v2) == 0) {
            v7 |= (((s)o1).changedInstance(a1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v7 |= 0xC00000;
        }
        else if((0x1C00000 & v2) == 0) {
            v7 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v7 |= 0x6000000;
        }
        else if((0xE000000 & v2) == 0) {
            v7 |= (((s)o1).changedInstance(a2) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v7 |= 0x30000000;
        }
        else if((v2 & 0x70000000) == 0) {
            v7 |= (((s)o1).changedInstance(a3) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x400) != 0) {
            v8 = v3 | 6;
        }
        else if((v3 & 14) == 0) {
            if(!((s)o1).changedInstance(a4)) {
                v5 = 2;
            }
            v8 = v3 | v5;
        }
        else {
            v8 = v3;
        }
        if((0x5B6DB6DB & v7) != 306783378 || (v8 & 11) != 2 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v2 & 1) != 0 && !s0.getDefaultsInvalid()) {
                s0.skipToGroupEnd();
                if((v4 & 1) != 0) {
                    v7 &= -15;
                }
            }
            else if((v4 & 1) != 0) {
                long v9 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getSurface-0d7_KjU();
                w1 = BackgroundKt.background-bw27NRU$default(w.Companion, v9, null, 2, null);
                v7 &= -15;
            }
            s0.endDefaults();
            switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)s0.consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    s0.startReplaceGroup(-1097310169);
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
                    int v10 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(s0, w1);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a5 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a5);
                    }
                    else {
                        s0.useNode();
                    }
                    p p0 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                        z.w(v10, s0, v10, p0);
                    }
                    Updater.set-impl(s0, w2, f1.getSetModifier());
                    ReSizeScreenKt.DefaultTypeToolbarContent-QAiesUA(v, v1, e0, z, a0, a1, l0, a2, a3, a4, s0, v7 >> 3 & 0xFFFFFFE | v8 << 27 & 0x70000000);
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                case 2: {
                    s0.startReplaceGroup(-1097309469);
                    n0 n01 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), s0, 0);
                    int v11 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f2 = s0.getCurrentCompositionLocalMap();
                    w w3 = n.materializeModifier(s0, w1);
                    f f3 = androidx.compose.ui.node.g.Companion;
                    a a6 = f3.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a6);
                    }
                    else {
                        s0.useNode();
                    }
                    p p1 = z.e(f3, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v11)) {
                        z.w(v11, s0, v11, p1);
                    }
                    Updater.set-impl(s0, w3, f3.getSetModifier());
                    ReSizeScreenKt.DefaultTypeToolbarContent-QAiesUA(v, v1, e0, z, a0, a1, l0, a2, a3, a4, s0, v7 >> 3 & 0xFFFFFFE | v8 << 27 & 0x70000000);
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                default: {
                    s0.startReplaceGroup(-1097308815);
                    s0.endReplaceGroup();
                }
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v, v1, e0, z, a0, a1, l0, a2, a3, a4, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final e $fixedSizeList;
                final boolean $isSingleImage;
                final int $modifiedWidth;
                final w $modifier;
                final a $onClickCancel;
                final a $onClickConfirm;
                final a $onClickCustom;
                final l $onClickFixedSize;
                final a $onClickMultipleConfirm;
                final a $onClickOriginal;
                final long $originalSize;

                {
                    this.$modifier = w0;
                    this.$originalSize = v;
                    this.$modifiedWidth = v1;
                    this.$fixedSizeList = e0;
                    this.$isSingleImage = z;
                    this.$onClickOriginal = a0;
                    this.$onClickCustom = a1;
                    this.$onClickFixedSize = l0;
                    this.$onClickCancel = a2;
                    this.$onClickConfirm = a3;
                    this.$onClickMultipleConfirm = a4;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReSizeScreenKt.access$DefaultTypeToolbar-SUCSAKA(this.$modifier, this.$originalSize, this.$modifiedWidth, this.$fixedSizeList, this.$isSingleImage, this.$onClickOriginal, this.$onClickCustom, this.$onClickFixedSize, this.$onClickCancel, this.$onClickConfirm, this.$onClickMultipleConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    private static final void DefaultTypeToolbarContent-QAiesUA(long v, int v1, e e0, boolean z, a a0, a a1, l l0, a a2, a a3, a a4, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(1841118105);
        int v3 = (v2 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x70) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x380) == 0) {
            v3 |= (((s)o1).changed(e0) ? 0x100 : 0x80);
        }
        if((v2 & 0x1C00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0xE000) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x70000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x380000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0x1C00000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a2) ? 0x800000 : 0x400000);
        }
        if((0xE000000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a3) ? 0x4000000 : 0x2000000);
        }
        if((0x70000000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(a4) ? 0x20000000 : 0x10000000);
        }
        if((0x5B6DB6DB & v3) != 306783378 || !((s)o1).getSkipping()) {
            androidx.compose.ui.t t0 = w.Companion;
            i1.Spacer(SizeKt.size-VpY3zN4(t0, 10.0f, 20.0f), o1, 6);
            ReSizeScreenKt.ResizeController-IzotuRw(null, v, v1, a0, a1, o1, v3 << 3 & 0x3F0 | v3 >> 3 & 0x1C00 | 0xE000 & v3 >> 3, 1);
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 8.0f), o1, 6);
            ((s)o1).startReplaceGroup(-1014070071);
            Object object0 = ((s)o1).rememberedValue();
            if((0x380000 & v3) == 0x100000 || object0 == o.Companion.getEmpty()) {
                object0 = new l(l0) {
                    final l $onClickFixedSize;

                    {
                        this.$onClickFixedSize = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(int v) {
                        KDTracker.clickEvent$default(KDTracker.INSTANCE, "size-tab", "size" + v, null, "setsize", 4, null);
                        this.$onClickFixedSize.invoke(v);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ReSizeScreenKt.FixedSizeSelector-03bzQGs(v, e0, ((l)object0), ((s)o1), v3 & 14 | v3 >> 3 & 0x70);
            i1.Spacer(SizeKt.size-VpY3zN4(t0, 10.0f, 20.0f), ((s)o1), 6);
            FeatureBottomBarKt.CommonFeatureBottomBar(z, a2, a3, a4, ComposableSingletons.ReSizeScreenKt.INSTANCE.getLambda-5$resize_release(), ((s)o1), v3 >> 9 & 14 | 0x6000 | v3 >> 18 & 0x70 | v3 >> 18 & 0x380 | v3 >> 18 & 0x1C00, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, v1, e0, z, a0, a1, l0, a2, a3, a4, v2) {
                final int $$changed;
                final e $fixedSizeList;
                final boolean $isSingleImage;
                final int $modifiedWidth;
                final a $onClickCancel;
                final a $onClickConfirm;
                final a $onClickCustom;
                final l $onClickFixedSize;
                final a $onClickMultipleConfirm;
                final a $onClickOriginal;
                final long $originalSize;

                {
                    this.$originalSize = v;
                    this.$modifiedWidth = v1;
                    this.$fixedSizeList = e0;
                    this.$isSingleImage = z;
                    this.$onClickOriginal = a0;
                    this.$onClickCustom = a1;
                    this.$onClickFixedSize = l0;
                    this.$onClickCancel = a2;
                    this.$onClickConfirm = a3;
                    this.$onClickMultipleConfirm = a4;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReSizeScreenKt.access$DefaultTypeToolbarContent-QAiesUA(this.$originalSize, this.$modifiedWidth, this.$fixedSizeList, this.$isSingleImage, this.$onClickOriginal, this.$onClickCustom, this.$onClickFixedSize, this.$onClickCancel, this.$onClickConfirm, this.$onClickMultipleConfirm, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void FixedSizeSelector-03bzQGs(long v, List list0, l l0, o o0, int v1) {
        Object object1;
        o o1 = ((s)o0).startRestartGroup(-2081004833);
        ((s)o1).startReplaceGroup(-1970575242);
        boolean z = ((s)o1).changed(list0);
        Object object0 = ((s)o1).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object1 = MovableContentKt.movableContentOf(b.composableLambdaInstance(0xB4B7B7A1, true, new q(list0, v, l0) {
                final l $onClick;
                final long $originalSize;
                final List $stringResList;

                {
                    this.$stringResList = list0;
                    this.$originalSize = v;
                    this.$onClick = l0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "it");
                    int v1 = (v & 14) == 0 ? v | (((s)o0).changed(w0) ? 4 : 2) : v;
                    if((v1 & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    long v2 = this.$originalSize;
                    l l0 = this.$onClick;
                    for(Object object0: this.$stringResList) {
                        int v3 = ((Number)object0).intValue();
                        String s = String.valueOf(v3);
                        boolean z = g0.A.getWidth-impl(v2) >= v3;
                        ((s)o0).startReplaceGroup(-1506939981);
                        boolean z1 = ((s)o0).changed(l0);
                        boolean z2 = ((s)o0).changed(v3);
                        Object object1 = ((s)o0).rememberedValue();
                        if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                            object1 = new a(v3) {
                                final l $onClick;
                                final int $size;

                                {
                                    this.$onClick = l0;
                                    this.$size = v;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    this.$onClick.invoke(this.$size);
                                }
                            };
                            ((s)o0).updateRememberedValue(object1);
                        }
                        ((s)o0).endReplaceGroup();
                        ReSizeScreenKt.access$ResizeTypeButton(w0, s, false, z, ((a)object1), ((s)o0), v1 & 14 | 0x180, 0);
                    }
                }
            }));
            ((s)o1).updateRememberedValue(object1);
        }
        else {
            object1 = object0;
        }
        ((s)o1).endReplaceGroup();
        switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)((s)o1).consume(OrientationKt.getLocalOrientation())).ordinal()]) {
            case 1: {
                ((s)o1).startReplaceGroup(-1970574745);
                FlowLayoutKt.FlowRow(PaddingKt.padding-VpY3zN4$default(w.Companion, 20.0f, 0.0f, 2, null), Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), 4, 0, null, b.rememberComposableLambda(-2061257412, true, new q(((q)object1)) {
                    final q $buttons;

                    {
                        this.$buttons = q0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((B0)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(B0 b00, o o0, int v) {
                        A.checkNotNullParameter(b00, "$this$FlowRow");
                        if((v & 14) == 0) {
                            v |= (((s)o0).changed(b00) ? 4 : 2);
                        }
                        if((v & 91) == 18 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        w w0 = X0.weight$default(b00, w.Companion, 1.0f, false, 2, null);
                        this.$buttons.invoke(w0, o0, 0);
                    }
                }, ((s)o1), 54), ((s)o1), 0x180DB6, 0x30);
                ((s)o1).endReplaceGroup();
                break;
            }
            case 2: {
                ((s)o1).startReplaceGroup(-1970574366);
                w w0 = PaddingKt.padding-VpY3zN4$default(w.Companion, 0.0f, 20.0f, 1, null);
                androidx.compose.foundation.layout.t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(8.0f);
                FlowLayoutKt.FlowColumn(w0, Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), t0, 4, 0, null, b.rememberComposableLambda(0xB3DFDDF9, true, new q(((q)object1)) {
                    final q $buttons;

                    {
                        this.$buttons = q0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((m0)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(m0 m00, o o0, int v) {
                        A.checkNotNullParameter(m00, "$this$FlowColumn");
                        if((v & 14) == 0) {
                            v |= (((s)o0).changed(m00) ? 4 : 2);
                        }
                        if((v & 91) == 18 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        w w0 = G.weight$default(m00, w.Companion, 1.0f, false, 2, null);
                        this.$buttons.invoke(w0, o0, 0);
                    }
                }, ((s)o1), 54), ((s)o1), 0x180DB6, 0x30);
                ((s)o1).endReplaceGroup();
                break;
            }
            default: {
                ((s)o1).startReplaceGroup(-1970574026);
                ((s)o1).endReplaceGroup();
            }
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, list0, l0, v1) {
                final int $$changed;
                final l $onClick;
                final long $originalSize;
                final List $stringResList;

                {
                    this.$originalSize = v;
                    this.$stringResList = list0;
                    this.$onClick = l0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ReSizeScreenKt.access$FixedSizeSelector-03bzQGs(this.$originalSize, this.$stringResList, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void ResizeController-IzotuRw(w w0, long v, int v1, a a0, a a1, o o0, int v2, int v3) {
        w w1;
        a a3;
        a a2;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x8C92CAC8);
        if((v3 & 1) == 0) {
            v4 = (v2 & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x70) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x380) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            a2 = a0;
        }
        else if((v2 & 0x1C00) == 0) {
            a2 = a0;
            v4 |= (((s)o1).changedInstance(a2) ? 0x800 : 0x400);
        }
        else {
            a2 = a0;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            a3 = a1;
        }
        else if((0xE000 & v2) == 0) {
            a3 = a1;
            v4 |= (((s)o1).changedInstance(a3) ? 0x4000 : 0x2000);
        }
        else {
            a3 = a1;
        }
        if((0xB6DB & v4) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v3 & 1) == 0 ? w0 : w.Companion;
            if((v3 & 8) != 0) {
                a2 = com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1.INSTANCE;
            }
            if((v3 & 16) != 0) {
                a3 = com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2.INSTANCE;
            }
            s s0 = (s)o1;
            s0.startReplaceGroup(-169203087);
            Object object0 = s0.rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = MovableContentKt.movableContentOf(b.composableLambdaInstance(0x10004C4C, true, new U7.s(a2, a3) {
                    final a $onClickCustom;
                    final a $onClickOriginal;

                    {
                        this.$onClickOriginal = a0;
                        this.$onClickCustom = a1;
                        super(5);
                    }

                    @Override  // U7.s
                    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                        this.invoke--HDNwks(((w)object0), ((g0.A)object1).unbox-impl(), ((Number)object2).intValue(), ((o)object3), ((Number)object4).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke--HDNwks(w w0, long v, int v1, o o0, int v2) {
                        A.checkNotNullParameter(w0, "modifier");
                        int v3 = (v2 & 14) == 0 ? (((s)o0).changed(w0) ? 4 : 2) | v2 : v2;
                        if((v2 & 0x70) == 0) {
                            v3 |= (((s)o0).changed(v) ? 0x20 : 16);
                        }
                        if((v2 & 0x380) == 0) {
                            v3 |= (((s)o0).changed(v1) ? 0x100 : 0x80);
                        }
                        if((v3 & 5851) == 1170 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        int v4 = g0.A.getWidth-impl(v) < v1 || v1 <= 0 ? 1 : 0;
                        ReSizeScreenKt.access$ResizeTypeButton(w0, Z.k.stringResource(string.resize_original_size, new Object[]{g0.A.getWidth-impl(v), g0.A.getHeight-impl(v)}, o0, 0x40), v4, true, this.$onClickOriginal, o0, v3 & 14 | 0xC00, 0);
                        Integer integer0 = v1;
                        String s = null;
                        if(v4 != 0) {
                            integer0 = null;
                        }
                        if(integer0 != null) {
                            s = integer0.toString();
                        }
                        ((s)o0).startReplaceGroup(0x8F02037F);
                        if(s == null) {
                            s = Z.k.stringResource(string.resize_change_size, ((s)o0), 0);
                        }
                        ((s)o0).endReplaceGroup();
                        ReSizeScreenKt.access$ResizeTypeButton(w0, s, ((boolean)(v4 ^ 1)), g0.A.getWidth-impl(v) >= 10, this.$onClickCustom, ((s)o0), v3 & 14, 0);
                    }
                }));
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)s0.consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    s0.startReplaceGroup(-169202141);
                    w w3 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(w2, 20.0f, 0.0f, 2, null), 0.0f, 1, null);
                    n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), g.Companion.getTop(), s0, 6);
                    int v5 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w4 = n.materializeModifier(s0, w3);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a4 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a4);
                    }
                    else {
                        s0.useNode();
                    }
                    p p0 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                        z.w(v5, s0, v5, p0);
                    }
                    Updater.set-impl(s0, w4, f1.getSetModifier());
                    ((U7.s)object0).invoke(SizeKt.height-3ABfNKs(X0.weight$default(Y0.INSTANCE, w.Companion, 1.0f, false, 2, null), 50.0f), g0.A.box-impl(v), v1, s0, ((int)(v4 & 0x70 | 0xC00 | v4 & 0x380)));
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                case 2: {
                    s0.startReplaceGroup(0xF5EA2FF1);
                    w w5 = SizeKt.fillMaxHeight$default(PaddingKt.padding-VpY3zN4$default(w2, 0.0f, 20.0f, 1, null), 0.0f, 1, null);
                    n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), g.Companion.getStart(), s0, 6);
                    int v6 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f2 = s0.getCurrentCompositionLocalMap();
                    w w6 = n.materializeModifier(s0, w5);
                    f f3 = androidx.compose.ui.node.g.Companion;
                    a a5 = f3.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a5);
                    }
                    else {
                        s0.useNode();
                    }
                    p p1 = z.e(f3, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                        z.w(v6, s0, v6, p1);
                    }
                    Updater.set-impl(s0, w6, f3.getSetModifier());
                    ((U7.s)object0).invoke(SizeKt.width-3ABfNKs(G.weight$default(H.INSTANCE, w.Companion, 1.0f, false, 2, null), 50.0f), g0.A.box-impl(v), v1, s0, ((int)(v4 & 0x70 | 0xC00 | v4 & 0x380)));
                    s0.endNode();
                    s0.endReplaceGroup();
                    break;
                }
                default: {
                    s0.startReplaceGroup(-169201261);
                    s0.endReplaceGroup();
                }
            }
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v, v1, a2, a3, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $modifiedWidth;
                final w $modifier;
                final a $onClickCustom;
                final a $onClickOriginal;
                final long $originalSize;

                {
                    this.$modifier = w0;
                    this.$originalSize = v;
                    this.$modifiedWidth = v1;
                    this.$onClickOriginal = a0;
                    this.$onClickCustom = a1;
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
                    ReSizeScreenKt.access$ResizeController-IzotuRw(this.$modifier, this.$originalSize, this.$modifiedWidth, this.$onClickOriginal, this.$onClickCustom, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1 extends Lambda implements a {
            public static final com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1 INSTANCE;

            static {
                com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1.INSTANCE = new com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1();
            }

            public com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2 INSTANCE;

            static {
                com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2.INSTANCE = new com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2();
            }

            public com.kakao.kandinsky.resize.ReSizeScreenKt.ResizeController.2() {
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

    private static final void ResizePreview(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAA0184E6);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.ReSizeScreenKt.INSTANCE.getLambda-2$resize_release(), o1, 6);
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
                    ReSizeScreenKt.access$ResizePreview(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void ResizePreview2(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x5948A94C);
        if(v != 0 || !((s)o1).getSkipping()) {
            ThemeKt.KandinskyTheme(ComposableSingletons.ReSizeScreenKt.INSTANCE.getLambda-4$resize_release(), o1, 6);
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
                    ReSizeScreenKt.access$ResizePreview2(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void ResizeScreen(ResizeViewModel resizeViewModel0, p p0, l l0, p p1, a a0, o o0, int v) {
        A.checkNotNullParameter(resizeViewModel0, "viewModel");
        A.checkNotNullParameter(p0, "startBounceAnimation");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(p1, "onMultipleConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(0x46D80BDD);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(resizeViewModel0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v1) != 9362 || !((s)o1).getSkipping()) {
            a2 a20 = N1.collectAsState(resizeViewModel0.getUiState(), null, o1, 8, 1);
            BackHandlerKt.BackHandler(false, ReSizeScreenKt.ResizeScreen$lambda$0(a20).getOnBackPressed(), o1, 0, 1);
            androidx.compose.ui.t t0 = w.Companion;
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p2);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            RotatableScreenKt.RotatableScreen-FHprtrg(null, null, ReSizeScreenKt.ResizeScreen$lambda$0(a20).getUpdateContentBounds(), null, 0L, b.rememberComposableLambda(0x57C75703, true, new p(a20, l0, a0, p1) {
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
                    long v1 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOriginalSize-YbymL2g();
                    int v2 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getModifiedWidth();
                    e e0 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getFixedWidthList();
                    boolean z = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).isSingleImage();
                    a a0 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnClickOriginalSize();
                    a a1 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnClickCustomInput();
                    l l0 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnChangeWidth();
                    s s0 = (s)o0;
                    s0.startReplaceGroup(0x2E05736);
                    boolean z1 = s0.changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = s0.rememberedValue();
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
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "cancel-size", null, null, 12, null);
                                ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnBackPressed().invoke();
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    a a2 = FunctionStateKt.skippableLambda(((a)object0), s0, 0);
                    s0.startReplaceGroup(0x2E0586E);
                    boolean z2 = s0.changed(this.$onConfirm);
                    boolean z3 = s0.changed(this.$uiState$delegate);
                    boolean z4 = s0.changed(this.$goHomeState);
                    l l1 = this.$onConfirm;
                    a a3 = this.$goHomeState;
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = s0.rememberedValue();
                    if((z2 | z3 | z4) != 0 || object1 == o.Companion.getEmpty()) {
                        object1 = new a(a3, a21) {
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
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "complete-size", null, null, 12, null);
                                KDPhoto kDPhoto0 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                this.$onConfirm.invoke(kDPhoto0);
                                this.$goHomeState.invoke();
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    a a4 = FunctionStateKt.skippableLambda(((a)object1), s0, 0);
                    s0.startReplaceGroup(0x2E059D7);
                    boolean z5 = s0.changed(this.$onMultipleConfirm);
                    boolean z6 = s0.changed(this.$uiState$delegate);
                    p p0 = this.$onMultipleConfirm;
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = s0.rememberedValue();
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
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "size-tab", "size-tab", null, "applymultiple", 4, null);
                                KDPhoto kDPhoto0 = ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                this.$onMultipleConfirm.invoke(kDPhoto0, "size");
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    ReSizeScreenKt.access$DefaultTypeToolbar-SUCSAKA(null, v1, v2, e0, z, a0, a1, l0, a2, a4, FunctionStateKt.skippableLambda(((a)object2), s0, 0), s0, 0, 0, 1);
                }
            }, s0, 54), s0, 0x30000, 27);
            s0.startReplaceGroup(0x96D1491);
            if(ReSizeScreenKt.ResizeScreen$lambda$0(a20).getScreenType() == ResizeScreenType.Custom) {
                s0.startReplaceGroup(0x111ECCEF);
                Object object0 = s0.rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = S1.mutableStateOf$default(new Y(null, 0L, null, 7, null), null, 2, null);
                    s0.updateRememberedValue(object0);
                }
                s0.endReplaceGroup();
                int v3 = ReSizeScreenKt.ResizeScreen$lambda$0(a20).getMinSize();
                s0.startReplaceGroup(0x111ECD3E);
                boolean z = s0.changed(v3);
                Object object1 = s0.rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = N1.derivedStateOf(new a(((D0)object0), a20) {
                        final D0 $input$delegate;
                        final a2 $uiState$delegate;

                        {
                            this.$input$delegate = d00;
                            this.$uiState$delegate = a20;
                            super(0);
                        }

                        public final Boolean invoke() {
                            return ReSizeScreenKt.access$toIntOrZero(ReSizeScreenKt.access$ResizeScreen$lambda$9$lambda$2(this.$input$delegate)) < ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getMinSize() ? false : true;
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    });
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), W0.INSTANCE.getColorScheme(s0, W0.$stable).getScrim-0d7_KjU(), null, 2, null), s0, 0);
                w w1 = boxScopeInstance0.align(t0, d0.getBottomCenter());
                s0.startReplaceGroup(0x111ECF07);
                boolean z1 = s0.changed(a20);
                Object object2 = s0.rememberedValue();
                if(z1 || object2 == n0.getEmpty()) {
                    object2 = new l(a20) {
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke-ZmokQxo(((T.d)object0).unbox-impl());
                        }

                        public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                            A.checkNotNullParameter(keyEvent0, "it");
                            if(c.equals-impl0(T.g.getKey-ZmokQxo(keyEvent0), c.Companion.getBack-EK5gGoQ())) {
                                ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnBackPressed().invoke();
                                return true;
                            }
                            return false;
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                s0.endReplaceGroup();
                w w2 = androidx.compose.ui.input.key.b.onInterceptKeyBeforeSoftKeyboard(w1, ((l)object2));
                boolean z2 = ReSizeScreenKt.ResizeScreen$lambda$9$lambda$5(((a2)object1));
                Y y0 = ReSizeScreenKt.ResizeScreen$lambda$9$lambda$2(((D0)object0));
                s0.startReplaceGroup(0x111ED073);
                boolean z3 = s0.changed(a20);
                Object object3 = s0.rememberedValue();
                if(z3 || object3 == n0.getEmpty()) {
                    object3 = new l(a20, ((D0)object0)) {
                        final D0 $input$delegate;
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            this.$input$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Y)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Y y0) {
                            A.checkNotNullParameter(y0, "it");
                            int v = g0.A.getWidth-impl(ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOriginalSize-YbymL2g());
                            if(TextUtils.isDigitsOnly(y0.getText()) && !A.areEqual(y0.getText(), "0")) {
                                D0 d00 = this.$input$delegate;
                                if(ReSizeScreenKt.access$toIntOrZero(y0) > v) {
                                    String s = String.valueOf(v);
                                    y0 = new Y(s, i0.TextRange(T.getLastIndex(s) + 1), null, 4, null);
                                }
                                ReSizeScreenKt.access$ResizeScreen$lambda$9$lambda$3(d00, y0);
                            }
                        }
                    };
                    s0.updateRememberedValue(object3);
                }
                s0.endReplaceGroup();
                s0.startReplaceGroup(0x111ED23C);
                boolean z4 = s0.changed(a20);
                Object object4 = s0.rememberedValue();
                if(z4 || object4 == n0.getEmpty()) {
                    object4 = new a(a20, ((D0)object0)) {
                        final D0 $input$delegate;
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            this.$input$delegate = d00;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            ReSizeScreenKt.access$ResizeScreen$lambda$0(this.$uiState$delegate).getOnChangeWidth().invoke(ReSizeScreenKt.access$toIntOrZero(ReSizeScreenKt.access$ResizeScreen$lambda$9$lambda$2(this.$input$delegate)));
                        }
                    };
                    s0.updateRememberedValue(object4);
                }
                s0.endReplaceGroup();
                ReSizeScreenKt.CustomTypeToolbar(w2, z2, y0, ((l)object3), ((a)object4), s0, 0);
            }
            s0.endReplaceGroup();
            s0.endNode();
            ReSizeScreenKt.ConsumeEvent(resizeViewModel0.getEvent(), a0, p0, s0, v1 >> 9 & 0x70 | 8 | v1 << 3 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(resizeViewModel0, p0, l0, p1, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final p $onMultipleConfirm;
                final p $startBounceAnimation;
                final ResizeViewModel $viewModel;

                {
                    this.$viewModel = resizeViewModel0;
                    this.$startBounceAnimation = p0;
                    this.$onConfirm = l0;
                    this.$onMultipleConfirm = p1;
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
                    ReSizeScreenKt.ResizeScreen(this.$viewModel, this.$startBounceAnimation, this.$onConfirm, this.$onMultipleConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final ResizeUiState ResizeScreen$lambda$0(a2 a20) {
        return (ResizeUiState)a20.getValue();
    }

    private static final Y ResizeScreen$lambda$9$lambda$2(D0 d00) {
        return (Y)d00.getValue();
    }

    private static final void ResizeScreen$lambda$9$lambda$3(D0 d00, Y y0) {
        d00.setValue(y0);
    }

    private static final boolean ResizeScreen$lambda$9$lambda$5(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    private static final void ResizeTypeButton(w w0, String s, boolean z, boolean z1, a a0, o o0, int v, int v1) {
        w w1;
        long v5;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-938290216);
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
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((0xE000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v2) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = SizeKt.height-3ABfNKs(w2, 50.0f);
            B.j j0 = B.k.RoundedCornerShape-0680j_4(8.0f);
            ((s)o1).startReplaceGroup(0x95D63AC9);
            androidx.compose.foundation.r r0 = z ? androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, W0.INSTANCE.getColorScheme(((s)o1), W0.$stable).getPrimary-0d7_KjU()) : null;
            ((s)o1).endReplaceGroup();
            KDButtonDefaults kDButtonDefaults0 = KDButtonDefaults.INSTANCE;
            W0 w00 = W0.INSTANCE;
            int v3 = W0.$stable;
            long v4 = w00.getColorScheme(((s)o1), v3).getSecondaryContainer-0d7_KjU();
            if(z) {
                ((s)o1).startReplaceGroup(-1781122074);
                v5 = w00.getColorScheme(((s)o1), v3).getPrimary-0d7_KjU();
            }
            else {
                ((s)o1).startReplaceGroup(-1781122023);
                v5 = w00.getColorScheme(((s)o1), v3).getOnSecondaryContainer-0d7_KjU();
            }
            ((s)o1).endReplaceGroup();
            KDButtonKt.KDButton(a0, w3, z1, j0, kDButtonDefaults0.buttonColors-zf8z9n0(0.0f, v4, v5, 0L, 0L, ((s)o1), KDButtonDefaults.$stable << 15, 25), r0, null, null, b.rememberComposableLambda(0x86C7EF4F, true, new q(z, s) {
                final boolean $selected;
                final String $text;

                {
                    this.$selected = z;
                    this.$text = s;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((androidx.compose.foundation.layout.C)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.foundation.layout.C c0, o o0, int v) {
                    A.checkNotNullParameter(c0, "$this$KDButton");
                    if((v & 81) == 16 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getBodyMedium();
                    androidx.compose.ui.text.font.T t0 = this.$selected ? androidx.compose.ui.text.font.T.Companion.getBold() : null;
                    x x0 = x.box-impl(x.Companion.getCenter-e0LSkKk());
                    TextKt.Text--4IGK_g(this.$text, null, 0L, 0L, null, t0, null, 0L, null, x0, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFDDE);
                }
            }, ((s)o1), 54), ((s)o1), v2 >> 12 & 14 | 0x6000000 | v2 >> 3 & 0x380, 0xC0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, s, z, z1, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final String $text;

                {
                    this.$modifier = w0;
                    this.$text = s;
                    this.$selected = z;
                    this.$enabled = z1;
                    this.$onClick = a0;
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
                    ReSizeScreenKt.access$ResizeTypeButton(this.$modifier, this.$text, this.$selected, this.$enabled, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void access$CustomSizeInputField(w w0, boolean z, Y y0, l l0, a a0, o o0, int v, int v1) {
        ReSizeScreenKt.CustomSizeInputField(w0, z, y0, l0, a0, o0, v, v1);
    }

    public static final void access$CustomTypeToolbar(w w0, boolean z, Y y0, l l0, a a0, o o0, int v) {
        ReSizeScreenKt.CustomTypeToolbar(w0, z, y0, l0, a0, o0, v);
    }

    public static final void access$DefaultTypeToolbar-SUCSAKA(w w0, long v, int v1, e e0, boolean z, a a0, a a1, l l0, a a2, a a3, a a4, o o0, int v2, int v3, int v4) {
        ReSizeScreenKt.DefaultTypeToolbar-SUCSAKA(w0, v, v1, e0, z, a0, a1, l0, a2, a3, a4, o0, v2, v3, v4);
    }

    public static final void access$DefaultTypeToolbarContent-QAiesUA(long v, int v1, e e0, boolean z, a a0, a a1, l l0, a a2, a a3, a a4, o o0, int v2) {
        ReSizeScreenKt.DefaultTypeToolbarContent-QAiesUA(v, v1, e0, z, a0, a1, l0, a2, a3, a4, o0, v2);
    }

    public static final void access$FixedSizeSelector-03bzQGs(long v, List list0, l l0, o o0, int v1) {
        ReSizeScreenKt.FixedSizeSelector-03bzQGs(v, list0, l0, o0, v1);
    }

    public static final void access$ResizeController-IzotuRw(w w0, long v, int v1, a a0, a a1, o o0, int v2, int v3) {
        ReSizeScreenKt.ResizeController-IzotuRw(w0, v, v1, a0, a1, o0, v2, v3);
    }

    public static final void access$ResizePreview(o o0, int v) {
        ReSizeScreenKt.ResizePreview(o0, v);
    }

    public static final void access$ResizePreview2(o o0, int v) {
        ReSizeScreenKt.ResizePreview2(o0, v);
    }

    public static final ResizeUiState access$ResizeScreen$lambda$0(a2 a20) {
        return ReSizeScreenKt.ResizeScreen$lambda$0(a20);
    }

    public static final Y access$ResizeScreen$lambda$9$lambda$2(D0 d00) {
        return ReSizeScreenKt.ResizeScreen$lambda$9$lambda$2(d00);
    }

    public static final void access$ResizeScreen$lambda$9$lambda$3(D0 d00, Y y0) {
        ReSizeScreenKt.ResizeScreen$lambda$9$lambda$3(d00, y0);
    }

    public static final void access$ResizeTypeButton(w w0, String s, boolean z, boolean z1, a a0, o o0, int v, int v1) {
        ReSizeScreenKt.ResizeTypeButton(w0, s, z, z1, a0, o0, v, v1);
    }

    public static final int access$toIntOrZero(Y y0) {
        return ReSizeScreenKt.toIntOrZero(y0);
    }

    private static final int toIntOrZero(Y y0) {
        Integer integer0 = M.toIntOrNull(y0.getText());
        return integer0 == null ? 0 : ((int)integer0);
    }
}

