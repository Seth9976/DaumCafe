package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;

public interface a2 {
    public static final int READ_DONE = 0x7FFFFFFF;
    public static final int TAG_UNKNOWN;

    int getFieldNumber();

    int getTag();

    void mergeGroupField(Object arg1, f2 arg2, A0 arg3);

    void mergeMessageField(Object arg1, f2 arg2, A0 arg3);

    boolean readBool();

    void readBoolList(List arg1);

    ByteString readBytes();

    void readBytesList(List arg1);

    double readDouble();

    void readDoubleList(List arg1);

    int readEnum();

    void readEnumList(List arg1);

    int readFixed32();

    void readFixed32List(List arg1);

    long readFixed64();

    void readFixed64List(List arg1);

    float readFloat();

    void readFloatList(List arg1);

    @Deprecated
    Object readGroup(Class arg1, A0 arg2);

    @Deprecated
    Object readGroupBySchemaWithCheck(f2 arg1, A0 arg2);

    @Deprecated
    void readGroupList(List arg1, f2 arg2, A0 arg3);

    @Deprecated
    void readGroupList(List arg1, Class arg2, A0 arg3);

    int readInt32();

    void readInt32List(List arg1);

    long readInt64();

    void readInt64List(List arg1);

    void readMap(Map arg1, B1 arg2, A0 arg3);

    Object readMessage(Class arg1, A0 arg2);

    Object readMessageBySchemaWithCheck(f2 arg1, A0 arg2);

    void readMessageList(List arg1, f2 arg2, A0 arg3);

    void readMessageList(List arg1, Class arg2, A0 arg3);

    int readSFixed32();

    void readSFixed32List(List arg1);

    long readSFixed64();

    void readSFixed64List(List arg1);

    int readSInt32();

    void readSInt32List(List arg1);

    long readSInt64();

    void readSInt64List(List arg1);

    String readString();

    void readStringList(List arg1);

    void readStringListRequireUtf8(List arg1);

    String readStringRequireUtf8();

    int readUInt32();

    void readUInt32List(List arg1);

    long readUInt64();

    void readUInt64List(List arg1);

    boolean shouldDiscardUnknownFields();

    boolean skipField();
}

