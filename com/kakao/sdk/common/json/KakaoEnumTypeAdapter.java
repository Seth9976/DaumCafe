package com.kakao.sdk.common.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import r6.c;
import v6.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000B\u001A\u00020\n2\b\u0010\b\u001A\u0004\u0018\u00010\u00072\u0006\u0010\t\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u001B\u0010\u000F\u001A\u0004\u0018\u00018\u00002\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/sdk/common/json/KakaoEnumTypeAdapter;", "T", "Lcom/google/gson/TypeAdapter;", "Ljava/lang/Class;", "enumClass", "<init>", "(Ljava/lang/Class;)V", "Lv6/c;", "out", "value", "Lkotlin/L;", "write", "(Lv6/c;Ljava/lang/Object;)V", "Lv6/b;", "in", "read", "(Lv6/b;)Ljava/lang/Object;", "Ljava/lang/Class;", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoEnumTypeAdapter extends TypeAdapter {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[JsonToken.values().length];
            arr_v[JsonToken.NUMBER.ordinal()] = 1;
            arr_v[JsonToken.STRING.ordinal()] = 2;
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private final Class enumClass;

    public KakaoEnumTypeAdapter(Class class0) {
        A.checkNotNullParameter(class0, "enumClass");
        super();
        this.enumClass = class0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        Pair pair0;
        Object object0 = null;
        if((b0 == null ? null : b0.peek()) == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        JsonToken jsonToken0 = b0 == null ? null : b0.peek();
        switch((jsonToken0 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[jsonToken0.ordinal()])) {
            case 1: {
                pair0 = new Pair(b0.nextLong(), null);
                break;
            }
            case 2: {
                pair0 = new Pair(null, b0.nextString());
                break;
            }
            default: {
                pair0 = new Pair(null, null);
            }
        }
        Object[] arr_object = this.enumClass.getEnumConstants();
        if(arr_object != null) {
            int v = 0;
            while(v < arr_object.length) {
                object0 = arr_object[v];
                ++v;
                try {
                    if(object0 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Enum<*>");
                    }
                    String s = ((Enum)object0).name();
                    Field field0 = this.enumClass.getField(s);
                    Class class0 = c.class;
                    if(pair0.getFirst() != null) {
                        c c0 = (c)field0.getAnnotation(class0);
                        if(c0 != null) {
                            Long long0 = (Long)pair0.getFirst();
                            if(long0 != null && ((long)long0) == Long.parseLong(c0.value())) {
                                return object0;
                            }
                        }
                    }
                    else if(pair0.getSecond() != null) {
                        if(A.areEqual(pair0.getSecond(), s)) {
                            return object0;
                        }
                        c c1 = (c)field0.getAnnotation(class0);
                        if(c1 != null && A.areEqual(pair0.getSecond(), c1.value())) {
                            return object0;
                        }
                    }
                    UnknownValue unknownValue0 = (UnknownValue)field0.getAnnotation(UnknownValue.class);
                    continue;
                }
                catch(NoSuchFieldException noSuchFieldException0) {
                }
                throw new IOException(noSuchFieldException0);
            }
        }
        if(object0 == null) {
            throw new IOException("No matching enum field");
        }
        return object0;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(v6.c c0, Object object0) {
        if(object0 == null) {
            if(c0 != null) {
                c0.nullValue();
            }
            return;
        }
        boolean z = this.enumClass.isAnnotationPresent(IntEnum.class);
        Object[] arr_object = this.enumClass.getEnumConstants();
        if(arr_object != null) {
            int v = 0;
            while(v < arr_object.length) {
                Object object1 = arr_object[v];
                ++v;
                try {
                    if(object1 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Enum<*>");
                    }
                    c c1 = (c)this.enumClass.getField(((Enum)object1).name()).getAnnotation(c.class);
                    if(c1 != null && A.areEqual(object1, object0)) {
                        if(z) {
                            if(c0 != null) {
                                c0.value(Integer.parseInt(c1.value()));
                                return;
                            }
                        }
                        else if(c0 != null) {
                            c0.value(c1.value());
                        }
                        return;
                    }
                }
                catch(NoSuchFieldException noSuchFieldException0) {
                    throw new IOException(noSuchFieldException0);
                }
                if(false) {
                    break;
                }
            }
        }
        if(c0 != null) {
            c0.value(object0.toString());
        }
    }
}

