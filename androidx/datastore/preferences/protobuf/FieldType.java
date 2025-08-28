package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FieldType extends Enum {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    static final class Collection extends Enum {
        private static final Collection[] $VALUES;
        public static final enum Collection MAP;
        public static final enum Collection PACKED_VECTOR;
        public static final enum Collection SCALAR;
        public static final enum Collection VECTOR;
        private final boolean isList;

        static {
            Collection.SCALAR = new Collection("SCALAR", 0, false);
            Collection.VECTOR = new Collection("VECTOR", 1, true);
            Collection.PACKED_VECTOR = new Collection("PACKED_VECTOR", 2, true);
            Collection.MAP = new Collection("MAP", 3, false);
            Collection.$VALUES = new Collection[]{Collection.SCALAR, Collection.VECTOR, Collection.PACKED_VECTOR, Collection.MAP};
        }

        private Collection(String s, int v, boolean z) {
            super(s, v);
            this.isList = z;
        }

        public boolean isList() {
            return this.isList;
        }

        public static Collection valueOf(String s) {
            return (Collection)Enum.valueOf(Collection.class, s);
        }

        public static Collection[] values() {
            return (Collection[])Collection.$VALUES.clone();
        }
    }

    private static final FieldType[] $VALUES;
    public static final enum FieldType BOOL;
    public static final enum FieldType BOOL_LIST;
    public static final enum FieldType BOOL_LIST_PACKED;
    public static final enum FieldType BYTES;
    public static final enum FieldType BYTES_LIST;
    public static final enum FieldType DOUBLE;
    public static final enum FieldType DOUBLE_LIST;
    public static final enum FieldType DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final enum FieldType ENUM;
    public static final enum FieldType ENUM_LIST;
    public static final enum FieldType ENUM_LIST_PACKED;
    public static final enum FieldType FIXED32;
    public static final enum FieldType FIXED32_LIST;
    public static final enum FieldType FIXED32_LIST_PACKED;
    public static final enum FieldType FIXED64;
    public static final enum FieldType FIXED64_LIST;
    public static final enum FieldType FIXED64_LIST_PACKED;
    public static final enum FieldType FLOAT;
    public static final enum FieldType FLOAT_LIST;
    public static final enum FieldType FLOAT_LIST_PACKED;
    public static final enum FieldType GROUP;
    public static final enum FieldType GROUP_LIST;
    public static final enum FieldType INT32;
    public static final enum FieldType INT32_LIST;
    public static final enum FieldType INT32_LIST_PACKED;
    public static final enum FieldType INT64;
    public static final enum FieldType INT64_LIST;
    public static final enum FieldType INT64_LIST_PACKED;
    public static final enum FieldType MAP;
    public static final enum FieldType MESSAGE;
    public static final enum FieldType MESSAGE_LIST;
    public static final enum FieldType SFIXED32;
    public static final enum FieldType SFIXED32_LIST;
    public static final enum FieldType SFIXED32_LIST_PACKED;
    public static final enum FieldType SFIXED64;
    public static final enum FieldType SFIXED64_LIST;
    public static final enum FieldType SFIXED64_LIST_PACKED;
    public static final enum FieldType SINT32;
    public static final enum FieldType SINT32_LIST;
    public static final enum FieldType SINT32_LIST_PACKED;
    public static final enum FieldType SINT64;
    public static final enum FieldType SINT64_LIST;
    public static final enum FieldType SINT64_LIST_PACKED;
    public static final enum FieldType STRING;
    public static final enum FieldType STRING_LIST;
    public static final enum FieldType UINT32;
    public static final enum FieldType UINT32_LIST;
    public static final enum FieldType UINT32_LIST_PACKED;
    public static final enum FieldType UINT64;
    public static final enum FieldType UINT64_LIST;
    public static final enum FieldType UINT64_LIST_PACKED;
    private static final FieldType[] VALUES;
    private final Collection collection;
    private final Class elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    static {
        FieldType.DOUBLE = new FieldType("DOUBLE", 0, 0, Collection.SCALAR, JavaType.DOUBLE);
        FieldType.FLOAT = new FieldType("FLOAT", 1, 1, Collection.SCALAR, JavaType.FLOAT);
        FieldType.INT64 = new FieldType("INT64", 2, 2, Collection.SCALAR, JavaType.LONG);
        FieldType.UINT64 = new FieldType("UINT64", 3, 3, Collection.SCALAR, JavaType.LONG);
        FieldType.INT32 = new FieldType("INT32", 4, 4, Collection.SCALAR, JavaType.INT);
        FieldType.FIXED64 = new FieldType("FIXED64", 5, 5, Collection.SCALAR, JavaType.LONG);
        FieldType.FIXED32 = new FieldType("FIXED32", 6, 6, Collection.SCALAR, JavaType.INT);
        FieldType.BOOL = new FieldType("BOOL", 7, 7, Collection.SCALAR, JavaType.BOOLEAN);
        FieldType.STRING = new FieldType("STRING", 8, 8, Collection.SCALAR, JavaType.STRING);
        FieldType.MESSAGE = new FieldType("MESSAGE", 9, 9, Collection.SCALAR, JavaType.MESSAGE);
        FieldType.BYTES = new FieldType("BYTES", 10, 10, Collection.SCALAR, JavaType.BYTE_STRING);
        FieldType.UINT32 = new FieldType("UINT32", 11, 11, Collection.SCALAR, JavaType.INT);
        FieldType.ENUM = new FieldType("ENUM", 12, 12, Collection.SCALAR, JavaType.ENUM);
        FieldType.SFIXED32 = new FieldType("SFIXED32", 13, 13, Collection.SCALAR, JavaType.INT);
        FieldType.SFIXED64 = new FieldType("SFIXED64", 14, 14, Collection.SCALAR, JavaType.LONG);
        FieldType.SINT32 = new FieldType("SINT32", 15, 15, Collection.SCALAR, JavaType.INT);
        FieldType.SINT64 = new FieldType("SINT64", 16, 16, Collection.SCALAR, JavaType.LONG);
        FieldType.GROUP = new FieldType("GROUP", 17, 17, Collection.SCALAR, JavaType.MESSAGE);
        FieldType.DOUBLE_LIST = new FieldType("DOUBLE_LIST", 18, 18, Collection.VECTOR, JavaType.DOUBLE);
        FieldType.FLOAT_LIST = new FieldType("FLOAT_LIST", 19, 19, Collection.VECTOR, JavaType.FLOAT);
        FieldType.INT64_LIST = new FieldType("INT64_LIST", 20, 20, Collection.VECTOR, JavaType.LONG);
        FieldType.UINT64_LIST = new FieldType("UINT64_LIST", 21, 21, Collection.VECTOR, JavaType.LONG);
        FieldType.INT32_LIST = new FieldType("INT32_LIST", 22, 22, Collection.VECTOR, JavaType.INT);
        FieldType.FIXED64_LIST = new FieldType("FIXED64_LIST", 23, 23, Collection.VECTOR, JavaType.LONG);
        FieldType.FIXED32_LIST = new FieldType("FIXED32_LIST", 24, 24, Collection.VECTOR, JavaType.INT);
        FieldType.BOOL_LIST = new FieldType("BOOL_LIST", 25, 25, Collection.VECTOR, JavaType.BOOLEAN);
        FieldType.STRING_LIST = new FieldType("STRING_LIST", 26, 26, Collection.VECTOR, JavaType.STRING);
        FieldType.MESSAGE_LIST = new FieldType("MESSAGE_LIST", 27, 27, Collection.VECTOR, JavaType.MESSAGE);
        FieldType.BYTES_LIST = new FieldType("BYTES_LIST", 28, 28, Collection.VECTOR, JavaType.BYTE_STRING);
        FieldType.UINT32_LIST = new FieldType("UINT32_LIST", 29, 29, Collection.VECTOR, JavaType.INT);
        FieldType.ENUM_LIST = new FieldType("ENUM_LIST", 30, 30, Collection.VECTOR, JavaType.ENUM);
        FieldType.SFIXED32_LIST = new FieldType("SFIXED32_LIST", 0x1F, 0x1F, Collection.VECTOR, JavaType.INT);
        FieldType.SFIXED64_LIST = new FieldType("SFIXED64_LIST", 0x20, 0x20, Collection.VECTOR, JavaType.LONG);
        FieldType.SINT32_LIST = new FieldType("SINT32_LIST", 33, 33, Collection.VECTOR, JavaType.INT);
        FieldType.SINT64_LIST = new FieldType("SINT64_LIST", 34, 34, Collection.VECTOR, JavaType.LONG);
        FieldType.DOUBLE_LIST_PACKED = new FieldType("DOUBLE_LIST_PACKED", 35, 35, Collection.PACKED_VECTOR, JavaType.DOUBLE);
        FieldType.FLOAT_LIST_PACKED = new FieldType("FLOAT_LIST_PACKED", 36, 36, Collection.PACKED_VECTOR, JavaType.FLOAT);
        FieldType.INT64_LIST_PACKED = new FieldType("INT64_LIST_PACKED", 37, 37, Collection.PACKED_VECTOR, JavaType.LONG);
        FieldType.UINT64_LIST_PACKED = new FieldType("UINT64_LIST_PACKED", 38, 38, Collection.PACKED_VECTOR, JavaType.LONG);
        FieldType.INT32_LIST_PACKED = new FieldType("INT32_LIST_PACKED", 39, 39, Collection.PACKED_VECTOR, JavaType.INT);
        FieldType.FIXED64_LIST_PACKED = new FieldType("FIXED64_LIST_PACKED", 40, 40, Collection.PACKED_VECTOR, JavaType.LONG);
        FieldType.FIXED32_LIST_PACKED = new FieldType("FIXED32_LIST_PACKED", 41, 41, Collection.PACKED_VECTOR, JavaType.INT);
        FieldType.BOOL_LIST_PACKED = new FieldType("BOOL_LIST_PACKED", 42, 42, Collection.PACKED_VECTOR, JavaType.BOOLEAN);
        FieldType.UINT32_LIST_PACKED = new FieldType("UINT32_LIST_PACKED", 43, 43, Collection.PACKED_VECTOR, JavaType.INT);
        FieldType.ENUM_LIST_PACKED = new FieldType("ENUM_LIST_PACKED", 44, 44, Collection.PACKED_VECTOR, JavaType.ENUM);
        FieldType.SFIXED32_LIST_PACKED = new FieldType("SFIXED32_LIST_PACKED", 45, 45, Collection.PACKED_VECTOR, JavaType.INT);
        FieldType.SFIXED64_LIST_PACKED = new FieldType("SFIXED64_LIST_PACKED", 46, 46, Collection.PACKED_VECTOR, JavaType.LONG);
        FieldType.SINT32_LIST_PACKED = new FieldType("SINT32_LIST_PACKED", 0x2F, 0x2F, Collection.PACKED_VECTOR, JavaType.INT);
        FieldType.SINT64_LIST_PACKED = new FieldType("SINT64_LIST_PACKED", 0x30, 0x30, Collection.PACKED_VECTOR, JavaType.LONG);
        FieldType.GROUP_LIST = new FieldType("GROUP_LIST", 49, 49, Collection.VECTOR, JavaType.MESSAGE);
        FieldType.MAP = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.VOID);
        FieldType.$VALUES = new FieldType[]{FieldType.DOUBLE, FieldType.FLOAT, FieldType.INT64, FieldType.UINT64, FieldType.INT32, FieldType.FIXED64, FieldType.FIXED32, FieldType.BOOL, FieldType.STRING, FieldType.MESSAGE, FieldType.BYTES, FieldType.UINT32, FieldType.ENUM, FieldType.SFIXED32, FieldType.SFIXED64, FieldType.SINT32, FieldType.SINT64, FieldType.GROUP, FieldType.DOUBLE_LIST, FieldType.FLOAT_LIST, FieldType.INT64_LIST, FieldType.UINT64_LIST, FieldType.INT32_LIST, FieldType.FIXED64_LIST, FieldType.FIXED32_LIST, FieldType.BOOL_LIST, FieldType.STRING_LIST, FieldType.MESSAGE_LIST, FieldType.BYTES_LIST, FieldType.UINT32_LIST, FieldType.ENUM_LIST, FieldType.SFIXED32_LIST, FieldType.SFIXED64_LIST, FieldType.SINT32_LIST, FieldType.SINT64_LIST, FieldType.DOUBLE_LIST_PACKED, FieldType.FLOAT_LIST_PACKED, FieldType.INT64_LIST_PACKED, FieldType.UINT64_LIST_PACKED, FieldType.INT32_LIST_PACKED, FieldType.FIXED64_LIST_PACKED, FieldType.FIXED32_LIST_PACKED, FieldType.BOOL_LIST_PACKED, FieldType.UINT32_LIST_PACKED, FieldType.ENUM_LIST_PACKED, FieldType.SFIXED32_LIST_PACKED, FieldType.SFIXED64_LIST_PACKED, FieldType.SINT32_LIST_PACKED, FieldType.SINT64_LIST_PACKED, FieldType.GROUP_LIST, FieldType.MAP};
        FieldType.EMPTY_TYPES = new Type[0];
        FieldType[] arr_fieldType = (FieldType[])FieldType.$VALUES.clone();
        FieldType.VALUES = new FieldType[arr_fieldType.length];
        for(int v = 0; v < arr_fieldType.length; ++v) {
            FieldType fieldType0 = arr_fieldType[v];
            FieldType.VALUES[fieldType0.id] = fieldType0;
        }
    }

    private FieldType(String s, int v, int v1, Collection fieldType$Collection0, JavaType javaType0) {
        super(s, v);
        this.id = v1;
        this.collection = fieldType$Collection0;
        this.javaType = javaType0;
        boolean z = true;
        switch(P0.a[fieldType$Collection0.ordinal()]) {
            case 1: {
                this.elementType = javaType0.getBoxedType();
                break;
            }
            case 2: {
                this.elementType = javaType0.getBoxedType();
                break;
            }
            default: {
                this.elementType = null;
            }
        }
        if(fieldType$Collection0 == Collection.SCALAR) {
            int v2 = P0.b[javaType0.ordinal()];
            if(v2 == 1 || v2 == 2 || v2 == 3) {
                z = false;
            }
        }
        else {
            z = false;
        }
        this.primitiveScalar = z;
    }

    public static FieldType forId(int v) {
        if(v >= 0) {
            return v >= FieldType.VALUES.length ? null : FieldType.VALUES[v];
        }
        return null;
    }

    private static Type getGenericSuperList(Class class0) {
        Class class1;
        Type[] arr_type = class0.getGenericInterfaces();
        for(int v = 0; true; ++v) {
            class1 = List.class;
            if(v >= arr_type.length) {
                break;
            }
            Type type0 = arr_type[v];
            if(type0 instanceof ParameterizedType && class1.isAssignableFrom(((Class)((ParameterizedType)type0).getRawType()))) {
                return type0;
            }
        }
        Type type1 = class0.getGenericSuperclass();
        return !(type1 instanceof ParameterizedType) || !class1.isAssignableFrom(((Class)((ParameterizedType)type1).getRawType())) ? null : type1;
    }

    public JavaType getJavaType() {
        return this.javaType;
    }

    private static Type getListParameter(Class class0, Type[] arr_type) {
    alab2:
        while(true) {
            Class class1 = List.class;
            int v = 0;
            if(class0 == class1) {
                break;
            }
            Type type0 = FieldType.getGenericSuperList(class0);
            if(type0 instanceof ParameterizedType) {
                Type[] arr_type1 = ((ParameterizedType)type0).getActualTypeArguments();
            alab1:
                for(int v1 = 0; v1 < arr_type1.length; ++v1) {
                    Type type1 = arr_type1[v1];
                    if(type1 instanceof TypeVariable) {
                        TypeVariable[] arr_typeVariable = class0.getTypeParameters();
                        if(arr_type.length != arr_typeVariable.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        int v2 = 0;
                        while(v2 < arr_typeVariable.length) {
                            if(type1 == arr_typeVariable[v2]) {
                                arr_type1[v1] = arr_type[v2];
                                continue alab1;
                            }
                            ++v2;
                        }
                        throw new RuntimeException("Unable to find replacement for " + type1);
                    }
                }
                class0 = (Class)((ParameterizedType)type0).getRawType();
                arr_type = arr_type1;
            }
            else {
                arr_type = FieldType.EMPTY_TYPES;
                Class[] arr_class = class0.getInterfaces();
                while(v < arr_class.length) {
                    Class class2 = arr_class[v];
                    if(class1.isAssignableFrom(class2)) {
                        class0 = class2;
                        continue alab2;
                    }
                    ++v;
                }
                class0 = class0.getSuperclass();
            }
        }
        if(arr_type.length != 1) {
            throw new RuntimeException("Unable to identify parameter type for List<T>");
        }
        return arr_type[0];
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == Collection.MAP;
    }

    public boolean isPacked() {
        return Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == Collection.SCALAR;
    }

    public boolean isValidForField(Field field0) {
        if(Collection.VECTOR.equals(this.collection)) {
            return this.isValidForList(field0);
        }
        Class class0 = field0.getType();
        return this.javaType.getType().isAssignableFrom(class0);
    }

    private boolean isValidForList(Field field0) {
        Class class0 = field0.getType();
        if(!this.javaType.getType().isAssignableFrom(class0)) {
            return false;
        }
        Type type0 = FieldType.getListParameter(class0, (field0.getGenericType() instanceof ParameterizedType ? ((ParameterizedType)field0.getGenericType()).getActualTypeArguments() : FieldType.EMPTY_TYPES));
        return type0 instanceof Class ? this.elementType.isAssignableFrom(((Class)type0)) : true;
    }

    public static FieldType valueOf(String s) {
        return (FieldType)Enum.valueOf(FieldType.class, s);
    }

    public static FieldType[] values() [...] // Inlined contents
}

