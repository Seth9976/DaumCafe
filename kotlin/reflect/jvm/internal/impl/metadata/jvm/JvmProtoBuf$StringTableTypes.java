package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;
import n8.a;
import n8.l;
import n8.m;

public final class JvmProtoBuf.StringTableTypes extends GeneratedMessageLite implements m {
    public static final class Record extends GeneratedMessageLite implements l {
        // 部分失败：枚举糖化
        // 枚举按原样呈现，而不是糖化为Java 5枚举。
        public static final class Operation extends Enum implements v {
            private static final Operation[] $VALUES;
            public static final enum Operation DESC_TO_CLASS_ID;
            public static final enum Operation INTERNAL_TO_CLASS_ID;
            public static final enum Operation NONE;
            private static w internalValueMap;
            private final int value;

            static {
                Operation.NONE = new Operation("NONE", 0, 0, 0);
                Operation.INTERNAL_TO_CLASS_ID = new Operation("INTERNAL_TO_CLASS_ID", 1, 1, 1);
                Operation.DESC_TO_CLASS_ID = new Operation("DESC_TO_CLASS_ID", 2, 2, 2);
                Operation.$VALUES = new Operation[]{Operation.NONE, Operation.INTERNAL_TO_CLASS_ID, Operation.DESC_TO_CLASS_ID};
                Operation.internalValueMap = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
            }

            private Operation(String s, int v, int v1, int v2) {
                super(s, v);
                this.value = v2;
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
            public final int getNumber() {
                return this.value;
            }

            public static Operation valueOf(int v) {
                switch(v) {
                    case 0: {
                        return Operation.NONE;
                    }
                    case 1: {
                        return Operation.INTERNAL_TO_CLASS_ID;
                    }
                    case 2: {
                        return Operation.DESC_TO_CLASS_ID;
                    }
                    default: {
                        return null;
                    }
                }
            }

            public static Operation valueOf(String s) {
                return (Operation)Enum.valueOf(Operation.class, s);
            }

            public static Operation[] values() {
                return (Operation[])Operation.$VALUES.clone();
            }
        }

        public static G PARSER;
        private int bitField0_;
        private static final Record defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Operation operation_;
        private int predefinedIndex_;
        private int range_;
        private int replaceCharMemoizedSerializedSize;
        private List replaceChar_;
        private Object string_;
        private int substringIndexMemoizedSerializedSize;
        private List substringIndex_;
        private final g unknownFields;

        static {
            Record.PARSER = new b();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
            Record jvmProtoBuf$StringTableTypes$Record0 = new Record(true);
            Record.defaultInstance = jvmProtoBuf$StringTableTypes$Record0;
            jvmProtoBuf$StringTableTypes$Record0.initFields();
        }

