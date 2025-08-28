package J8;

import kotlinx.serialization.a;
import kotlinx.serialization.descriptors.r;

public interface j {
    f beginStructure(r arg1);

    boolean decodeBoolean();

    byte decodeByte();

    char decodeChar();

    double decodeDouble();

    int decodeEnum(r arg1);

    float decodeFloat();

    j decodeInline(r arg1);

    int decodeInt();

    long decodeLong();

    boolean decodeNotNullMark();

    Void decodeNull();

    Object decodeNullableSerializableValue(a arg1);

    Object decodeSerializableValue(a arg1);

    short decodeShort();

    String decodeString();

    kotlinx.serialization.modules.f getSerializersModule();
}

