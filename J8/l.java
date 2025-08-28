package J8;

import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.modules.f;

public interface l {
    h beginCollection(r arg1, int arg2);

    h beginStructure(r arg1);

    void encodeBoolean(boolean arg1);

    void encodeByte(byte arg1);

    void encodeChar(char arg1);

    void encodeDouble(double arg1);

    void encodeEnum(r arg1, int arg2);

    void encodeFloat(float arg1);

    l encodeInline(r arg1);

    void encodeInt(int arg1);

    void encodeLong(long arg1);

    void encodeNotNullMark();

    void encodeNull();

    void encodeNullableSerializableValue(kotlinx.serialization.h arg1, Object arg2);

    void encodeSerializableValue(kotlinx.serialization.h arg1, Object arg2);

    void encodeShort(short arg1);

    void encodeString(String arg1);

    f getSerializersModule();
}

