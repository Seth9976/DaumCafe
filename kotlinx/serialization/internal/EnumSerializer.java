package kotlinx.serialization.internal;

import J8.j;
import U7.a;
import java.util.Arrays;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class EnumSerializer implements b {
    public final Enum[] a;
    public final r b;
    public final l c;

    public EnumSerializer(String s, Enum[] arr_enum) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(arr_enum, "values");
        super();
        this.a = arr_enum;
        this.c = n.lazy(new a(s) {
            final String $serialName;

            {
                EnumSerializer.this = enumSerializer0;
                this.$serialName = s;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final r invoke() {
                r r0 = EnumSerializer.access$getOverriddenDescriptor$p(EnumSerializer.this);
                return r0 == null ? EnumSerializer.access$createUnmarkedDescriptor(EnumSerializer.this, this.$serialName) : r0;
            }
        });
    }

    public EnumSerializer(String s, Enum[] arr_enum, r r0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(arr_enum, "values");
        A.checkNotNullParameter(r0, "descriptor");
        this(s, arr_enum);
        this.b = r0;
    }

    public static final r access$createUnmarkedDescriptor(EnumSerializer enumSerializer0, String s) {
        Enum[] arr_enum = enumSerializer0.a;
        r r0 = new EnumDescriptor(s, arr_enum.length);
        for(int v = 0; v < arr_enum.length; ++v) {
            PluginGeneratedSerialDescriptor.addElement$default(((PluginGeneratedSerialDescriptor)r0), arr_enum[v].name(), false, 2, null);
        }
        return r0;
    }

    public static final r access$getOverriddenDescriptor$p(EnumSerializer enumSerializer0) {
        return enumSerializer0.b;
    }

    public Enum deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        int v = j0.decodeEnum(this.getDescriptor());
        Enum[] arr_enum = this.a;
        if(v < 0 || v >= arr_enum.length) {
            throw new SerializationException(v + " is not among valid " + this.getDescriptor().getSerialName() + " enum values, values size is " + arr_enum.length);
        }
        return arr_enum[v];
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return (r)this.c.getValue();
    }

    public void serialize(J8.l l0, Enum enum0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(enum0, "value");
        Enum[] arr_enum = this.a;
        int v = b0.indexOf(arr_enum, enum0);
        if(v != -1) {
            l0.encodeEnum(this.getDescriptor(), v);
            return;
        }
        String s = Arrays.toString(arr_enum);
        A.checkNotNullExpressionValue(s, "toString(...)");
        throw new SerializationException(enum0 + " is not a valid enum " + this.getDescriptor().getSerialName() + ", must be one of " + s);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((Enum)object0));
    }

    @Override
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + this.getDescriptor().getSerialName() + '>';
    }
}

