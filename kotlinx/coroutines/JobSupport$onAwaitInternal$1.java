package kotlinx.coroutines;

import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.n;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class JobSupport.onAwaitInternal.1 extends FunctionReferenceImpl implements q {
    public static final JobSupport.onAwaitInternal.1 INSTANCE;

    static {
        JobSupport.onAwaitInternal.1.INSTANCE = new JobSupport.onAwaitInternal.1();
    }

    public JobSupport.onAwaitInternal.1() {
        super(3, JobSupport.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((JobSupport)object0), ((n)object1), object2);
        return L.INSTANCE;
    }

    public final void invoke(JobSupport jobSupport0, n n0, Object object0) {
        JobSupport.access$onAwaitInternalRegFunc(jobSupport0, n0, object0);
    }
}

