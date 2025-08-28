package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public final class m {
    public final Map kotlinArrayTypeToPrimitiveKotlinType;
    public final Map primitiveKotlinTypeToKotlinArrayType;
    public final Map primitiveTypeToArrayKotlinType;

    public m(EnumMap enumMap0, HashMap hashMap0, HashMap hashMap1) {
        super();
        this.primitiveTypeToArrayKotlinType = enumMap0;
        this.primitiveKotlinTypeToKotlinArrayType = hashMap0;
        this.kotlinArrayTypeToPrimitiveKotlinType = hashMap1;
    }
}

