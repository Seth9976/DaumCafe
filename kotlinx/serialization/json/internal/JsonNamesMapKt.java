package kotlinx.serialization.json.internal;

import U7.a;
import U7.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.json.J;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.w;

public abstract class JsonNamesMapKt {
    public static final r a;
    public static final r b;

    static {
        JsonNamesMapKt.a = new r();
        JsonNamesMapKt.b = new r();
    }

    public static final void a(LinkedHashMap linkedHashMap0, kotlinx.serialization.descriptors.r r0, String s, int v) {
        String s1 = A.areEqual(r0.getKind(), y.INSTANCE) ? "enum value" : "property";
        if(linkedHashMap0.containsKey(s)) {
            throw new JsonException("The suggested name \'" + s + "\' for " + s1 + ' ' + r0.getElementName(v) + " is already one of the names for " + s1 + ' ' + r0.getElementName(((Number)G0.getValue(linkedHashMap0, s)).intValue()) + " in " + r0);
        }
        linkedHashMap0.put(s, v);
    }

    public static final Map access$buildDeserializationNamesMap(kotlinx.serialization.descriptors.r r0, b b0) {
        String s1;
        Map map0 = new LinkedHashMap();
        boolean z = b0.getConfiguration().getDecodeEnumsCaseInsensitive() && A.areEqual(r0.getKind(), y.INSTANCE);
        kotlinx.serialization.json.A a0 = JsonNamesMapKt.namingStrategy(r0, b0);
        int v = r0.getElementsCount();
        for(int v1 = 0; v1 < v; ++v1) {
            Iterable iterable0 = r0.getElementAnnotations(v1);
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                if(object0 instanceof w) {
                    arrayList0.add(object0);
                }
            }
            w w0 = (w)s0.singleOrNull(arrayList0);
            if(w0 != null) {
                String[] arr_s = w0.names();
                if(arr_s != null) {
                    int v2 = arr_s.length;
                    for(int v3 = 0; v3 < v2; ++v3) {
                        String s = arr_s[v3];
                        if(z) {
                            s = s.toLowerCase(Locale.ROOT);
                            A.checkNotNullExpressionValue(s, "toLowerCase(...)");
                        }
                        JsonNamesMapKt.a(((LinkedHashMap)map0), r0, s, v1);
                    }
                }
            }
            if(z) {
                s1 = r0.getElementName(v1).toLowerCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            }
            else {
                s1 = a0 == null ? null : a0.serialNameForJson(r0, v1, r0.getElementName(v1));
            }
            if(s1 != null) {
                JsonNamesMapKt.a(((LinkedHashMap)map0), r0, s1, v1);
            }
        }
        return map0.isEmpty() ? G0.emptyMap() : map0;
    }

    public static final int b(kotlinx.serialization.descriptors.r r0, b b0, String s) {
        Integer integer0 = (Integer)JsonNamesMapKt.deserializationNamesMap(b0, r0).get(s);
        return integer0 == null ? -3 : ((int)integer0);
    }

    public static final Map deserializationNamesMap(b b0, kotlinx.serialization.descriptors.r r0) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(r0, "descriptor");
        s s0 = J.getSchemaCache(b0);
        kotlinx.serialization.json.internal.JsonNamesMapKt.deserializationNamesMap.1 jsonNamesMapKt$deserializationNamesMap$10 = new a(r0, b0) {
            final kotlinx.serialization.descriptors.r $descriptor;
            final b $this_deserializationNamesMap;

            {
                this.$descriptor = r0;
                this.$this_deserializationNamesMap = b0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                return JsonNamesMapKt.access$buildDeserializationNamesMap(this.$descriptor, this.$this_deserializationNamesMap);
            }
        };
        return (Map)s0.getOrPut(r0, JsonNamesMapKt.a, jsonNamesMapKt$deserializationNamesMap$10);
    }

    public static final r getJsonDeserializationNamesKey() {
        return JsonNamesMapKt.a;
    }

    public static final String getJsonElementName(kotlinx.serialization.descriptors.r r0, b b0, int v) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(b0, "json");
        kotlinx.serialization.json.A a0 = JsonNamesMapKt.namingStrategy(r0, b0);
        return a0 == null ? r0.getElementName(v) : JsonNamesMapKt.serializationNamesIndices(r0, b0, a0)[v];
    }

    public static final int getJsonNameIndex(kotlinx.serialization.descriptors.r r0, b b0, String s) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(s, "name");
        if(b0.getConfiguration().getDecodeEnumsCaseInsensitive() && A.areEqual(r0.getKind(), y.INSTANCE)) {
            String s1 = s.toLowerCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            return JsonNamesMapKt.b(r0, b0, s1);
        }
        if(JsonNamesMapKt.namingStrategy(r0, b0) != null) {
            return JsonNamesMapKt.b(r0, b0, s);
        }
        int v = r0.getElementIndex(s);
        if(v != -3) {
            return v;
        }
        return b0.getConfiguration().getUseAlternativeNames() ? JsonNamesMapKt.b(r0, b0, s) : -3;
    }

    public static final int getJsonNameIndexOrThrow(kotlinx.serialization.descriptors.r r0, b b0, String s, String s1) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "suffix");
        int v = JsonNamesMapKt.getJsonNameIndex(r0, b0, s);
        if(v == -3) {
            throw new SerializationException(r0.getSerialName() + " does not contain element with name \'" + s + '\'' + s1);
        }
        return v;
    }

    public static int getJsonNameIndexOrThrow$default(kotlinx.serialization.descriptors.r r0, b b0, String s, String s1, int v, Object object0) {
        if((v & 4) != 0) {
            s1 = "";
        }
        return JsonNamesMapKt.getJsonNameIndexOrThrow(r0, b0, s, s1);
    }

    public static final r getJsonSerializationNamesKey() {
        return JsonNamesMapKt.b;
    }

    public static final kotlinx.serialization.json.A namingStrategy(kotlinx.serialization.descriptors.r r0, b b0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(b0, "json");
        return A.areEqual(r0.getKind(), kotlinx.serialization.descriptors.A.INSTANCE) ? b0.getConfiguration().getNamingStrategy() : null;
    }

    public static final String[] serializationNamesIndices(kotlinx.serialization.descriptors.r r0, b b0, kotlinx.serialization.json.A a0) {
        A.checkNotNullParameter(r0, "<this>");
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(a0, "strategy");
        s s0 = J.getSchemaCache(b0);
        kotlinx.serialization.json.internal.JsonNamesMapKt.serializationNamesIndices.1 jsonNamesMapKt$serializationNamesIndices$10 = new a(r0, a0) {
            final kotlinx.serialization.json.A $strategy;
            final kotlinx.serialization.descriptors.r $this_serializationNamesIndices;

            {
                this.$this_serializationNamesIndices = r0;
                this.$strategy = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String[] invoke() {
                int v = this.$this_serializationNamesIndices.getElementsCount();
                String[] arr_s = new String[v];
                for(int v1 = 0; v1 < v; ++v1) {
                    String s = this.$this_serializationNamesIndices.getElementName(v1);
                    arr_s[v1] = this.$strategy.serialNameForJson(this.$this_serializationNamesIndices, v1, s);
                }
                return arr_s;
            }
        };
        return (String[])s0.getOrPut(r0, JsonNamesMapKt.b, jsonNamesMapKt$serializationNamesIndices$10);
    }

    public static final boolean tryCoerceValue(b b0, kotlinx.serialization.descriptors.r r0, int v, l l0, a a0, a a1) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(l0, "peekNull");
        A.checkNotNullParameter(a0, "peekString");
        A.checkNotNullParameter(a1, "onEnumCoercing");
        if(!r0.isElementOptional(v)) {
            return false;
        }
        kotlinx.serialization.descriptors.r r1 = r0.getElementDescriptor(v);
        if(!r1.isNullable() && ((Boolean)l0.invoke(Boolean.TRUE)).booleanValue()) {
            return true;
        }
        if(!A.areEqual(r1.getKind(), y.INSTANCE) || r1.isNullable() && ((Boolean)l0.invoke(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        String s = (String)a0.invoke();
        if(s == null) {
            return false;
        }
        if(JsonNamesMapKt.getJsonNameIndex(r1, b0, s) == -3) {
            a1.invoke();
            return true;
        }
        return false;
    }

    public static boolean tryCoerceValue$default(b b0, kotlinx.serialization.descriptors.r r0, int v, l l0, a a0, a a1, int v1, Object object0) {
        if((v1 & 16) != 0) {
            a1 = kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1.INSTANCE;
        }
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(l0, "peekNull");
        A.checkNotNullParameter(a0, "peekString");
        A.checkNotNullParameter(a1, "onEnumCoercing");
        if(!r0.isElementOptional(v)) {
            return false;
        }
        kotlinx.serialization.descriptors.r r1 = r0.getElementDescriptor(v);
        if(!r1.isNullable() && ((Boolean)l0.invoke(Boolean.TRUE)).booleanValue()) {
            return true;
        }
        if(!A.areEqual(r1.getKind(), y.INSTANCE) || r1.isNullable() && ((Boolean)l0.invoke(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        String s = (String)a0.invoke();
        if(s == null) {
            return false;
        }
        if(JsonNamesMapKt.getJsonNameIndex(r1, b0, s) == -3) {
            a1.invoke();
            return true;
        }
        return false;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1 extends Lambda implements a {
            public static final kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1 INSTANCE;

            static {
                kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1.INSTANCE = new kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1();
            }

            public kotlinx.serialization.json.internal.JsonNamesMapKt.tryCoerceValue.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }
}

