package kotlinx.serialization.json.internal;

import J8.a;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.text.a0;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.b;
import kotlinx.serialization.modules.f;

public final class v extends a {
    public final kotlinx.serialization.json.internal.a a;
    public final f b;

    public v(kotlinx.serialization.json.internal.a a0, b b0) {
        A.checkNotNullParameter(a0, "lexer");
        A.checkNotNullParameter(b0, "json");
        super();
        this.a = a0;
        this.b = b0.getSerializersModule();
    }

    @Override  // J8.a
    public byte decodeByte() {
        kotlinx.serialization.json.internal.a a0 = this.a;
        String s = a0.consumeStringLenient();
        try {
            return a0.toUByte(s);
        }
        catch(IllegalArgumentException unused_ex) {
            kotlinx.serialization.json.internal.a.fail$default(a0, "Failed to parse type \'UByte\' for input \'" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override  // J8.a
    public int decodeElementIndex(r r0) {
        A.checkNotNullParameter(r0, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override  // J8.a
    public int decodeInt() {
        kotlinx.serialization.json.internal.a a0 = this.a;
        String s = a0.consumeStringLenient();
        try {
            return a0.toUInt(s);
        }
        catch(IllegalArgumentException unused_ex) {
            kotlinx.serialization.json.internal.a.fail$default(a0, "Failed to parse type \'UInt\' for input \'" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override  // J8.a
    public long decodeLong() {
        kotlinx.serialization.json.internal.a a0 = this.a;
        String s = a0.consumeStringLenient();
        try {
            return a0.toULong(s);
        }
        catch(IllegalArgumentException unused_ex) {
            kotlinx.serialization.json.internal.a.fail$default(a0, "Failed to parse type \'ULong\' for input \'" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override  // J8.a
    public short decodeShort() {
        kotlinx.serialization.json.internal.a a0 = this.a;
        String s = a0.consumeStringLenient();
        try {
            return a0.toUShort(s);
        }
        catch(IllegalArgumentException unused_ex) {
            kotlinx.serialization.json.internal.a.fail$default(a0, "Failed to parse type \'UShort\' for input \'" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override  // J8.a
    public f getSerializersModule() {
        return this.b;
    }
}

