package com.kakao.kandinsky.signature;

import U7.a;
import U7.l;
import U7.p;
import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.result.t;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.kakao.kandinsky.base.ConsumeDialogKt;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.signature.contract.SignatureEvent.Go;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowDialog;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowHistory;
import com.kakao.kandinsky.signature.contract.SignatureEvent.ShowImageSelector;
import com.kakao.kandinsky.signature.contract.SignatureEvent.UpdateConfirm;
import com.kakao.kandinsky.signature.contract.SignatureEvent.UpdateMultipleConfirm;
import com.kakao.kandinsky.signature.contract.SignatureEvent;
import com.kakao.kandinsky.signature.contract.SignatureState.Image;
import com.kakao.kandinsky.signature.contract.SignatureState.Text;
import com.kakao.kandinsky.signature.contract.SignatureState.TextEditor;
import com.kakao.kandinsky.signature.contract.SignatureState;
import com.kakao.kandinsky.signature.contract.SignatureUiState;
import com.kakao.kandinsky.signature.ui.SavedSignatureBottomSheetKt;
import com.kakao.kandinsky.signature.ui.SignatureMenu;
import com.kakao.kandinsky.signature.ui.SignatureMenuKt;
import com.kakao.kandinsky.textedit.TextEditorKt;
import com.kakao.kandinsky.utils.Logger;
import com.kakao.kdtracker.KDTracker;
import j.g;
import j.k;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001AS\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0018\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000B\u0010\f\u001A\u0081\u0001\u0010\u0015\u001A\u00020\u00042\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r2\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\t2\u001E\u0010\u0014\u001A\u001A\u0012\u0010\u0012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001A²\u0006\f\u0010\u0018\u001A\u00020\u00178\nX\u008A\u0084\u0002²\u0006\u001C\u0010\u0014\u001A\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u00118\n@\nX\u008A\u008E\u0002²\u0006\u0014\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/signature/SignatureVieModel;", "viewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function2;", "", "onMultipleConfirm", "Lkotlin/Function0;", "goHomeState", "SignatureScreen", "(Lcom/kakao/kandinsky/signature/SignatureVieModel;LU7/l;LU7/p;LU7/a;Landroidx/compose/runtime/o;I)V", "Lkotlinx/coroutines/flow/U;", "Lcom/kakao/kandinsky/signature/contract/SignatureEvent;", "event", "showImageSelector", "Lkotlinx/coroutines/flow/h;", "", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "showHistory", "ConsumeEvent", "(Lkotlinx/coroutines/flow/U;LU7/l;LU7/l;LU7/a;LU7/a;LU7/l;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/signature/contract/SignatureUiState;", "uiState", "histories", "signature_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureScreenKt {
    public static final void ConsumeEvent(U u0, l l0, l l1, a a0, a a1, l l2, o o0, int v) {
        A.checkNotNullParameter(u0, "event");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(l1, "onMultipleConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        A.checkNotNullParameter(a1, "showImageSelector");
        A.checkNotNullParameter(l2, "showHistory");
        o o1 = ((s)o0).startRestartGroup(0x7E92DC6);
        ConsumeDialogKt.ConsumeDialog(new h(new h(u0) {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2 signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1 signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1) {
                            signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = (com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.1)d0;
                            int v = signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof ShowDialog) {
                                    signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = 1;
                                    if(i0.emit(object0, signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10) == object2) {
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(signatureScreenKt$ConsumeEvent$$inlined$filterIsInstance$1$20, d0);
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
                com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2 signatureScreenKt$ConsumeEvent$$inlined$map$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.1 signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.1) {
                            signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10 = (com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.1)d0;
                            int v = signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.this = signatureScreenKt$ConsumeEvent$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.this = signatureScreenKt$ConsumeEvent$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                DialogUiState dialogUiState0 = ((ShowDialog)object0).getDialog();
                                signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10.label = 1;
                                return this.$this_unsafeFlow.emit(dialogUiState0, signatureScreenKt$ConsumeEvent$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(signatureScreenKt$ConsumeEvent$$inlined$map$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }, o1, 8);
        EffectsKt.LaunchedEffect(u0, new p(u0, a0, a1, l2, l0, l1, null) {
            final U $event;
            final a $goHomeState;
            final l $onConfirm;
            final l $onMultipleConfirm;
            final l $showHistory;
            final a $showImageSelector;
            int label;

            {
                this.$event = u0;
                this.$goHomeState = a0;
                this.$showImageSelector = a1;
                this.$showHistory = l0;
                this.$onConfirm = l1;
                this.$onMultipleConfirm = l2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2(this.$event, this.$goHomeState, this.$showImageSelector, this.$showHistory, this.$onConfirm, this.$onMultipleConfirm, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1 signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10 = new h() {
                            final h $this_unsafeTransform$inlined;

                            {
                                this.$this_unsafeTransform$inlined = h0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.h
                            public Object collect(i i0, d d0) {
                                com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2 signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20 = new i() {
                                    final i $this_unsafeFlow;

                                    {
                                        this.$this_unsafeFlow = i0;
                                        super();
                                    }

                                    @Override  // kotlinx.coroutines.flow.i
                                    public final Object emit(Object object0, d d0) {
                                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1 signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10;
                                        if(d0 instanceof com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1) {
                                            signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = (com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1)d0;
                                            int v = signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label;
                                            if((v & 0x80000000) == 0) {
                                                signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                    Object L$0;
                                                    Object L$1;
                                                    int label;
                                                    Object result;

                                                    {
                                                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                        super(d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        this.result = object0;
                                                        this.label |= 0x80000000;
                                                        return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                    }
                                                };
                                            }
                                            else {
                                                signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = v ^ 0x80000000;
                                            }
                                        }
                                        else {
                                            signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                Object L$0;
                                                Object L$1;
                                                int label;
                                                Object result;

                                                {
                                                    com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                    super(d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    this.result = object0;
                                                    this.label |= 0x80000000;
                                                    return com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                }
                                            };
                                        }
                                        Object object1 = signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.result;
                                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label) {
                                            case 0: {
                                                r.throwOnFailure(object1);
                                                i i0 = this.$this_unsafeFlow;
                                                if(!(((SignatureEvent)object0) instanceof ShowDialog)) {
                                                    signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = 1;
                                                    if(i0.emit(object0, signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10) == object2) {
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
                                Object object0 = this.$this_unsafeTransform$inlined.collect(signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20, d0);
                                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                            }
                        };
                        com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.2 signatureScreenKt$ConsumeEvent$2$20 = new p(this.$showImageSelector, this.$showHistory, this.$onConfirm, this.$onMultipleConfirm, null) {
                            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                            public final class WhenMappings {
                                public static final int[] $EnumSwitchMapping$0;

                                static {
                                    int[] arr_v = new int[Destination.values().length];
                                    try {
                                        arr_v[Destination.HOME.ordinal()] = 1;
                                    }
                                    catch(NoSuchFieldError unused_ex) {
                                    }
                                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                                }
                            }

                            final a $goHomeState;
                            final l $onConfirm;
                            final l $onMultipleConfirm;
                            final l $showHistory;
                            final a $showImageSelector;
                            Object L$0;
                            int label;

                            {
                                this.$goHomeState = a0;
                                this.$showImageSelector = a1;
                                this.$showHistory = l0;
                                this.$onConfirm = l1;
                                this.$onMultipleConfirm = l2;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.2(this.$goHomeState, this.$showImageSelector, this.$showHistory, this.$onConfirm, this.$onMultipleConfirm, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(SignatureEvent signatureEvent0, d d0) {
                                return ((com.kakao.kandinsky.signature.SignatureScreenKt.ConsumeEvent.2.2)this.create(signatureEvent0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((SignatureEvent)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                SignatureEvent signatureEvent0 = (SignatureEvent)this.L$0;
                                if(!(signatureEvent0 instanceof Go)) {
                                    if(A.areEqual(signatureEvent0, ShowImageSelector.INSTANCE)) {
                                        this.$showImageSelector.invoke();
                                        return L.INSTANCE;
                                    }
                                    if(signatureEvent0 instanceof ShowHistory) {
                                        h h0 = ((ShowHistory)signatureEvent0).getHistories();
                                        this.$showHistory.invoke(h0);
                                        return L.INSTANCE;
                                    }
                                    if(signatureEvent0 instanceof UpdateConfirm) {
                                        KDPhoto kDPhoto0 = ((UpdateConfirm)signatureEvent0).getPhoto();
                                        this.$onConfirm.invoke(kDPhoto0);
                                        this.$goHomeState.invoke();
                                        return L.INSTANCE;
                                    }
                                    if(signatureEvent0 instanceof UpdateMultipleConfirm) {
                                        KDPhoto kDPhoto1 = ((UpdateMultipleConfirm)signatureEvent0).getPhoto();
                                        this.$onMultipleConfirm.invoke(kDPhoto1);
                                    }
                                }
                                else if(WhenMappings.$EnumSwitchMapping$0[((Go)signatureEvent0).getDestination().ordinal()] == 1) {
                                    this.$goHomeState.invoke();
                                    return L.INSTANCE;
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return j.collectLatest(signatureScreenKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10, signatureScreenKt$ConsumeEvent$2$20, this) == object1 ? object1 : L.INSTANCE;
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
        }, o1, 72);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, l0, l1, a0, a1, l2, v) {
                final int $$changed;
                final U $event;
                final a $goHomeState;
                final l $onConfirm;
                final l $onMultipleConfirm;
                final l $showHistory;
                final a $showImageSelector;

                {
                    this.$event = u0;
                    this.$onConfirm = l0;
                    this.$onMultipleConfirm = l1;
                    this.$goHomeState = a0;
                    this.$showImageSelector = a1;
                    this.$showHistory = l2;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureScreenKt.ConsumeEvent(this.$event, this.$onConfirm, this.$onMultipleConfirm, this.$goHomeState, this.$showImageSelector, this.$showHistory, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void SignatureScreen(SignatureVieModel signatureVieModel0, l l0, p p0, a a0, o o0, int v) {
        D0 d00;
        A.checkNotNullParameter(signatureVieModel0, "viewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(p0, "onMultipleConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(0xD9AC0D90);
        a2 a20 = FlowExtKt.collectAsStateWithLifecycle(signatureVieModel0.getUiState(), null, null, null, o1, 8, 7);
        s s0 = (s)o1;
        Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        androidx.activity.compose.j j0 = ActivityResultRegistryKt.rememberLauncherForActivityResult(new k(), new l(context0, a20) {
            final Context $context;
            final a2 $uiState$delegate;

            {
                this.$context = context0;
                this.$uiState$delegate = a20;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Uri)object0));
                return L.INSTANCE;
            }

            public final void invoke(Uri uri0) {
                a2 a20;
                if(uri0 != null) {
                    try {
                        a20 = this.$uiState$delegate;
                        String s = this.$context.getPackageName();
                        this.$context.grantUriPermission(s, uri0, 65);
                        this.$context.getContentResolver().takePersistableUriPermission(uri0, 1);
                    }
                    catch(Exception exception0) {
                        Logger.INSTANCE.log("grantUriPermission error " + exception0);
                    }
                    l l0 = SignatureScreenKt.access$SignatureScreen$lambda$0(a20).getAddSignImage();
                    String s1 = uri0.toString();
                    A.checkNotNullExpressionValue(s1, "toString(...)");
                    l0.invoke(s1);
                }
            }
        }, s0, 8);
        s0.startReplaceGroup(-540764370);
        Object object0 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(null, null, 2, null);
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceGroup();
        s0.startReplaceGroup(0xDFC49779);
        boolean z = s0.changed(a20);
        Object object1 = s0.rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new a(a20) {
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
                    SignatureState signatureState0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                    Logger.INSTANCE.log("current State " + signatureState0);
                    SignatureState signatureState1 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                    L l0 = null;
                    TextEditor signatureState$TextEditor0 = signatureState1 instanceof TextEditor ? ((TextEditor)signatureState1) : null;
                    if(signatureState$TextEditor0 != null) {
                        a a0 = signatureState$TextEditor0.getOnClose();
                        if(a0 != null) {
                            a0.invoke();
                            l0 = L.INSTANCE;
                        }
                    }
                    if(l0 == null) {
                        SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                    }
                }
            };
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceGroup();
        boolean z1 = false;
        BackHandlerKt.BackHandler(false, ((a)object1), s0, 0, 1);
        U u0 = signatureVieModel0.getEvent();
        s0.startReplaceGroup(-540764023);
        boolean z2 = s0.changed(a20);
        if((v & 0x380 ^ 0x180) > 0x100 && s0.changed(p0) || (v & 0x180) == 0x100) {
            z1 = true;
        }
        Object object2 = s0.rememberedValue();
        if((z1 | z2) != 0 || object2 == n0.getEmpty()) {
            object2 = new l(p0, a20) {
                final p $onMultipleConfirm;
                final a2 $uiState$delegate;

                {
                    this.$onMultipleConfirm = p0;
                    this.$uiState$delegate = a20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KDPhoto)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KDPhoto kDPhoto0) {
                    A.checkNotNullParameter(kDPhoto0, "it");
                    SignatureState signatureState0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                    if(A.areEqual(signatureState0, Image.INSTANCE)) {
                        this.$onMultipleConfirm.invoke(kDPhoto0, "imagesignature");
                        return;
                    }
                    if(A.areEqual(signatureState0, Text.INSTANCE)) {
                        com.kakao.kandinsky.core.kdphoto.Signature.Text signature$Text0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getSavedTextSignature();
                        this.$onMultipleConfirm.invoke(kDPhoto0, (signature$Text0 == null || !signature$Text0.getWatermark() ? "textsignature" : "textwatermark"));
                    }
                }
            };
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceGroup();
        com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.3 signatureScreenKt$SignatureScreen$30 = new a(j0) {
            final androidx.activity.compose.j $launcher;

            {
                this.$launcher = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                androidx.activity.result.s s0 = t.PickVisualMediaRequest(g.INSTANCE);
                this.$launcher.launch(s0);
            }
        };
        s0.startReplaceGroup(0xDFC49AAE);
        Object object3 = s0.rememberedValue();
        if(object3 == n0.getEmpty()) {
            object3 = new l(((D0)object0)) {
                final D0 $showHistory$delegate;

                {
                    this.$showHistory$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((h)object0));
                    return L.INSTANCE;
                }

                public final void invoke(h h0) {
                    A.checkNotNullParameter(h0, "it");
                    SignatureScreenKt.access$SignatureScreen$lambda$3(this.$showHistory$delegate, h0);
                }
            };
            s0.updateRememberedValue(object3);
        }
        s0.endReplaceGroup();
        SignatureScreenKt.ConsumeEvent(u0, l0, ((l)object2), a0, signatureScreenKt$SignatureScreen$30, ((l)object3), s0, v & 0x70 | 0x30008 | v & 0x1C00);
        s0.startReplaceGroup(0xDFC49ADC);
        SignatureState signatureState0 = SignatureScreenKt.SignatureScreen$lambda$0(a20).getState();
        if(signatureState0 instanceof TextEditor) {
            s0.startReplaceGroup(0xF2EB9161);
            List list0 = SignatureScreenKt.SignatureScreen$lambda$0(a20).getFonts();
            TextData textData0 = ((TextEditor)signatureState0).getTextData();
            boolean z3 = ((TextEditor)signatureState0).getWaterMark();
            com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.1 signatureScreenKt$SignatureScreen$5$10 = new p(signatureState0) {
                final SignatureState $state;

                {
                    this.$state = signatureState0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((TextData)object0), ((Boolean)object1).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(TextData textData0, boolean z) {
                    A.checkNotNullParameter(textData0, "textData");
                    Logger.INSTANCE.log("texteditor confirm " + textData0 + ", " + z);
                    ((TextEditor)this.$state).getOnChange().invoke(textData0, Boolean.valueOf(z));
                }
            };
            com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.2 signatureScreenKt$SignatureScreen$5$20 = new a(signatureState0) {
                final SignatureState $state;

                {
                    this.$state = signatureState0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ((TextEditor)this.$state).getOnClose().invoke();
                }
            };
            d00 = (D0)object0;
            TextEditorKt.TextSignatureEditor("sign-tab", list0, textData0, z3, signatureScreenKt$SignatureScreen$5$10, signatureScreenKt$SignatureScreen$5$20, s0, 70);
        }
        else {
            d00 = (D0)object0;
            s0.startReplaceGroup(0xF2EB93C7);
            RotatableScreenKt.RotatableScreen-FHprtrg(null, null, SignatureScreenKt.SignatureScreen$lambda$0(a20).getOnChangedContentBounds(), null, 0L, b.rememberComposableLambda(0x643FD868, true, new p(signatureState0, a20) {
                final SignatureState $state;
                final a2 $uiState$delegate;

                {
                    this.$state = signatureState0;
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
                    Signature signature0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getSelectedSignature();
                    SignatureMenu signatureMenu0 = null;
                    com.kakao.kandinsky.core.kdphoto.Signature.Image signature$Image0 = signature0 instanceof com.kakao.kandinsky.core.kdphoto.Signature.Image ? ((com.kakao.kandinsky.core.kdphoto.Signature.Image)signature0) : null;
                    s s0 = (s)o0;
                    s0.startReplaceGroup(607478069);
                    if(signature$Image0 != null) {
                        l l0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnChangeSignAlpha();
                        Z7.h h0 = Z7.A.rangeTo(0.0f, 100.0f);
                        KDSliderKt.KDSlider(null, false, signature$Image0.getAlpha(), l0, 100.0f, com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1.INSTANCE, false, "%s", 0, h0, s0, 0xC36000, 323);
                    }
                    s0.endReplaceGroup();
                    SignatureState signatureState0 = this.$state;
                    if(signatureState0 instanceof Text) {
                        signatureMenu0 = SignatureMenu.Text;
                    }
                    else if(signatureState0 instanceof Image) {
                        signatureMenu0 = SignatureMenu.Image;
                    }
                    s0.startReplaceGroup(607479197);
                    boolean z = s0.changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = s0.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                            public final class com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.2.1.WhenMappings {
                                public static final int[] $EnumSwitchMapping$0;

                                static {
                                    int[] arr_v = new int[SignatureMenu.values().length];
                                    try {
                                        arr_v[SignatureMenu.Text.ordinal()] = 1;
                                    }
                                    catch(NoSuchFieldError unused_ex) {
                                    }
                                    try {
                                        arr_v[SignatureMenu.Image.ordinal()] = 2;
                                    }
                                    catch(NoSuchFieldError unused_ex) {
                                    }
                                    try {
                                        arr_v[SignatureMenu.History.ordinal()] = 3;
                                    }
                                    catch(NoSuchFieldError unused_ex) {
                                    }
                                    com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.2.1.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                                }
                            }

                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((SignatureMenu)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(SignatureMenu signatureMenu0) {
                                A.checkNotNullParameter(signatureMenu0, "it");
                                switch(com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.2.1.WhenMappings.$EnumSwitchMapping$0[signatureMenu0.ordinal()]) {
                                    case 1: {
                                        SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickMenuText().invoke();
                                        return;
                                    }
                                    case 2: {
                                        SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickMenuImage().invoke();
                                        return;
                                    }
                                    case 3: {
                                        SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickMenuHistory().invoke();
                                    }
                                }
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    SignatureMenuKt.SignatureMenu(signatureMenu0, ((l)object0), s0, 0);
                    boolean z1 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).isSingleImage();
                    s0.startReplaceGroup(607480008);
                    boolean z2 = s0.changed(this.$uiState$delegate);
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = s0.rememberedValue();
                    if(z2 || object1 == o.Companion.getEmpty()) {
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
                                String s;
                                KDTracker kDTracker0 = KDTracker.INSTANCE;
                                SignatureState signatureState0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                                if(A.areEqual(signatureState0, Image.INSTANCE)) {
                                    s = "cancel-imagesignature";
                                }
                                else {
                                    s = A.areEqual(signatureState0, Text.INSTANCE) ? "cancel-textsignature" : "cancel-history";
                                }
                                KDTracker.clickEvent$default(kDTracker0, "sign-tab", s, null, null, 12, null);
                                SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(607481395);
                    boolean z3 = s0.changed(this.$uiState$delegate);
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = s0.rememberedValue();
                    if(z3 || object2 == o.Companion.getEmpty()) {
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
                                String s;
                                KDTracker kDTracker0 = KDTracker.INSTANCE;
                                SignatureState signatureState0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                                if(A.areEqual(signatureState0, Image.INSTANCE)) {
                                    s = "complete-imagesignature";
                                }
                                else {
                                    s = A.areEqual(signatureState0, Text.INSTANCE) ? "complete-textsignature" : "complete-history";
                                }
                                KDTracker.clickEvent$default(kDTracker0, "sign-tab", s, null, null, 12, null);
                                SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickConfirm().invoke();
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(607480656);
                    boolean z4 = s0.changed(this.$uiState$delegate);
                    a2 a23 = this.$uiState$delegate;
                    Object object3 = s0.rememberedValue();
                    if(z4 || object3 == o.Companion.getEmpty()) {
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
                                SignatureState signatureState0 = SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getState();
                                if(A.areEqual(signatureState0, Image.INSTANCE)) {
                                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "image-tab", null, "applymultiple", 4, null);
                                    SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickMultipleConfirm().invoke();
                                    return;
                                }
                                if(A.areEqual(signatureState0, Text.INSTANCE)) {
                                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "text-tab", null, "applymultiple", 4, null);
                                    SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getOnClickMultipleConfirm().invoke();
                                }
                            }
                        };
                        s0.updateRememberedValue(object3);
                    }
                    s0.endReplaceGroup();
                    FeatureBottomBarKt.CommonFeatureBottomBar(z1, ((a)object1), ((a)object2), ((a)object3), ComposableSingletons.SignatureScreenKt.INSTANCE.getLambda-1$signature_release(), s0, 0x6000, 0);

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "", "it", "Lkotlin/L;", "invoke", "(Lkotlinx/coroutines/V;F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    final class com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1 extends Lambda implements p {
                        public static final com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1 INSTANCE;

                        static {
                            com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1.INSTANCE = new com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1();
                        }

                        public com.kakao.kandinsky.signature.SignatureScreenKt.SignatureScreen.5.3.1.1() {
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((V)object0), ((Number)object1).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(V v0, float f) {
                            A.checkNotNullParameter(v0, "$this$KDSlider");
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", "image-tab", "transparency-degree", null, 8, null);
                        }
                    }

                }
            }, s0, 54), s0, 0x30000, 27);
        }
        s0.endReplaceGroup();
        s0.endReplaceGroup();
        h h0 = SignatureScreenKt.SignatureScreen$lambda$2(d00);
        if(h0 != null) {
            List list1 = SignatureScreenKt.SignatureScreen$lambda$13$lambda$8(N1.collectAsState(h0, null, null, s0, 56, 2));
            s0.startReplaceGroup(0xDFC4AED0);
            if(list1 != null) {
                s0.startReplaceGroup(0x2435720E);
                boolean z4 = s0.changed(a20);
                Object object4 = s0.rememberedValue();
                if(z4 || object4 == n0.getEmpty()) {
                    object4 = new l("history-tab", a20) {
                        final String $historyTab;
                        final a2 $uiState$delegate;

                        {
                            this.$historyTab = s;
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Signature)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Signature signature0) {
                            A.checkNotNullParameter(signature0, "it");
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", this.$historyTab, "selectsign", null, 8, null);
                            SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getChangeSign().invoke(signature0);
                        }
                    };
                    s0.updateRememberedValue(object4);
                }
                s0.endReplaceGroup();
                s0.startReplaceGroup(607482572);
                boolean z5 = s0.changed(a20);
                Object object5 = s0.rememberedValue();
                if(z5 || object5 == n0.getEmpty()) {
                    object5 = new l("history-tab", a20) {
                        final String $historyTab;
                        final a2 $uiState$delegate;

                        {
                            this.$historyTab = s;
                            this.$uiState$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Number)object0).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(int v) {
                            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sign-tab", this.$historyTab, "deletesign", null, 8, null);
                            SignatureScreenKt.access$SignatureScreen$lambda$0(this.$uiState$delegate).getDeleteHistory().invoke(v);
                        }
                    };
                    s0.updateRememberedValue(object5);
                }
                s0.endReplaceGroup();
                s0.startReplaceGroup(607482761);
                Object object6 = s0.rememberedValue();
                if(object6 == n0.getEmpty()) {
                    object6 = new l(d00) {
                        final D0 $showHistory$delegate;

                        {
                            this.$showHistory$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Boolean)object0).booleanValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            if(z) {
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", "cancel-historytab", null, null, 12, null);
                            }
                            SignatureScreenKt.access$SignatureScreen$lambda$3(this.$showHistory$delegate, null);
                        }
                    };
                    s0.updateRememberedValue(object6);
                }
                s0.endReplaceGroup();
                SavedSignatureBottomSheetKt.SavedSignatureBottomSheet(list1, ((l)object4), ((l)object5), ((l)object6), s0, 3080);
            }
            s0.endReplaceGroup();
        }
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signatureVieModel0, l0, p0, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final p $onMultipleConfirm;
                final SignatureVieModel $viewModel;

                {
                    this.$viewModel = signatureVieModel0;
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
                    SignatureScreenKt.SignatureScreen(this.$viewModel, this.$onConfirm, this.$onMultipleConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final SignatureUiState SignatureScreen$lambda$0(a2 a20) {
        return (SignatureUiState)a20.getValue();
    }

    private static final List SignatureScreen$lambda$13$lambda$8(a2 a20) {
        return (List)a20.getValue();
    }

    private static final h SignatureScreen$lambda$2(D0 d00) {
        return (h)d00.getValue();
    }

    private static final void SignatureScreen$lambda$3(D0 d00, h h0) {
        d00.setValue(h0);
    }

    public static final SignatureUiState access$SignatureScreen$lambda$0(a2 a20) {
        return SignatureScreenKt.SignatureScreen$lambda$0(a20);
    }

    public static final void access$SignatureScreen$lambda$3(D0 d00, h h0) {
        SignatureScreenKt.SignatureScreen$lambda$3(d00, h0);
    }
}

