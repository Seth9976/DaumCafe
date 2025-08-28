package kotlin.coroutines;

import Ca.b;
import Id.f;
import U7.p;
import androidx.compose.animation.j0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001(B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0001\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\t\u001A\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00062\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u0002H\n0\fH\u0096\u0002¢\u0006\u0002\u0010\rJ5\u0010\u000E\u001A\u0002H\u000F\"\u0004\b\u0000\u0010\u000F2\u0006\u0010\u0010\u001A\u0002H\u000F2\u0018\u0010\u0011\u001A\u0014\u0012\u0004\u0012\u0002H\u000F\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u000F0\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001A\u00020\u00012\n\u0010\u000B\u001A\u0006\u0012\u0002\b\u00030\fH\u0016J\b\u0010\u0015\u001A\u00020\u0016H\u0002J\u0010\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0005\u001A\u00020\u0006H\u0002J\u0010\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001A\u001A\u00020\u0000H\u0002J\u0013\u0010\u001B\u001A\u00020\u00182\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DH\u0096\u0002J\b\u0010\u001E\u001A\u00020\u0016H\u0016J\b\u0010\u001F\u001A\u00020 H\u0016J\b\u0010!\u001A\u00020\u001DH\u0002J\u0019\u0010\"\u001A\u00020#2\n\u0010$\u001A\u00060%j\u0002`&H\u0002¢\u0006\u0002\u0010\'R\u000E\u0010\u0004\u001A\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lkotlin/coroutines/CombinedContext;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext$Element;)V", "get", "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "minusKey", "size", "", "contains", "", "containsAll", "context", "equals", "other", "", "hashCode", "toString", "", "writeReplace", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "(Ljava/io/ObjectInputStream;)V", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CombinedContext implements Serializable, m {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000 \r2\u00060\u0001j\u0002`\u0002:\u0001\rB\u0015\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000B\u001A\u00020\fH\u0002R\u0019\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\n\u001A\u0004\b\b\u0010\t¨\u0006\u000E"}, d2 = {"Lkotlin/coroutines/CombinedContext$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "elements", "", "Lkotlin/coroutines/CoroutineContext;", "<init>", "([Lkotlin/coroutines/CoroutineContext;)V", "getElements", "()[Lkotlin/coroutines/CoroutineContext;", "[Lkotlin/coroutines/CoroutineContext;", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Serialized implements Serializable {
        public static final c Companion;
        private final m[] elements;
        private static final long serialVersionUID;

        static {
            Serialized.Companion = new c(null);
        }

        public Serialized(m[] arr_m) {
            A.checkNotNullParameter(arr_m, "elements");
            super();
            this.elements = arr_m;
        }

        public final m[] getElements() {
            return this.elements;
        }

        private final Object readResolve() {
            m[] arr_m = this.elements;
            Object object0 = EmptyCoroutineContext.INSTANCE;
            for(int v = 0; v < arr_m.length; ++v) {
                object0 = ((m)object0).plus(arr_m[v]);
            }
            return object0;
        }
    }

    private final k element;
    private final m left;

    public CombinedContext(m m0, k k0) {
        A.checkNotNullParameter(m0, "left");
        A.checkNotNullParameter(k0, "element");
        super();
        this.left = m0;
        this.element = k0;
    }

    public static String a(String s, k k0) {
        return CombinedContext.toString$lambda$2(s, k0);
    }

    private final boolean contains(k k0) {
        return A.areEqual(this.get(k0.getKey()), k0);
    }

    private final boolean containsAll(CombinedContext combinedContext0) {
        m m0;
        while(true) {
            if(!this.contains(combinedContext0.element)) {
                return false;
            }
            m0 = combinedContext0.left;
            if(!(m0 instanceof CombinedContext)) {
                break;
            }
            combinedContext0 = (CombinedContext)m0;
        }
        A.checkNotNull(m0, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
        return this.contains(((k)m0));
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof CombinedContext && ((CombinedContext)object0).size() == this.size() && ((CombinedContext)object0).containsAll(this);
    }

    @Override  // kotlin.coroutines.m
    public Object fold(Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        return p0.invoke(this.left.fold(object0, p0), this.element);
    }

    @Override  // kotlin.coroutines.m
    public k get(l l0) {
        m m0;
        A.checkNotNullParameter(l0, "key");
        for(CombinedContext combinedContext0 = this; true; combinedContext0 = (CombinedContext)m0) {
            k k0 = combinedContext0.element.get(l0);
            if(k0 != null) {
                return k0;
            }
            m0 = combinedContext0.left;
            if(!(m0 instanceof CombinedContext)) {
                break;
            }
        }
        return m0.get(l0);
    }

    @Override
    public int hashCode() {
        return this.element.hashCode() + this.left.hashCode();
    }

    @Override  // kotlin.coroutines.m
    public m minusKey(l l0) {
        A.checkNotNullParameter(l0, "key");
        if(this.element.get(l0) != null) {
            return this.left;
        }
        m m0 = this.left.minusKey(l0);
        if(m0 == this.left) {
            return this;
        }
        return m0 == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(m0, this.element);
    }

    @Override  // kotlin.coroutines.m
    public m plus(m m0) {
        return i.plus(this, m0);
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final int size() {
        int v = 2;
        CombinedContext combinedContext0 = this;
        while(true) {
            combinedContext0 = combinedContext0.left instanceof CombinedContext ? ((CombinedContext)combinedContext0.left) : null;
            if(combinedContext0 == null) {
                break;
            }
            ++v;
        }
        return v;
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("["), ((String)this.fold("", new b(19))), ']');
    }

    private static final String toString$lambda$2(String s, k k0) {
        A.checkNotNullParameter(s, "acc");
        A.checkNotNullParameter(k0, "element");
        return s.length() == 0 ? k0.toString() : s + ", " + k0;
    }

    private final Object writeReplace() {
        int v = this.size();
        m[] arr_m = new m[v];
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        f f0 = new f(6, arr_m, ref$IntRef0);
        this.fold(L.INSTANCE, f0);
        if(ref$IntRef0.element != v) {
            throw new IllegalStateException("Check failed.");
        }
        return new Serialized(arr_m);
    }

    private static final L writeReplace$lambda$3(m[] arr_m, Ref.IntRef ref$IntRef0, L l0, k k0) {
        A.checkNotNullParameter(l0, "<unused var>");
        A.checkNotNullParameter(k0, "element");
        int v = ref$IntRef0.element;
        ref$IntRef0.element = v + 1;
        arr_m[v] = k0;
        return L.INSTANCE;
    }
}

