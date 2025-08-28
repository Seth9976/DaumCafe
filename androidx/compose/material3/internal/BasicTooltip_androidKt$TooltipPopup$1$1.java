package androidx.compose.material3.internal;

import U7.a;
import U7.p;
import androidx.compose.material3.S2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.TooltipPopup.1.1 extends Lambda implements a {
    final V $scope;
    final S2 $state;

    public BasicTooltip_androidKt.TooltipPopup.1.1(S2 s20, V v0) {
        this.$state = s20;
        this.$scope = v0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        if(this.$state.isVisible()) {
            androidx.compose.material3.internal.BasicTooltip_androidKt.TooltipPopup.1.1.1 basicTooltip_androidKt$TooltipPopup$1$1$10 = new p(null) {
                final S2 $state;
                int label;

                {
                    this.$state = s20;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.internal.BasicTooltip_androidKt.TooltipPopup.1.1.1(this.$state, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.internal.BasicTooltip_androidKt.TooltipPopup.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    this.$state.dismiss();
                    return L.INSTANCE;
                }
            };
            l.launch$default(this.$scope, null, null, basicTooltip_androidKt$TooltipPopup$1$1$10, 3, null);
        }
    }
}

