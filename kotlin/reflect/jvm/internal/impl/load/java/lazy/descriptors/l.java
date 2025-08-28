package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class l {
    public final L a;
    public final L b;
    public final List c;
    public final List d;
    public final boolean e;
    public final List f;

    public l(L l0, L l1, List list0, List list1, boolean z, List list2) {
        A.checkNotNullParameter(l0, "returnType");
        A.checkNotNullParameter(list0, "valueParameters");
        A.checkNotNullParameter(list1, "typeParameters");
        A.checkNotNullParameter(list2, "errors");
        super();
        this.a = l0;
        this.b = l1;
        this.c = list0;
        this.d = list1;
        this.e = z;
        this.f = list2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(!A.areEqual(this.a, ((l)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((l)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((l)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((l)object0).d)) {
            return false;
        }
        return this.e == ((l)object0).e ? A.areEqual(this.f, ((l)object0).f) : false;
    }

    public final List getErrors() {
        return this.f;
    }

    public final boolean getHasStableParameterNames() {
        return this.e;
    }

    public final L getReceiverType() {
        return this.b;
    }

    public final L getReturnType() {
        return this.a;
    }

    public final List getTypeParameters() {
        return this.d;
    }

    public final List getValueParameters() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = j0.i(this.d, j0.i(this.c, (this.a.hashCode() * 0x1F + (this.b == null ? 0 : this.b.hashCode())) * 0x1F, 0x1F), 0x1F);
        int v1 = this.e;
        if(v1) {
            v1 = 1;
        }
        return this.f.hashCode() + (v + v1) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MethodSignatureData(returnType=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", receiverType=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", valueParameters=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", typeParameters=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", hasStableParameterNames=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", errors=");
        return a.u(stringBuilder0, this.f, ')');
    }
}

