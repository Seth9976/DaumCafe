package kotlinx.coroutines;

import U7.q;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class JobSupport.onAwaitInternal.2 extends FunctionReferenceImpl implements q {
    public static final JobSupport.onAwaitInternal.2 INSTANCE;

    static {
        JobSupport.onAwaitInternal.2.INSTANCE = new JobSupport.onAwaitInternal.2();
    }

    public JobSupport.onAwaitInternal.2() {
        super(3, JobSupport.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((JobSupport)object0), object1, object2);
    }

    public final Object invoke(JobSupport jobSupport0, Object object0, Object object1) {
        return JobSupport.access$onAwaitInternalProcessResFunc(jobSupport0, object0, object1);
    }
}

