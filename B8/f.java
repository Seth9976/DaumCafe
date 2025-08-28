package b8;

import B.e;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;

public final class f {
    public final FunctionClassKind a;
    public final int b;

    public f(FunctionClassKind functionClassKind0, int v) {
        A.checkNotNullParameter(functionClassKind0, "kind");
        super();
        this.a = functionClassKind0;
        this.b = v;
    }

    public final FunctionClassKind component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return this.a == ((f)object0).a ? this.b == ((f)object0).b : false;
    }

    public final FunctionClassKind getKind() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KindWithArity(kind=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", arity=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

