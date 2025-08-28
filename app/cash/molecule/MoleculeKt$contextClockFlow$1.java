package app.cash.molecule;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.channels.y;

@d(c = "app.cash.molecule.MoleculeKt$contextClockFlow$1", f = "molecule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/channels/y;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/channels/y;)V"}, k = 3, mv = {1, 9, 0})
final class MoleculeKt.contextClockFlow.1 extends SuspendLambda implements p {
    final p $body;
    private Object L$0;
    int label;

    public MoleculeKt.contextClockFlow.1(p p0, kotlin.coroutines.d d0) {
        this.$body = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MoleculeKt.contextClockFlow.1(this.$body, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(y y0, kotlin.coroutines.d d0) {
        return ((MoleculeKt.contextClockFlow.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        y y0 = (y)this.L$0;
        app.cash.molecule.MoleculeKt.contextClockFlow.1.1 moleculeKt$contextClockFlow$1$10 = new l() {
            final y $$this$channelFlow;

            {
                this.$$this$channelFlow = y0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                kotlinx.coroutines.channels.r.getOrThrow-impl(this.$$this$channelFlow.trySend-JP2dKIU(object0));
            }
        };
        MoleculeKt.launchMolecule(y0, RecompositionMode.ContextClock, moleculeKt$contextClockFlow$1$10, this.$body);
        return L.INSTANCE;
    }
}

