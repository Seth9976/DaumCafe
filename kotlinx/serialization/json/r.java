package kotlinx.serialization.json;

import J8.h;
import J8.l;
import kotlinx.serialization.modules.f;

public interface r extends h, l {
    @Override  // J8.l
    h beginCollection(kotlinx.serialization.descriptors.r arg1, int arg2);

    @Override  // J8.l
    h beginStructure(kotlinx.serialization.descriptors.r arg1);

    @Override  // J8.l
    void encodeBoolean(boolean arg1);

    @Override  // J8.h
    void encodeBooleanElement(kotlinx.serialization.descriptors.r arg1, int arg2, boolean arg3);

    @Override  // J8.l
    void encodeByte(byte arg1);

    @Override  // J8.h
    void encodeByteElement(kotlinx.serialization.descriptors.r arg1, int arg2, byte arg3);

    @Override  // J8.l
    void encodeChar(char arg1);

    @Override  // J8.h
    void encodeCharElement(kotlinx.serialization.descriptors.r arg1, int arg2, char arg3);

    @Override  // J8.l
    void encodeDouble(double arg1);

    @Override  // J8.h
    void encodeDoubleElement(kotlinx.serialization.descriptors.r arg1, int arg2, double arg3);

    @Override  // J8.l
    void encodeEnum(kotlinx.serialization.descriptors.r arg1, int arg2);

    @Override  // J8.l
    void encodeFloat(float arg1);

    @Override  // J8.h
    void encodeFloatElement(kotlinx.serialization.descriptors.r arg1, int arg2, float arg3);

    @Override  // J8.l
    l encodeInline(kotlinx.serialization.descriptors.r arg1);

    @Override  // J8.h
    l encodeInlineElement(kotlinx.serialization.descriptors.r arg1, int arg2);

    @Override  // J8.l
    void encodeInt(int arg1);

    @Override  // J8.h
    void encodeIntElement(kotlinx.serialization.descriptors.r arg1, int arg2, int arg3);

    void encodeJsonElement(m arg1);

    @Override  // J8.l
    void encodeLong(long arg1);

    @Override  // J8.h
    void encodeLongElement(kotlinx.serialization.descriptors.r arg1, int arg2, long arg3);

    @Override  // J8.l
    void encodeNotNullMark();

    @Override  // J8.l
    void encodeNull();

    @Override  // J8.h
    void encodeNullableSerializableElement(kotlinx.serialization.descriptors.r arg1, int arg2, kotlinx.serialization.h arg3, Object arg4);

    @Override  // J8.l
    void encodeNullableSerializableValue(kotlinx.serialization.h arg1, Object arg2);

    @Override  // J8.h
    void encodeSerializableElement(kotlinx.serialization.descriptors.r arg1, int arg2, kotlinx.serialization.h arg3, Object arg4);

    @Override  // J8.l
    void encodeSerializableValue(kotlinx.serialization.h arg1, Object arg2);

    @Override  // J8.l
    void encodeShort(short arg1);

    @Override  // J8.h
    void encodeShortElement(kotlinx.serialization.descriptors.r arg1, int arg2, short arg3);

    @Override  // J8.l
    void encodeString(String arg1);

    @Override  // J8.h
    void encodeStringElement(kotlinx.serialization.descriptors.r arg1, int arg2, String arg3);

    @Override  // J8.h
    void endStructure(kotlinx.serialization.descriptors.r arg1);

    b getJson();

    @Override  // J8.l, J8.h
    f getSerializersModule();

    @Override  // J8.h
    boolean shouldEncodeElementDefault(kotlinx.serialization.descriptors.r arg1, int arg2);
}

