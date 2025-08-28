package com.kakao.kandinsky.base;

import U7.a;
import U7.p;
import U7.q;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.base.contract.KDEvent.Go;
import com.kakao.kandinsky.base.contract.KDEvent.ShowDialog;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004B\u000F\u0012\u0006\u0010\u0005\u001A\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001F\u0010\n\u001A\u00028\u00002\u0006\u0010\b\u001A\u00028\u00002\u0006\u0010\t\u001A\u00028\u0001H$¢\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00028\u0001¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u000F\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00028\u0002H\u0004¢\u0006\u0004\b\u000F\u0010\u0007J7\u0010\u0015\u001A\u00020\f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011*\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00020\u00120\u00002\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001A\u0010\t\u001A\b\u0012\u0004\u0012\u00028\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u001D\u0010\u001A\u001A\b\u0012\u0004\u0012\u00028\u00000\u00198\u0006¢\u0006\f\n\u0004\b\u001A\u0010\u001B\u001A\u0004\b\u001C\u0010\u001DR\u001A\u0010\u001E\u001A\b\u0012\u0004\u0012\u00028\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001E\u0010\u0018R\u001D\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00020\u001F8\u0006¢\u0006\f\n\u0004\b\u000E\u0010 \u001A\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/kakao/kandinsky/base/KDMviViewModel;", "UiState", "Intent", "Event", "Landroidx/lifecycle/D0;", "init", "<init>", "(Ljava/lang/Object;)V", "current", "intent", "handleIntent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/L;", "sendIntent", "event", "sendEvent", "U", "I", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "", "changed", "cancel", "(Lcom/kakao/kandinsky/base/KDMviViewModel;Z)V", "Lkotlinx/coroutines/flow/O;", "Lkotlinx/coroutines/flow/O;", "Lkotlinx/coroutines/flow/e0;", "uiState", "Lkotlinx/coroutines/flow/e0;", "getUiState", "()Lkotlinx/coroutines/flow/e0;", "_event", "Lkotlinx/coroutines/flow/U;", "Lkotlinx/coroutines/flow/U;", "getEvent", "()Lkotlinx/coroutines/flow/U;", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class KDMviViewModel extends D0 {
    public static final int $stable = 8;
    private final O _event;
    private final U event;
    private final O intent;
    private final e0 uiState;

    public KDMviViewModel(Object object0) {
        super();
        O o0 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this.intent = o0;
        this.uiState = j.stateIn(j.runningFold(o0, object0, new q() {
            {
                super(3, object0, KDMviViewModel.class, "handleIntent", "handleIntent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 4);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(object0, object1, ((d)object2));
            }

            public final Object invoke(Object object0, Object object1, d d0) {
                return KDMviViewModel.access$uiState$handleIntent(((KDMviViewModel)this.receiver), object0, object1, d0);
            }
        }), E0.getViewModelScope(this), c0.Companion.getEagerly(), object0);
        O o1 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this._event = o1;
        this.event = j.asSharedFlow(o1);
    }

    public static final Object access$uiState$handleIntent(KDMviViewModel kDMviViewModel0, Object object0, Object object1, d d0) {
        return KDMviViewModel.uiState$handleIntent(kDMviViewModel0, object0, object1, d0);
    }

    public final void cancel(KDMviViewModel kDMviViewModel0, boolean z) {
        A.checkNotNullParameter(kDMviViewModel0, "<this>");
        com.kakao.kandinsky.base.KDMviViewModel.cancel.sendGoHomeEvent.1 kDMviViewModel$cancel$sendGoHomeEvent$10 = new a() {
            final KDMviViewModel $this_cancel;

            {
                this.$this_cancel = kDMviViewModel0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Go kDEvent$Go0 = new Go(Destination.HOME);
                this.$this_cancel.sendEvent(kDEvent$Go0);
            }
        };
        if(z) {
            kDMviViewModel0.sendEvent(new ShowDialog(new DialogUiState(0, 0, kDMviViewModel$cancel$sendGoHomeEvent$10, 3, null)));
            return;
        }
        kDMviViewModel$cancel$sendGoHomeEvent$10.invoke();
    }

    public final U getEvent() {
        return this.event;
    }

    public final e0 getUiState() {
        return this.uiState;
    }

    public abstract Object handleIntent(Object arg1, Object arg2);

    public final void sendEvent(Object object0) {
        l.launch$default(E0.getViewModelScope(this), null, null, new p(object0, null) {
            final Object $event;
            int label;

            {
                KDMviViewModel.this = kDMviViewModel0;
                this.$event = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.base.KDMviViewModel.sendEvent.1(KDMviViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.base.KDMviViewModel.sendEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return KDMviViewModel.this._event.emit(this.$event, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    public final void sendIntent(Object object0) {
        l.launch$default(E0.getViewModelScope(this), null, null, new p(object0, null) {
            final Object $intent;
            int label;

            {
                KDMviViewModel.this = kDMviViewModel0;
                this.$intent = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.base.KDMviViewModel.sendIntent.1(KDMviViewModel.this, this.$intent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.base.KDMviViewModel.sendIntent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return KDMviViewModel.this.intent.emit(this.$intent, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    private static final Object uiState$handleIntent(KDMviViewModel kDMviViewModel0, Object object0, Object object1, d d0) {
        return kDMviViewModel0.handleIntent(object0, object1);
    }
}

