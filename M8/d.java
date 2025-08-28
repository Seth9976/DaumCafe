package m8;

import kotlin.reflect.jvm.internal.impl.protobuf.v;

public final class d extends e {
    public final v[] a;

    public d(int v, v[] arr_v) {
        if(arr_v == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'enumEntries\' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
        }
        int v1 = 1;
        int v2 = arr_v.length - 1;
        if(v2 != 0) {
            for(int v3 = 0x1F; v3 >= 0; --v3) {
                if((1 << v3 & v2) != 0) {
                    v1 = v3 + 1;
                    super(v, v1);
                    this.a = arr_v;
                    return;
                }
            }
            throw new IllegalStateException("Empty enum: " + arr_v.getClass());
        }
        super(v, v1);
        this.a = arr_v;
    }

    @Override  // m8.e
    public Object get(int v) {
        return this.get(v);
    }

    public v get(int v) {
        int v1 = (v & (1 << this.bitWidth) - 1 << this.offset) >> this.offset;
        v[] arr_v = this.a;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v v3 = arr_v[v2];
            if(v3.getNumber() == v1) {
                return v3;
            }
        }
        return null;
    }

    @Override  // m8.e
    public int toFlags(Object object0) {
        return this.toFlags(((v)object0));
    }

    public int toFlags(v v0) {
        return v0.getNumber() << this.offset;
    }
}

