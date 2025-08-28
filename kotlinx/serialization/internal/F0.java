package kotlinx.serialization.internal;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlinx.serialization.descriptors.C;
import kotlinx.serialization.descriptors.q;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class f0 implements r {
    public final String a;
    public final r b;
    public final r c;

    public f0(String s, r r0, r r1, s s1) {
        super();
        this.a = s;
        this.b = r0;
        this.c = r1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f0)) {
            return false;
        }
        if(!A.areEqual(this.getSerialName(), ((f0)object0).getSerialName())) {
            return false;
        }
        return A.areEqual(this.b, ((f0)object0).b) ? A.areEqual(this.c, ((f0)object0).c) : false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return q.getAnnotations(this);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        if(v >= 0) {
            return h0.emptyList();
        }
        StringBuilder stringBuilder0 = d.f(v, "Illegal index ", ", ");
        stringBuilder0.append(this.getSerialName());
        stringBuilder0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        if(v >= 0) {
            switch(v % 2) {
                case 0: {
                    return this.b;
                }
                case 1: {
                    return this.c;
                }
                default: {
                    throw new IllegalStateException("Unreached");
                }
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Illegal index ", ", ");
        stringBuilder0.append(this.getSerialName());
        stringBuilder0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        Integer integer0 = M.toIntOrNull(s);
        if(integer0 == null) {
            throw new IllegalArgumentException(s + " is not a valid map index");
        }
        return (int)integer0;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return String.valueOf(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return 2;
    }

    public final r getKeyDescriptor() {
        return this.b;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return C.INSTANCE;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.a;
    }

    public final r getValueDescriptor() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + this.getSerialName().hashCode() * 0x1F) * 0x1F;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        if(v >= 0) {
            return false;
        }
        StringBuilder stringBuilder0 = d.f(v, "Illegal index ", ", ");
        stringBuilder0.append(this.getSerialName());
        stringBuilder0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return false;
    }

    @Override
    public String toString() {
        return this.getSerialName() + '(' + this.b + ", " + this.c + ')';
    }
}