        private Record(h h0, k k0) {
            super();
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.initFields();
            f f0 = g.newOutput();
            i i0 = i.newInstance(f0, 1);
            int v = 0;
            boolean z = false;
            while(!z) {
                try {
                    int v1 = h0.readTag();
                    if(v1 != 0) {
                        switch(v1) {
                            case 8: {
                                this.bitField0_ |= 1;
                                this.range_ = h0.readInt32();
                                continue;
                            }
                            case 16: {
                                this.bitField0_ |= 2;
                                this.predefinedIndex_ = h0.readInt32();
                                continue;
                            }
                            case 24: {
                                int v2 = h0.readEnum();
                                Operation jvmProtoBuf$StringTableTypes$Record$Operation0 = Operation.valueOf(v2);
                                if(jvmProtoBuf$StringTableTypes$Record$Operation0 == null) {
                                    i0.writeRawVarint32(24);
                                    i0.writeRawVarint32(v2);
                                }
                                else {
                                    this.bitField0_ |= 8;
                                    this.operation_ = jvmProtoBuf$StringTableTypes$Record$Operation0;
                                }
                                continue;
                            }
                            case 0x20: {
                                if((v & 16) != 16) {
                                    this.substringIndex_ = new ArrayList();
                                    v |= 16;
                                }
                                this.substringIndex_.add(h0.readInt32());
                                continue;
                            }
                            case 34: {
                                int v3 = h0.pushLimit(h0.readRawVarint32());
                                if((v & 16) != 16 && h0.getBytesUntilLimit() > 0) {
                                    this.substringIndex_ = new ArrayList();
                                    v |= 16;
                                }
                                while(h0.getBytesUntilLimit() > 0) {
                                    this.substringIndex_.add(h0.readInt32());
                                }
                                h0.popLimit(v3);
                                continue;
                            }
                            case 40: {
                                if((v & 0x20) != 0x20) {
                                    this.replaceChar_ = new ArrayList();
                                    v |= 0x20;
                                }
                                this.replaceChar_.add(h0.readInt32());
                                continue;
                            }
                            case 42: {
                                int v4 = h0.pushLimit(h0.readRawVarint32());
                                if((v & 0x20) != 0x20 && h0.getBytesUntilLimit() > 0) {
                                    this.replaceChar_ = new ArrayList();
                                    v |= 0x20;
                                }
                                while(h0.getBytesUntilLimit() > 0) {
                                    this.replaceChar_.add(h0.readInt32());
                                }
                                h0.popLimit(v4);
                                continue;
                            }
                            case 50: {
                                g g0 = h0.readBytes();
                                this.bitField0_ |= 4;
                                this.string_ = g0;
                                continue;
                            }
                            default: {
                                if(this.parseUnknownField(h0, i0, k0, v1)) {
                                    continue;
                                }
                            }
                        }
                    }
                    try {
                        try {
                            z = true;
                            continue;
                        }
                        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                        }
                        catch(IOException iOException0) {
                            throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                        }
                        throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                    }
                    catch(Throwable throwable0) {
                    }
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(IOException iOException0) {
                    throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                }
                if((v & 16) == 16) {
                    this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                }
                if((v & 0x20) == 0x20) {
                    this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
                }
                try {
                    i0.flush();
                    goto label_89;
                }
                catch(IOException unused_ex) {
                    goto label_89;
                }
                catch(Throwable throwable1) {
                }
                this.unknownFields = f0.toByteString();
                throw throwable1;
            label_89:
                this.unknownFields = f0.toByteString();
                this.makeExtensionsImmutable();
                throw throwable0;
            }
            if((v & 16) == 16) {
                this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
            }
            if((v & 0x20) == 0x20) {
                this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
            }
            try {
                i0.flush();
                goto label_101;
            }
            catch(IOException unused_ex) {
                goto label_101;
            }
            catch(Throwable throwable2) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable2;
        label_101:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
        }

        public Record(h h0, k k0, a a0) {
            this(h0, k0);
        }

        private Record(p p0) {
            super(p0);
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = p0.getUnknownFields();
        }

        public Record(p p0, a a0) {
            this(p0);
        }

        private Record(boolean z) {
            super();
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = g.EMPTY;
        }

        public static Record getDefaultInstance() {
            return Record.defaultInstance;
        }

