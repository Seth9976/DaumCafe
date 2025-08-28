package kotlinx.serialization.internal;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.descriptors.D;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.w;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.descriptors.z;

public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {
    public final y m;
    public final l n;

    public EnumDescriptor(String s, int v) {
        A.checkNotNullParameter(s, "name");
        super(s, null, v, 2, null);
        this.m = y.INSTANCE;
        this.n = n.lazy(new a(s, this) {
            final int $elementsCount;
            final String $name;

            {
                this.$elementsCount = v;
                this.$name = s;
                EnumDescriptor.this = enumDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r[] invoke() {
                int v = this.$elementsCount;
                r[] arr_r = new r[v];
                for(int v1 = 0; v1 < v; ++v1) {
                    arr_r[v1] = SerialDescriptorsKt.buildSerialDescriptor$default((this.$name + '.' + EnumDescriptor.this.getElementName(v1)), D.INSTANCE, new r[0], null, 8, null);
                }
                return arr_r;
            }
        });
    }

    @Override  // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        if(((r)object0).getKind() != y.INSTANCE) {
            return false;
        }
        return A.areEqual(this.getSerialName(), ((r)object0).getSerialName()) ? A.areEqual(s0.cachedSerialNames(this), s0.cachedSerialNames(((r)object0))) : false;
    }

    @Override  // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public r getElementDescriptor(int v) {
        return ((r[])this.n.getValue())[v];
    }

    @Override  // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public z getKind() {
        return this.m;
    }

    @Override  // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        int v = this.getSerialName().hashCode();
        int v1 = 1;
        for(Object object0: w.getElementNames(this)) {
            String s = (String)object0;
            v1 = v1 * 0x1F + (s == null ? 0 : s.hashCode());
        }
        return v * 0x1F + v1;
    }

    @Override  // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public String toString() {
        return kotlin.collections.s0.joinToString$default(w.getElementNames(this), ", ", this.getSerialName() + '(', ")", 0, null, null, 56, null);
    }
}

