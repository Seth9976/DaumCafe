package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class L implements I2 {
    public final J a;

    public L(J j0) {
        super();
        j1.a(j0, "output");
        this.a = j0;
        j0.a = this;
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public static L forCodedOutput(J j0) {
        L l0 = j0.a;
        return l0 == null ? new L(j0) : l0;
    }

    public int getTotalBytesWritten() {
        return this.a.getTotalBytesWritten();
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeBool(int v, boolean z) {
        this.a.writeBool(v, z);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeBoolList(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof j) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((j)list0).size(); ++v2) {
                    v3 += J.computeBoolSizeNoTag(((j)list0).getBoolean(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((j)list0).size()) {
                    j0.writeBoolNoTag(((j)list0).getBoolean(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((j)list0).size()) {
                j0.writeBool(v, ((j)list0).getBoolean(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeBoolSizeNoTag(((Boolean)list0.get(v4)).booleanValue());
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeBoolNoTag(((Boolean)list0.get(v1)).booleanValue());
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeBool(v, ((Boolean)list0.get(v1)).booleanValue());
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeBytes(int v, ByteString byteString0) {
        this.a.writeBytes(v, byteString0);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeBytesList(int v, List list0) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            ByteString byteString0 = (ByteString)list0.get(v1);
            this.a.writeBytes(v, byteString0);
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeDouble(int v, double f) {
        this.a.writeDouble(v, f);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeDoubleList(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v0)list0).size(); ++v2) {
                    v3 += J.computeDoubleSizeNoTag(((v0)list0).getDouble(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v0)list0).size()) {
                    j0.writeDoubleNoTag(((v0)list0).getDouble(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v0)list0).size()) {
                j0.writeDouble(v, ((v0)list0).getDouble(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeDoubleSizeNoTag(((double)(((Double)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeDoubleNoTag(((double)(((Double)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeDouble(v, ((double)(((Double)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    @Deprecated
    public void writeEndGroup(int v) {
        this.a.writeTag(v, 4);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeEnum(int v, int v1) {
        this.a.writeEnum(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeEnumList(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof Z0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeEnumSizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeEnumNoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeEnum(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeEnumSizeNoTag(((int)(((Integer)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeEnumNoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeEnum(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFixed32(int v, int v1) {
        this.a.writeFixed32(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFixed32List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof Z0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeFixed32SizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeFixed32NoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeFixed32(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeFixed32SizeNoTag(((int)(((Integer)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeFixed32NoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeFixed32(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFixed64(int v, long v1) {
        this.a.writeFixed64(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFixed64List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v1) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v1)list0).size(); ++v2) {
                    v3 += J.computeFixed64SizeNoTag(((v1)list0).getLong(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v1)list0).size()) {
                    j0.writeFixed64NoTag(((v1)list0).getLong(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v1)list0).size()) {
                j0.writeFixed64(v, ((v1)list0).getLong(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeFixed64SizeNoTag(((long)(((Long)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeFixed64NoTag(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeFixed64(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFloat(int v, float f) {
        this.a.writeFloat(v, f);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeFloatList(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof Q0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Q0)list0).size(); ++v2) {
                    v3 += J.computeFloatSizeNoTag(((Q0)list0).getFloat(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Q0)list0).size()) {
                    j0.writeFloatNoTag(((Q0)list0).getFloat(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Q0)list0).size()) {
                j0.writeFloat(v, ((Q0)list0).getFloat(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeFloatSizeNoTag(((float)(((Float)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeFloatNoTag(((float)(((Float)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeFloat(v, ((float)(((Float)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    @Deprecated
    public void writeGroup(int v, Object object0) {
        this.a.writeGroup(v, ((J1)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeGroup(int v, Object object0, f2 f20) {
        this.a.writeTag(v, 3);
        f20.writeTo(((J1)object0), this.a.a);
        this.a.writeTag(v, 4);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    @Deprecated
    public void writeGroupList(int v, List list0) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.writeGroup(v, list0.get(v1));
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeGroupList(int v, List list0, f2 f20) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.writeGroup(v, list0.get(v1), f20);
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeInt32(int v, int v1) {
        this.a.writeInt32(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeInt32List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof Z0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeInt32SizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeInt32NoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeInt32(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeInt32SizeNoTag(((int)(((Integer)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeInt32NoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeInt32(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeInt64(int v, long v1) {
        this.a.writeInt64(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeInt64List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v1) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v1)list0).size(); ++v2) {
                    v3 += J.computeInt64SizeNoTag(((v1)list0).getLong(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v1)list0).size()) {
                    j0.writeInt64NoTag(((v1)list0).getLong(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v1)list0).size()) {
                j0.writeInt64(v, ((v1)list0).getLong(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeInt64SizeNoTag(((long)(((Long)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeInt64NoTag(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeInt64(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeMap(int v, B1 b10, Map map0) {
        J j0 = this.a;
        if(j0.b) {
            int v1 = 0;
        alab1:
            switch(K.a[b10.keyType.ordinal()]) {
                case 1: {
                    Object object4 = map0.get(Boolean.FALSE);
                    if(object4 != null) {
                        j0.writeTag(v, 2);
                        j0.writeUInt32NoTag(C1.a(b10, Boolean.FALSE, object4));
                        C1.c(j0, b10, Boolean.FALSE, object4);
                    }
                    Object object5 = map0.get(Boolean.TRUE);
                    if(object5 != null) {
                        j0.writeTag(v, 2);
                        j0.writeUInt32NoTag(C1.a(b10, Boolean.TRUE, object5));
                        C1.c(j0, b10, Boolean.TRUE, object5);
                        return;
                    }
                    break;
                }
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: {
                    int v2 = map0.size();
                    int[] arr_v = new int[v2];
                    int v3 = 0;
                    for(Object object0: map0.keySet()) {
                        arr_v[v3] = (int)(((Integer)object0));
                        ++v3;
                    }
                    Arrays.sort(arr_v);
                    while(v1 < v2) {
                        int v4 = arr_v[v1];
                        Object object1 = map0.get(v4);
                        j0.writeTag(v, 2);
                        j0.writeUInt32NoTag(C1.a(b10, v4, object1));
                        C1.c(j0, b10, v4, object1);
                        ++v1;
                    }
                    return;
                }
                case 7: 
                case 8: 
                case 9: 
                case 10: 
                case 11: {
                    int v5 = map0.size();
                    long[] arr_v1 = new long[v5];
                    int v6 = 0;
                    for(Object object2: map0.keySet()) {
                        arr_v1[v6] = (long)(((Long)object2));
                        ++v6;
                    }
                    Arrays.sort(arr_v1);
                    while(v1 < v5) {
                        long v7 = arr_v1[v1];
                        Object object3 = map0.get(v7);
                        j0.writeTag(v, 2);
                        j0.writeUInt32NoTag(C1.a(b10, v7, object3));
                        C1.c(j0, b10, v7, object3);
                        ++v1;
                    }
                    return;
                }
                case 12: {
                    int v8 = map0.size();
                    String[] arr_s = new String[v8];
                    int v9 = 0;
                    for(Object object6: map0.keySet()) {
                        arr_s[v9] = (String)object6;
                        ++v9;
                    }
                    Arrays.sort(arr_s);
                    while(true) {
                        if(v1 >= v8) {
                            break alab1;
                        }
                        String s = arr_s[v1];
                        Object object7 = map0.get(s);
                        j0.writeTag(v, 2);
                        j0.writeUInt32NoTag(C1.a(b10, s, object7));
                        C1.c(j0, b10, s, object7);
                        ++v1;
                    }
                }
                default: {
                    throw new IllegalArgumentException("does not support key type: " + b10.keyType);
                }
            }
            return;
        }
        for(Object object8: map0.entrySet()) {
            j0.writeTag(v, 2);
            j0.writeUInt32NoTag(C1.a(b10, ((Map.Entry)object8).getKey(), ((Map.Entry)object8).getValue()));
            C1.c(j0, b10, ((Map.Entry)object8).getKey(), ((Map.Entry)object8).getValue());
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeMessage(int v, Object object0) {
        this.a.writeMessage(v, ((J1)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeMessage(int v, Object object0, f2 f20) {
        this.a.c(v, ((J1)object0), f20);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeMessageList(int v, List list0) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.writeMessage(v, list0.get(v1));
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeMessageList(int v, List list0, f2 f20) {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.writeMessage(v, list0.get(v1), f20);
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public final void writeMessageSetItem(int v, Object object0) {
        J j0 = this.a;
        if(object0 instanceof ByteString) {
            j0.writeRawMessageSetExtension(v, ((ByteString)object0));
            return;
        }
        j0.writeMessageSetExtension(v, ((J1)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSFixed32(int v, int v1) {
        this.a.writeSFixed32(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSFixed32List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof Z0) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeSFixed32SizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeSFixed32NoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeSFixed32(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeSFixed32SizeNoTag(((int)(((Integer)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeSFixed32NoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeSFixed32(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSFixed64(int v, long v1) {
        this.a.writeSFixed64(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSFixed64List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v1) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v1)list0).size(); ++v2) {
                    v3 += J.computeSFixed64SizeNoTag(((v1)list0).getLong(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v1)list0).size()) {
                    j0.writeSFixed64NoTag(((v1)list0).getLong(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v1)list0).size()) {
                j0.writeSFixed64(v, ((v1)list0).getLong(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeSFixed64SizeNoTag(((long)(((Long)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeSFixed64NoTag(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeSFixed64(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSInt32(int v, int v1) {
        this.a.writeSInt32(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSInt32List(int v, List list0, boolean z) {
        if(list0 instanceof Z0) {
            int v1 = 0;
            J j0 = this.a;
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeSInt32SizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeSInt32NoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeSInt32(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        this.writeSInt32ListInternal(v, list0, z);
    }

    public void writeSInt32ListInternal(int v, List list0, boolean z) {
        int v1 = 0;
        J j0 = this.a;
        if(z) {
            j0.writeTag(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += J.computeSInt32SizeNoTag(((int)(((Integer)list0.get(v2)))));
            }
            j0.writeUInt32NoTag(v3);
            while(v1 < list0.size()) {
                j0.writeSInt32NoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeSInt32(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSInt64(int v, long v1) {
        this.a.writeSInt64(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeSInt64List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v1) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v1)list0).size(); ++v2) {
                    v3 += J.computeSInt64SizeNoTag(((v1)list0).getLong(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v1)list0).size()) {
                    j0.writeSInt64NoTag(((v1)list0).getLong(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v1)list0).size()) {
                j0.writeSInt64(v, ((v1)list0).getLong(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeSInt64SizeNoTag(((long)(((Long)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeSInt64NoTag(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeSInt64(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    @Deprecated
    public void writeStartGroup(int v) {
        this.a.writeTag(v, 3);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeString(int v, String s) {
        this.a.writeString(v, s);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeStringList(int v, List list0) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof r1) {
            while(v1 < list0.size()) {
                Object object0 = ((r1)list0).c();
                if(object0 instanceof String) {
                    j0.writeString(v, ((String)object0));
                }
                else {
                    j0.writeBytes(v, ((ByteString)object0));
                }
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeString(v, ((String)list0.get(v1)));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeUInt32(int v, int v1) {
        this.a.writeUInt32(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeUInt32List(int v, List list0, boolean z) {
        if(list0 instanceof Z0) {
            int v1 = 0;
            J j0 = this.a;
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((Z0)list0).size(); ++v2) {
                    v3 += J.computeUInt32SizeNoTag(((Z0)list0).getInt(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((Z0)list0).size()) {
                    j0.writeUInt32NoTag(((Z0)list0).getInt(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((Z0)list0).size()) {
                j0.writeUInt32(v, ((Z0)list0).getInt(v1));
                ++v1;
            }
            return;
        }
        this.writeUInt32ListInternal(v, list0, z);
    }

    public void writeUInt32ListInternal(int v, List list0, boolean z) {
        int v1 = 0;
        J j0 = this.a;
        if(z) {
            j0.writeTag(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += J.computeUInt32SizeNoTag(((int)(((Integer)list0.get(v2)))));
            }
            j0.writeUInt32NoTag(v3);
            while(v1 < list0.size()) {
                j0.writeUInt32NoTag(((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeUInt32(v, ((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeUInt64(int v, long v1) {
        this.a.writeUInt64(v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.I2
    public void writeUInt64List(int v, List list0, boolean z) {
        J j0 = this.a;
        int v1 = 0;
        if(list0 instanceof v1) {
            if(z) {
                j0.writeTag(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < ((v1)list0).size(); ++v2) {
                    v3 += J.computeUInt64SizeNoTag(((v1)list0).getLong(v2));
                }
                j0.writeUInt32NoTag(v3);
                while(v1 < ((v1)list0).size()) {
                    j0.writeUInt64NoTag(((v1)list0).getLong(v1));
                    ++v1;
                }
                return;
            }
            while(v1 < ((v1)list0).size()) {
                j0.writeUInt64(v, ((v1)list0).getLong(v1));
                ++v1;
            }
            return;
        }
        if(z) {
            j0.writeTag(v, 2);
            int v5 = 0;
            for(int v4 = 0; v4 < list0.size(); ++v4) {
                v5 += J.computeUInt64SizeNoTag(((long)(((Long)list0.get(v4)))));
            }
            j0.writeUInt32NoTag(v5);
            while(v1 < list0.size()) {
                j0.writeUInt64NoTag(((long)(((Long)list0.get(v1)))));
                ++v1;
            }
            return;
        }
        while(v1 < list0.size()) {
            j0.writeUInt64(v, ((long)(((Long)list0.get(v1)))));
            ++v1;
        }
    }
}

