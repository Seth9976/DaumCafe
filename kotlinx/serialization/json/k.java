package kotlinx.serialization.json;

import J8.f;
import J8.j;
import kotlinx.serialization.a;
import kotlinx.serialization.descriptors.r;

public interface k extends f, j {
    @Override  // J8.j
    f beginStructure(r arg1);

    @Override  // J8.j
    boolean decodeBoolean();

    @Override  // J8.f
    boolean decodeBooleanElement(r arg1, int arg2);

    @Override  // J8.j
    byte decodeByte();

    @Override  // J8.f
    byte decodeByteElement(r arg1, int arg2);

    @Override  // J8.j
    char decodeChar();

    @Override  // J8.f
    char decodeCharElement(r arg1, int arg2);

    @Override  // J8.f
    int decodeCollectionSize(r arg1);

    @Override  // J8.j
    double decodeDouble();

    @Override  // J8.f
    double decodeDoubleElement(r arg1, int arg2);

    @Override  // J8.f
    int decodeElementIndex(r arg1);

    @Override  // J8.j
    int decodeEnum(r arg1);

    @Override  // J8.j
    float decodeFloat();

    @Override  // J8.f
    float decodeFloatElement(r arg1, int arg2);

    @Override  // J8.j
    j decodeInline(r arg1);

    @Override  // J8.f
    j decodeInlineElement(r arg1, int arg2);

    @Override  // J8.j
    int decodeInt();

    @Override  // J8.f
    int decodeIntElement(r arg1, int arg2);

    m decodeJsonElement();

    @Override  // J8.j
    long decodeLong();

    @Override  // J8.f
    long decodeLongElement(r arg1, int arg2);

    @Override  // J8.j
    boolean decodeNotNullMark();

    @Override  // J8.j
    Void decodeNull();

    @Override  // J8.f
    Object decodeNullableSerializableElement(r arg1, int arg2, a arg3, Object arg4);

    @Override  // J8.j
    Object decodeNullableSerializableValue(a arg1);

    @Override  // J8.f
    boolean decodeSequentially();

    @Override  // J8.f
    Object decodeSerializableElement(r arg1, int arg2, a arg3, Object arg4);

    @Override  // J8.j
    Object decodeSerializableValue(a arg1);

    @Override  // J8.j
    short decodeShort();

    @Override  // J8.f
    short decodeShortElement(r arg1, int arg2);

    @Override  // J8.j
    String decodeString();

    @Override  // J8.f
    String decodeStringElement(r arg1, int arg2);

    @Override  // J8.f
    void endStructure(r arg1);

    b getJson();

    @Override  // J8.j, J8.f
    kotlinx.serialization.modules.f getSerializersModule();
}

