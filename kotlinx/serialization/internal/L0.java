package kotlinx.serialization.internal;

import J8.b;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.f;

public final class l0 extends b {
    public static final l0 INSTANCE;
    public static final f a;

    static {
        l0.INSTANCE = new l0();  // 初始化器: LJ8/b;-><init>()V
        l0.a = SerializersModuleBuildersKt.EmptySerializersModule();
    }

    @Override  // J8.b
    public void encodeBoolean(boolean z) {
    }

    @Override  // J8.b
    public void encodeByte(byte b) {
    }

    @Override  // J8.b
    public void encodeChar(char c) {
    }

    @Override  // J8.b
    public void encodeDouble(double f) {
    }

    @Override  // J8.b
    public void encodeEnum(r r0, int v) {
        A.checkNotNullParameter(r0, "enumDescriptor");
    }

    @Override  // J8.b
    public void encodeFloat(float f) {
    }

    @Override  // J8.b
    public void encodeInt(int v) {
    }

    @Override  // J8.b
    public void encodeLong(long v) {
    }

    @Override  // J8.b
    public void encodeNull() {
    }

    @Override  // J8.b
    public void encodeShort(short v) {
    }

    @Override  // J8.b
    public void encodeString(String s) {
        A.checkNotNullParameter(s, "value");
    }

    @Override  // J8.b
    public void encodeValue(Object object0) {
        A.checkNotNullParameter(object0, "value");
    }

    @Override  // J8.b
    public f getSerializersModule() {
        return l0.a;
    }
}

