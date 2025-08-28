package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.i;
import com.google.gson.internal.F;
import com.google.gson.internal.O;
import com.google.gson.internal.u;
import com.google.gson.internal.w;
import com.google.gson.m;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.Map;
import u6.a;
import v6.b;
import v6.c;

public final class MapTypeAdapterFactory implements v {
    final class Adapter extends TypeAdapter {
        public final TypeAdapter a;
        public final TypeAdapter b;
        public final F c;
        public final MapTypeAdapterFactory d;

        public Adapter(MapTypeAdapterFactory mapTypeAdapterFactory0, d d0, Type type0, TypeAdapter typeAdapter0, Type type1, TypeAdapter typeAdapter1, F f0) {
            this.d = mapTypeAdapterFactory0;
            super();
            this.a = new TypeAdapterRuntimeTypeWrapper(d0, typeAdapter0, type0);
            this.b = new TypeAdapterRuntimeTypeWrapper(d0, typeAdapter1, type1);
            this.c = f0;
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(b b0) {
            return this.read(b0);
        }

        public Map read(b b0) {
            JsonToken jsonToken0 = b0.peek();
            if(jsonToken0 == JsonToken.NULL) {
                b0.nextNull();
                return null;
            }
            Map map0 = (Map)this.c.construct();
            TypeAdapter typeAdapter0 = this.b;
            TypeAdapter typeAdapter1 = this.a;
            if(jsonToken0 == JsonToken.BEGIN_ARRAY) {
                b0.beginArray();
                while(b0.hasNext()) {
                    b0.beginArray();
                    Object object0 = typeAdapter1.read(b0);
                    if(map0.put(object0, typeAdapter0.read(b0)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + object0);
                    }
                    b0.endArray();
                }
                b0.endArray();
                return map0;
            }
            b0.beginObject();
            while(b0.hasNext()) {
                w.INSTANCE.promoteNameToValue(b0);
                Object object1 = typeAdapter1.read(b0);
                if(map0.put(object1, typeAdapter0.read(b0)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + object1);
                }
                if(false) {
                    break;
                }
            }
            b0.endObject();
            return map0;
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(c c0, Object object0) {
            this.write(c0, ((Map)object0));
        }

        public void write(c c0, Map map0) {
            String s;
            if(map0 == null) {
                c0.nullValue();
                return;
            }
            TypeAdapter typeAdapter0 = this.b;
            if(!this.d.c) {
                c0.beginObject();
                for(Object object0: map0.entrySet()) {
                    c0.name(String.valueOf(((Map.Entry)object0).getKey()));
                    typeAdapter0.write(c0, ((Map.Entry)object0).getValue());
                }
                c0.endObject();
                return;
            }
            ArrayList arrayList0 = new ArrayList(map0.size());
            ArrayList arrayList1 = new ArrayList(map0.size());
            int v = 0;
            int v1 = 0;
            for(Object object1: map0.entrySet()) {
                Object object2 = ((Map.Entry)object1).getKey();
                i i0 = this.a.toJsonTree(object2);
                arrayList0.add(i0);
                arrayList1.add(((Map.Entry)object1).getValue());
                v1 |= (i0.isJsonArray() || i0.isJsonObject() ? 1 : 0);
            }
            if(v1 != 0) {
                c0.beginArray();
                int v2 = arrayList0.size();
                while(v < v2) {
                    c0.beginArray();
                    O.write(((i)arrayList0.get(v)), c0);
                    typeAdapter0.write(c0, arrayList1.get(v));
                    c0.endArray();
                    ++v;
                }
                c0.endArray();
                return;
            }
            c0.beginObject();
            int v3 = arrayList0.size();
            while(v < v3) {
                i i1 = (i)arrayList0.get(v);
                if(i1.isJsonPrimitive()) {
                    m m0 = i1.getAsJsonPrimitive();
                    if(m0.isNumber()) {
                        s = String.valueOf(m0.getAsNumber());
                    }
                    else if(m0.isBoolean()) {
                        s = Boolean.toString(m0.getAsBoolean());
                    }
                    else {
                        if(!m0.isString()) {
                            throw new AssertionError();
                        }
                        s = m0.getAsString();
                    }
                }
                else {
                    if(!i1.isJsonNull()) {
                        throw new AssertionError();
                    }
                    s = "null";
                }
                c0.name(s);
                typeAdapter0.write(c0, arrayList1.get(v));
                ++v;
            }
            c0.endObject();
        }
    }

    public final u b;
    public final boolean c;

    public MapTypeAdapterFactory(u u0, boolean z) {
        super();
        this.b = u0;
        this.c = z;
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        Type type0 = a0.getType();
        Class class0 = a0.getRawType();
        if(!Map.class.isAssignableFrom(class0)) {
            return null;
        }
        Type[] arr_type = com.google.gson.internal.b.getMapKeyAndValueTypes(type0, class0);
        Type type1 = arr_type[0];
        TypeAdapter typeAdapter0 = type1 == Boolean.TYPE || type1 == Boolean.class ? TypeAdapters.BOOLEAN_AS_STRING : d0.getAdapter(a.get(type1));
        TypeAdapter typeAdapter1 = d0.getAdapter(a.get(arr_type[1]));
        F f0 = this.b.get(a0);
        return new Adapter(this, d0, arr_type[0], typeAdapter0, arr_type[1], typeAdapter1, f0);
    }
}

