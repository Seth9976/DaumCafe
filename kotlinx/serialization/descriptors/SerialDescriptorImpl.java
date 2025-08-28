package kotlinx.serialization.descriptors;

import Z7.B;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.G0;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.t;
import kotlinx.serialization.internal.n;
import kotlinx.serialization.internal.u0;

public final class SerialDescriptorImpl implements r, n {
    public final String a;
    public final z b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final r[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final r[] k;
    public final l l;

    public SerialDescriptorImpl(String s, z z0, int v, List list0, a a0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(z0, "kind");
        A.checkNotNullParameter(list0, "typeParameters");
        A.checkNotNullParameter(a0, "builder");
        super();
        this.a = s;
        this.b = z0;
        this.c = v;
        this.d = a0.getAnnotations();
        this.e = s0.toHashSet(a0.getElementNames$kotlinx_serialization_core());
        String[] arr_s = (String[])a0.getElementNames$kotlinx_serialization_core().toArray(new String[0]);
        this.f = arr_s;
        this.g = kotlinx.serialization.internal.s0.compactArray(a0.getElementDescriptors$kotlinx_serialization_core());
        this.h = (List[])a0.getElementAnnotations$kotlinx_serialization_core().toArray(new List[0]);
        this.i = s0.toBooleanArray(a0.getElementOptionality$kotlinx_serialization_core());
        Iterable iterable0 = b0.withIndex(arr_s);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(t.to(((x0)object0).getValue(), ((x0)object0).getIndex()));
        }
        this.j = G0.toMap(arrayList0);
        this.k = kotlinx.serialization.internal.s0.compactArray(list0);
        this.l = kotlin.n.lazy(new U7.a() {
            {
                SerialDescriptorImpl.this = serialDescriptorImpl0;
                super(0);
            }

            public final Integer invoke() {
                r[] arr_r = SerialDescriptorImpl.access$getTypeParametersDescriptors$p(SerialDescriptorImpl.this);
                return u0.hashCodeImpl(SerialDescriptorImpl.this, arr_r);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final r[] access$getTypeParametersDescriptors$p(SerialDescriptorImpl serialDescriptorImpl0) {
        return serialDescriptorImpl0.k;
    }

    @Override
    public boolean equals(Object object0) {
        if(this != object0) {
            if(object0 instanceof SerialDescriptorImpl && (A.areEqual(this.getSerialName(), ((r)object0).getSerialName()) && Arrays.equals(this.k, ((SerialDescriptorImpl)object0).k) && this.getElementsCount() == ((r)object0).getElementsCount())) {
                int v = this.getElementsCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(!A.areEqual(this.getElementDescriptor(v1).getSerialName(), ((r)object0).getElementDescriptor(v1).getSerialName()) || !A.areEqual(this.getElementDescriptor(v1).getKind(), ((r)object0).getElementDescriptor(v1).getKind())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return this.d;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        return this.h[v];
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        return this.g[v];
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        Integer integer0 = (Integer)this.j.get(s);
        return integer0 == null ? -3 : ((int)integer0);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return this.f[v];
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return this.c;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return this.b;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.a;
    }

    @Override  // kotlinx.serialization.internal.n
    public Set getSerialNames() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return ((Number)this.l.getValue()).intValue();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        return this.i[v];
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
        return s0.joinToString$default(B.until(0, this.getElementsCount()), ", ", this.getSerialName() + '(', ")", 0, null, new U7.l() {
            {
                SerialDescriptorImpl.this = serialDescriptorImpl0;
                super(1);
            }

            public final CharSequence invoke(int v) {
                return SerialDescriptorImpl.this.getElementName(v) + ": " + SerialDescriptorImpl.this.getElementDescriptor(v).getSerialName();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, 24, null);
    }
}

