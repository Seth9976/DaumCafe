package kotlinx.serialization.internal;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlinx.serialization.descriptors.B;
import kotlinx.serialization.descriptors.q;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class a0 implements r {
    public final r a;

    public a0(r r0, s s0) {
        super();
        this.a = r0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a0 ? A.areEqual(this.a, ((a0)object0).a) && A.areEqual(this.getSerialName(), ((a0)object0).getSerialName()) : false;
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

    public final r getElementDescriptor() {
        return this.a;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        if(v >= 0) {
            return this.a;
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
            throw new IllegalArgumentException(s + " is not a valid list index");
        }
        return (int)integer0;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return String.valueOf(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return 1;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return B.INSTANCE;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public abstract String getSerialName();

    @Override
    public int hashCode() {
        return this.getSerialName().hashCode() + this.a.hashCode() * 0x1F;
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
        return this.getSerialName() + '(' + this.a + ')';
    }
}

