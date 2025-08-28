package net.daum.mf.login.ui.web;

import U7.p;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.model.DaumLoginMailCreationResult;

public final class DaumLoginMailCreationViewModel extends D0 {
    public final P e;
    public final e0 f;

    public DaumLoginMailCreationViewModel() {
        super();
        P p0 = f0.MutableStateFlow(k.INSTANCE);
        this.e = p0;
        this.f = j.asStateFlow(p0);
    }

    public final void consumeFailure() {
        do {
            StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.e;
            Object object0 = stateFlowImpl0.getValue();
            m m0 = (m)object0;
            if(m0 instanceof i) {
                m0 = null;
            }
        }
        while(!stateFlowImpl0.compareAndSet(object0, m0));
    }

    public final void consumeSuccess() {
        do {
            StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.e;
            Object object0 = stateFlowImpl0.getValue();
            m m0 = (m)object0;
            if(m0 instanceof l) {
                m0 = null;
            }
        }
        while(!stateFlowImpl0.compareAndSet(object0, m0));
    }

    public final e0 getUiState() {
        return this.f;
    }

    public final void onMailCreated(net.daum.mf.login.util.l l0) {
        A.checkNotNullParameter(l0, "result");
        if(T.isBlank(l0.getDaumId())) {
            ((StateFlowImpl)this.e).setValue(i.INSTANCE);
            return;
        }
        kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), null, null, new p(l0, null) {
            final net.daum.mf.login.util.l $result;
            Object L$0;
            int label;

            {
                DaumLoginMailCreationViewModel.this = daumLoginMailCreationViewModel0;
                this.$result = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.ui.web.DaumLoginMailCreationViewModel.onMailCreated.1(DaumLoginMailCreationViewModel.this, this.$result, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.ui.web.DaumLoginMailCreationViewModel.onMailCreated.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                P p1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ((StateFlowImpl)DaumLoginMailCreationViewModel.this.e).setValue(net.daum.mf.login.ui.web.j.INSTANCE);
                        P p0 = DaumLoginMailCreationViewModel.this.e;
                        this.L$0 = p0;
                        this.label = 1;
                        Object object2 = DaumLoginRepository.INSTANCE.updateDaumId-gIAlu-s(this.$result.getDaumId(), this);
                        if(object2 == object1) {
                            return object1;
                        }
                        p1 = p0;
                        object3 = object2;
                        break;
                    }
                    case 1: {
                        p1 = (P)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = ((Result)object0).unbox-impl();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                l l0 = Result.exceptionOrNull-impl(object3) == null ? new l(((DaumLoginMailCreationResult)object3)) : i.INSTANCE;
                ((StateFlowImpl)p1).setValue(l0);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final void onWithDraw() {
        kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                DaumLoginMailCreationViewModel.this = daumLoginMailCreationViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.ui.web.DaumLoginMailCreationViewModel.onWithDraw.1(DaumLoginMailCreationViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.ui.web.DaumLoginMailCreationViewModel.onWithDraw.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ((StateFlowImpl)DaumLoginMailCreationViewModel.this.e).setValue(net.daum.mf.login.ui.web.j.INSTANCE);
                        this.label = 1;
                        if(DaumLoginRepository.INSTANCE.withDraw-IoAF18A(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        ((Result)object0).unbox-impl();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ((StateFlowImpl)DaumLoginMailCreationViewModel.this.e).setValue(i.INSTANCE);
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