        public Record getDefaultInstanceForType() {
            return Record.defaultInstance;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.l
        public E getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public Operation getOperation() {
            return this.operation_;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public G getParserForType() {
            return Record.PARSER;
        }

        public int getPredefinedIndex() {
            return this.predefinedIndex_;
        }

        public int getRange() {
            return this.range_;
        }

        public int getReplaceCharCount() {
            return this.replaceChar_.size();
        }

        public List getReplaceCharList() {
            return this.replaceChar_;
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public int getSerializedSize() {
            int v1 = this.memoizedSerializedSize;
            if(v1 != -1) {
                return v1;
            }
            int v2 = (this.bitField0_ & 1) == 1 ? i.computeInt32Size(1, this.range_) : 0;
            if((this.bitField0_ & 2) == 2) {
                v2 += i.computeInt32Size(2, this.predefinedIndex_);
            }
            if((this.bitField0_ & 8) == 8) {
                v2 += i.computeEnumSize(3, this.operation_.getNumber());
            }
            int v4 = 0;
            for(int v3 = 0; v3 < this.substringIndex_.size(); ++v3) {
                v4 += i.computeInt32SizeNoTag(((int)(((Integer)this.substringIndex_.get(v3)))));
            }
            int v5 = this.getSubstringIndexList().isEmpty() ? v2 + v4 : v2 + v4 + 1 + i.computeInt32SizeNoTag(v4);
            this.substringIndexMemoizedSerializedSize = v4;
            int v6 = 0;
            for(int v = 0; v < this.replaceChar_.size(); ++v) {
                v6 += i.computeInt32SizeNoTag(((int)(((Integer)this.replaceChar_.get(v)))));
            }
            int v7 = this.getReplaceCharList().isEmpty() ? v5 + v6 : v5 + v6 + 1 + i.computeInt32SizeNoTag(v6);
            this.replaceCharMemoizedSerializedSize = v6;
            if((this.bitField0_ & 4) == 4) {
                v7 += i.computeBytesSize(6, this.getStringBytes());
            }
            int v8 = this.unknownFields.size() + v7;
            this.memoizedSerializedSize = v8;
            return v8;
        }

        public String getString() {
            Object object0 = this.string_;
            if(object0 instanceof String) {
                return (String)object0;
            }
            String s = ((g)object0).toStringUtf8();
            if(((g)object0).isValidUtf8()) {
                this.string_ = s;
            }
            return s;
        }

        public g getStringBytes() {
            Object object0 = this.string_;
            if(object0 instanceof String) {
                g g0 = g.copyFromUtf8(((String)object0));
                this.string_ = g0;
                return g0;
            }
            return (g)object0;
        }

        public int getSubstringIndexCount() {
            return this.substringIndex_.size();
        }

        public List getSubstringIndexList() {
            return this.substringIndex_;
        }

        public boolean hasOperation() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasPredefinedIndex() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasRange() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasString() {
            return (this.bitField0_ & 4) == 4;
        }

        private void initFields() {
            this.range_ = 1;
            this.predefinedIndex_ = 0;
            this.string_ = "";
            this.operation_ = Operation.NONE;
            this.substringIndex_ = Collections.emptyList();
            this.replaceChar_ = Collections.emptyList();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.l
        public final boolean isInitialized() {
            int v = this.memoizedIsInitialized;
            if(v == 1) {
                return true;
            }
            if(v == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        public static c newBuilder() {
            return new c();
        }

        public static c newBuilder(Record jvmProtoBuf$StringTableTypes$Record0) {
            return Record.newBuilder().mergeFrom(jvmProtoBuf$StringTableTypes$Record0);
        }

        public c newBuilderForType() {
            return Record.newBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D newBuilderForType() {
            return this.newBuilderForType();
        }

        public c toBuilder() {
            return Record.newBuilder(this);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public D toBuilder() {
            return this.toBuilder();
        }

        @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void writeTo(i i0) {
            this.getSerializedSize();
            if((this.bitField0_ & 1) == 1) {
                i0.writeInt32(1, this.range_);
            }
            if((this.bitField0_ & 2) == 2) {
                i0.writeInt32(2, this.predefinedIndex_);
            }
            if((this.bitField0_ & 8) == 8) {
                i0.writeEnum(3, this.operation_.getNumber());
            }
            if(this.getSubstringIndexList().size() > 0) {
                i0.writeRawVarint32(34);
                i0.writeRawVarint32(this.substringIndexMemoizedSerializedSize);
            }
            for(int v1 = 0; v1 < this.substringIndex_.size(); ++v1) {
                i0.writeInt32NoTag(((int)(((Integer)this.substringIndex_.get(v1)))));
            }
            if(this.getReplaceCharList().size() > 0) {
                i0.writeRawVarint32(42);
                i0.writeRawVarint32(this.replaceCharMemoizedSerializedSize);
            }
            for(int v = 0; v < this.replaceChar_.size(); ++v) {
                i0.writeInt32NoTag(((int)(((Integer)this.replaceChar_.get(v)))));
            }
            if((this.bitField0_ & 4) == 4) {
                i0.writeBytes(6, this.getStringBytes());
            }
            i0.writeRawBytes(this.unknownFields);
        }
    }

    public static G PARSER;
    private static final JvmProtoBuf.StringTableTypes defaultInstance;
    private int localNameMemoizedSerializedSize;
    private List localName_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List record_;
    private final g unknownFields;

    static {
        JvmProtoBuf.StringTableTypes.PARSER = new n8.k();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/protobuf/d;-><init>()V
        JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0 = new JvmProtoBuf.StringTableTypes(true);
        JvmProtoBuf.StringTableTypes.defaultInstance = jvmProtoBuf$StringTableTypes0;
        jvmProtoBuf$StringTableTypes0.initFields();
    }

    private JvmProtoBuf.StringTableTypes(h h0, k k0) {
        super();
        int v2;
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.initFields();
        f f0 = g.newOutput();
        i i0 = i.newInstance(f0, 1);
        int v = 0;
        boolean z = false;
        while(!z) {
            try {
                try {
                    int v1 = h0.readTag();
                alab1:
                    switch(v1) {
                        case 0: {
                        label_13:
                            z = true;
                            continue;
                        }
                        case 10: {
                            if((v & 1) != 1) {
                                this.record_ = new ArrayList();
                                v |= 1;
                            }
                            this.record_.add(h0.readMessage(Record.PARSER, k0));
                            continue;
                        }
                        case 40: {
                            if((v & 2) != 2) {
                                this.localName_ = new ArrayList();
                                v |= 2;
                            }
                            this.localName_.add(h0.readInt32());
                            continue;
                        }
                        case 42: {
                            v2 = h0.pushLimit(h0.readRawVarint32());
                            if((v & 2) != 2 && h0.getBytesUntilLimit() > 0) {
                                this.localName_ = new ArrayList();
                                v |= 2;
                            }
                            while(true) {
                                if(h0.getBytesUntilLimit() <= 0) {
                                    break alab1;
                                }
                                this.localName_.add(h0.readInt32());
                            }
                        }
                        default: {
                            if(!this.parseUnknownField(h0, i0, k0, v1)) {
                                goto label_13;
                            }
                            continue;
                        }
                    }
                    h0.popLimit(v2);
                    continue;
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                }
                catch(IOException iOException0) {
                    throw new InvalidProtocolBufferException(iOException0.getMessage()).setUnfinishedMessage(this);
                }
                throw invalidProtocolBufferException0.setUnfinishedMessage(this);
            }
            catch(Throwable throwable0) {
            }
            if((v & 1) == 1) {
                this.record_ = Collections.unmodifiableList(this.record_);
            }
            if((v & 2) == 2) {
                this.localName_ = Collections.unmodifiableList(this.localName_);
            }
            try {
                i0.flush();
                goto label_50;
            }
            catch(IOException unused_ex) {
                goto label_50;
            }
            catch(Throwable throwable1) {
            }
            this.unknownFields = f0.toByteString();
            throw throwable1;
        label_50:
            this.unknownFields = f0.toByteString();
            this.makeExtensionsImmutable();
            throw throwable0;
        }
        if((v & 1) == 1) {
            this.record_ = Collections.unmodifiableList(this.record_);
        }
        if((v & 2) == 2) {
            this.localName_ = Collections.unmodifiableList(this.localName_);
        }
        try {
            i0.flush();
            goto label_62;
        }
        catch(IOException unused_ex) {
            goto label_62;
        }
        catch(Throwable throwable2) {
        }
        this.unknownFields = f0.toByteString();
        throw throwable2;
    label_62:
        this.unknownFields = f0.toByteString();
        this.makeExtensionsImmutable();
    }

    public JvmProtoBuf.StringTableTypes(h h0, k k0, a a0) {
        this(h0, k0);
    }

    private JvmProtoBuf.StringTableTypes(p p0) {
        super(p0);
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = p0.getUnknownFields();
    }

    public JvmProtoBuf.StringTableTypes(p p0, a a0) {
        this(p0);
    }

    private JvmProtoBuf.StringTableTypes(boolean z) {
        super();
        this.localNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g.EMPTY;
    }

    public static JvmProtoBuf.StringTableTypes getDefaultInstance() {
        return JvmProtoBuf.StringTableTypes.defaultInstance;
    }

    public JvmProtoBuf.StringTableTypes getDefaultInstanceForType() {
        return JvmProtoBuf.StringTableTypes.defaultInstance;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.m
    public E getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public List getLocalNameList() {
        return this.localName_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public G getParserForType() {
        return JvmProtoBuf.StringTableTypes.PARSER;
    }

    public List getRecordList() {
        return this.record_;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public int getSerializedSize() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v3 = 0;
        for(int v2 = 0; v2 < this.record_.size(); ++v2) {
            v3 += i.computeMessageSize(1, ((E)this.record_.get(v2)));
        }
        int v4 = 0;
        for(int v1 = 0; v1 < this.localName_.size(); ++v1) {
            v4 += i.computeInt32SizeNoTag(((int)(((Integer)this.localName_.get(v1)))));
        }
        this.localNameMemoizedSerializedSize = v4;
        int v5 = this.unknownFields.size() + (this.getLocalNameList().isEmpty() ? v3 + v4 : v3 + v4 + 1 + i.computeInt32SizeNoTag(v4));
        this.memoizedSerializedSize = v5;
        return v5;
    }

    private void initFields() {
        this.record_ = Collections.emptyList();
        this.localName_ = Collections.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, n8.m
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.jvm.a newBuilder() {
        return new kotlin.reflect.jvm.internal.impl.metadata.jvm.a();
    }

    public static kotlin.reflect.jvm.internal.impl.metadata.jvm.a newBuilder(JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0) {
        return JvmProtoBuf.StringTableTypes.newBuilder().mergeFrom(jvmProtoBuf$StringTableTypes0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.jvm.a newBuilderForType() {
        return JvmProtoBuf.StringTableTypes.newBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D newBuilderForType() {
        return this.newBuilderForType();
    }

    public static JvmProtoBuf.StringTableTypes parseDelimitedFrom(InputStream inputStream0, k k0) {
        return (JvmProtoBuf.StringTableTypes)((kotlin.reflect.jvm.internal.impl.protobuf.d)JvmProtoBuf.StringTableTypes.PARSER).parseDelimitedFrom(inputStream0, k0);
    }

    public kotlin.reflect.jvm.internal.impl.metadata.jvm.a toBuilder() {
        return JvmProtoBuf.StringTableTypes.newBuilder(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public D toBuilder() {
        return this.toBuilder();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public void writeTo(i i0) {
        this.getSerializedSize();
        for(int v1 = 0; v1 < this.record_.size(); ++v1) {
            i0.writeMessage(1, ((E)this.record_.get(v1)));
        }
        if(this.getLocalNameList().size() > 0) {
            i0.writeRawVarint32(42);
            i0.writeRawVarint32(this.localNameMemoizedSerializedSize);
        }
        for(int v = 0; v < this.localName_.size(); ++v) {
            i0.writeInt32NoTag(((int)(((Integer)this.localName_.get(v)))));
        }
        i0.writeRawBytes(this.unknownFields);
    }
}

