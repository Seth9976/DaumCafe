package Tb;

import J8.j;
import J8.l;
import Z7.B;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;

public class f implements b {
    public static final int $stable = 8;
    private final Enum defaultValue;
    private final r descriptor;
    private final Map lookup;
    private final Map reverseLookup;
    private final Enum[] values;

    public f(Class class0, Enum enum0) {
        A.checkNotNullParameter(class0, "clazz");
        A.checkNotNullParameter(enum0, "defaultValue");
        super();
        this.defaultValue = enum0;
        Object[] arr_object = class0.getEnumConstants();
        A.checkNotNull(arr_object);
        this.values = (Enum[])arr_object;
        String s = G.getOrCreateKotlinClass(enum0.getClass()).getQualifiedName();
        A.checkNotNull(s);
        this.descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor(s, o.INSTANCE);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(((Enum[])arr_object).length), 16));
        for(int v1 = 0; v1 < ((Enum[])arr_object).length; ++v1) {
            Enum enum1 = ((Enum[])arr_object)[v1];
            linkedHashMap0.put(enum1, enum1.name());
        }
        this.lookup = linkedHashMap0;
        Enum[] arr_enum = this.values;
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_enum.length), 16));
        for(int v = 0; v < arr_enum.length; ++v) {
            Enum enum2 = arr_enum[v];
            linkedHashMap1.put(enum2.name(), enum2);
        }
        this.reverseLookup = linkedHashMap1;
    }

    public Enum deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        String s = j0.decodeString();
        Object object0 = this.reverseLookup.getOrDefault(s, this.defaultValue);
        A.checkNotNullExpressionValue(object0, "getOrDefault(...)");
        return (Enum)object0;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.descriptor;
    }

    public void serialize(l l0, Enum enum0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(enum0, "value");
        l0.encodeString(((String)G0.getValue(this.lookup, enum0)));
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Enum)object0));
    }
}

