package kotlin;

import U7.a;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u001A*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004:\u0001\u001AB\u0015\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0011\u001A\u00020\u0012H\u0016J\b\u0010\u0013\u001A\u00020\u0014H\u0016J\b\u0010\u0015\u001A\u00020\nH\u0002J\u0010\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019H\u0002R\u0016\u0010\u0005\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\u000B\u001A\u00020\nX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR\u0014\u0010\u000E\u001A\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lkotlin/SafePublicationLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initializer", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "_value", "", "final", "getFinal$annotations", "()V", "value", "getValue", "()Ljava/lang/Object;", "isInitialized", "", "toString", "", "writeReplace", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class SafePublicationLazyImpl implements Serializable, l {
    public static final s Companion;
    private volatile Object _value;
    private final Object final;
    private volatile a initializer;
    private static final AtomicReferenceFieldUpdater valueUpdater;

    static {
        SafePublicationLazyImpl.Companion = new s(null);
        SafePublicationLazyImpl.valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    }

    public SafePublicationLazyImpl(a a0) {
        A.checkNotNullParameter(a0, "initializer");
        super();
        this.initializer = a0;
        this._value = G.INSTANCE;
        this.final = G.INSTANCE;
    }

    private static void getFinal$annotations() {
    }

    @Override  // kotlin.l
    public Object getValue() {
        Object object0 = this._value;
        G g0 = G.INSTANCE;
        if(object0 != g0) {
            return object0;
        }
        a a0 = this.initializer;
        if(a0 != null) {
            Object object1 = a0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = SafePublicationLazyImpl.valueUpdater;
            while(true) {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, g0, object1)) {
                    this.initializer = null;
                    return object1;
                }
                if(atomicReferenceFieldUpdater0.get(this) != g0) {
                    break;
                }
            }
        }
        return this._value;
    }

    @Override  // kotlin.l
    public boolean isInitialized() {
        return this._value != G.INSTANCE;
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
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

