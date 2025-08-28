package kotlin;

import U7.a;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B!\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000F\u001A\u00020\u0010H\u0016J\b\u0010\u0011\u001A\u00020\u0012H\u0016J\b\u0010\u0013\u001A\u00020\bH\u0002R\u0016\u0010\u0005\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\bX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001A\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\r\u0010\u000E¨\u0006\u0014"}, d2 = {"Lkotlin/SynchronizedLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initializer", "Lkotlin/Function0;", "lock", "", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)V", "_value", "value", "getValue", "()Ljava/lang/Object;", "isInitialized", "", "toString", "", "writeReplace", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class SynchronizedLazyImpl implements Serializable, l {
    private volatile Object _value;
    private a initializer;
    private final Object lock;

    public SynchronizedLazyImpl(a a0, Object object0) {
        A.checkNotNullParameter(a0, "initializer");
        super();
        this.initializer = a0;
        this._value = G.INSTANCE;
        if(object0 == null) {
            object0 = this;
        }
        this.lock = object0;
    }

    public SynchronizedLazyImpl(a a0, Object object0, int v, s s0) {
        if((v & 2) != 0) {
            object0 = null;
        }
        this(a0, object0);
    }

    @Override  // kotlin.l
    public Object getValue() {
        Object object2;
        Object object0 = this._value;
        G g0 = G.INSTANCE;
        if(object0 != g0) {
            return object0;
        }
        Object object1 = this.lock;
        __monitor_enter(object1);
        try {
            object2 = this._value;
            if(object2 == g0) {
                a a0 = this.initializer;
                A.checkNotNull(a0);
                object2 = a0.invoke();
                this._value = object2;
                this.initializer = null;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return object2;
    }

    @Override  // kotlin.l
    public boolean isInitialized() {
        return this._value != G.INSTANCE;
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.isInitialized() ? String.valueOf(this.getValue()) : "Lazy value not initialized yet.";
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(this.getValue());
    }
}

