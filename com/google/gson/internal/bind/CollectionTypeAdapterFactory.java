package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.internal.F;
import com.google.gson.internal.u;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.lang.reflect.Type;
import java.util.Collection;
import u6.a;
import v6.b;
import v6.c;

public final class CollectionTypeAdapterFactory implements v {
    static final class Adapter extends TypeAdapter {
        public final TypeAdapter a;
        public final F b;

        public Adapter(d d0, Type type0, TypeAdapter typeAdapter0, F f0) {
            super();
            this.a = new TypeAdapterRuntimeTypeWrapper(d0, typeAdapter0, type0);
            this.b = f0;
        }

        @Override  // com.google.gson.TypeAdapter
        public Object read(b b0) {
            return this.read(b0);
        }

        public Collection read(b b0) {
            if(b0.peek() == JsonToken.NULL) {
                b0.nextNull();
                return null;
            }
            Collection collection0 = (Collection)this.b.construct();
            b0.beginArray();
            while(b0.hasNext()) {
                collection0.add(this.a.read(b0));
            }
            b0.endArray();
            return collection0;
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(c c0, Object object0) {
            this.write(c0, ((Collection)object0));
        }

        public void write(c c0, Collection collection0) {
            if(collection0 == null) {
                c0.nullValue();
                return;
            }
            c0.beginArray();
            for(Object object0: collection0) {
                this.a.write(c0, object0);
            }
            c0.endArray();
        }
    }

    public final u b;

    public CollectionTypeAdapterFactory(u u0) {
        super();
        this.b = u0;
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        Type type0 = a0.getType();
        Class class0 = a0.getRawType();
        if(!Collection.class.isAssignableFrom(class0)) {
            return null;
        }
        Type type1 = com.google.gson.internal.b.getCollectionElementType(type0, class0);
        return new Adapter(d0, type1, d0.getAdapter(a.get(type1)), this.b.get(a0));
    }
}

