package com.kakao.kandinsky.base;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.base.contract.KDEvent.Go;
import com.kakao.kandinsky.base.contract.KDEvent.ShowDialog;
import com.kakao.kandinsky.base.contract.KDEvent.UpdateConfirm;
import com.kakao.kandinsky.base.contract.KDEvent;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A?\u0010\t\u001A\u00020\u00052\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lkotlinx/coroutines/flow/U;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "event", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "updateConfirm", "Lkotlin/Function0;", "goHomeState", "ConsumeEvent", "(Lkotlinx/coroutines/flow/U;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "base_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ConsumeKDEventKt {
    public static final void ConsumeEvent(U u0, l l0, a a0, o o0, int v) {
        A.checkNotNullParameter(u0, "event");
        A.checkNotNullParameter(l0, "updateConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(1008792094);
        ConsumeDialogKt.ConsumeDialog(new h(new h(u0) {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2 consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.1 consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.1) {
                            consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = (com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.1)d0;
                            int v = consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.this = consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.filterIsInstance.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof ShowDialog) {
                                    consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10.label = 1;
                                    if(i0.emit(object0, consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$2$10) == object2) {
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(consumeKDEventKt$ConsumeEvent$$inlined$filterIsInstance$1$20, d0);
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
                com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2 consumeKDEventKt$ConsumeEvent$$inlined$map$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.1 consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10;
                        if(d0 instanceof com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.1) {
                            consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10 = (com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.1)d0;
                            int v = consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.this = consumeKDEventKt$ConsumeEvent$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.this = consumeKDEventKt$ConsumeEvent$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                DialogUiState dialogUiState0 = ((ShowDialog)object0).getDialog();
                                consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10.label = 1;
                                return this.$this_unsafeFlow.emit(dialogUiState0, consumeKDEventKt$ConsumeEvent$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(consumeKDEventKt$ConsumeEvent$$inlined$map$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }, o1, 8);
        EffectsKt.LaunchedEffect(u0, new p(u0, a0, l0, null) {
            final U $event;
            final a $goHomeState;
            final l $updateConfirm;
            int label;

            {
                this.$event = u0;
                this.$goHomeState = a0;
                this.$updateConfirm = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2(this.$event, this.$goHomeState, this.$updateConfirm, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1 consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10 = new h() {
                            final h $this_unsafeTransform$inlined;

                            {
                                this.$this_unsafeTransform$inlined = h0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.h
                            public Object collect(i i0, d d0) {
                                com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2 consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20 = new i() {
                                    final i $this_unsafeFlow;

                                    {
                                        this.$this_unsafeFlow = i0;
                                        super();
                                    }

                                    @Override  // kotlinx.coroutines.flow.i
                                    public final Object emit(Object object0, d d0) {
                                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1 consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10;
                                        if(d0 instanceof com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1) {
                                            consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = (com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.1)d0;
                                            int v = consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label;
                                            if((v & 0x80000000) == 0) {
                                                consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                    Object L$0;
                                                    Object L$1;
                                                    int label;
                                                    Object result;

                                                    {
                                                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                        super(d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        this.result = object0;
                                                        this.label |= 0x80000000;
                                                        return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                    }
                                                };
                                            }
                                            else {
                                                consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = v ^ 0x80000000;
                                            }
                                        }
                                        else {
                                            consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                                Object L$0;
                                                Object L$1;
                                                int label;
                                                Object result;

                                                {
                                                    com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this = consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20;
                                                    super(d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    this.result = object0;
                                                    this.label |= 0x80000000;
                                                    return com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                                                }
                                            };
                                        }
                                        Object object1 = consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.result;
                                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label) {
                                            case 0: {
                                                r.throwOnFailure(object1);
                                                i i0 = this.$this_unsafeFlow;
                                                if(!(((KDEvent)object0) instanceof ShowDialog)) {
                                                    consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10.label = 1;
                                                    if(i0.emit(object0, consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$2$10) == object2) {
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
                                Object object0 = this.$this_unsafeTransform$inlined.collect(consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$1$20, d0);
                                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                            }
                        };
                        com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.2 consumeKDEventKt$ConsumeEvent$2$20 = new p(this.$updateConfirm, null) {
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
                            final l $updateConfirm;
                            Object L$0;
                            int label;

                            {
                                this.$goHomeState = a0;
                                this.$updateConfirm = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.2(this.$goHomeState, this.$updateConfirm, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(KDEvent kDEvent0, d d0) {
                                return ((com.kakao.kandinsky.base.ConsumeKDEventKt.ConsumeEvent.2.2)this.create(kDEvent0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((KDEvent)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                KDEvent kDEvent0 = (KDEvent)this.L$0;
                                if(kDEvent0 instanceof Go) {
                                    if(WhenMappings.$EnumSwitchMapping$0[((Go)kDEvent0).getDestination().ordinal()] == 1) {
                                        this.$goHomeState.invoke();
                                        return L.INSTANCE;
                                    }
                                }
                                else if(kDEvent0 instanceof UpdateConfirm) {
                                    KDPhoto kDPhoto0 = ((UpdateConfirm)kDEvent0).getPhoto();
                                    this.$updateConfirm.invoke(kDPhoto0);
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return j.collectLatest(consumeKDEventKt$ConsumeEvent$2$invokeSuspend$$inlined$filter$10, consumeKDEventKt$ConsumeEvent$2$20, this) == object1 ? object1 : L.INSTANCE;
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
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, l0, a0, v) {
                final int $$changed;
                final U $event;
                final a $goHomeState;
                final l $updateConfirm;

                {
                    this.$event = u0;
                    this.$updateConfirm = l0;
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
                    ConsumeKDEventKt.ConsumeEvent(this.$event, this.$updateConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

