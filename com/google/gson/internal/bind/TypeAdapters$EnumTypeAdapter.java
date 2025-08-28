package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.HashMap;
import r6.c;
import v6.b;

final class TypeAdapters.EnumTypeAdapter extends TypeAdapter {
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;

    public TypeAdapters.EnumTypeAdapter(Class class0) {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        try {
            Field[] arr_field = (Field[])AccessController.doPrivileged(new m(class0));
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                Enum enum0 = (Enum)field0.get(null);
                String s = enum0.name();
                String s1 = enum0.toString();
                c c0 = (c)field0.getAnnotation(c.class);
                if(c0 != null) {
                    s = c0.value();
                    String[] arr_s = c0.alternate();
                    for(int v1 = 0; v1 < arr_s.length; ++v1) {
                        this.a.put(arr_s[v1], enum0);
                    }
                }
                this.a.put(s, enum0);
                this.b.put(s1, enum0);
                this.c.put(enum0, s);
            }
            return;
        }
        catch(IllegalAccessException illegalAccessException0) {
        }
        throw new AssertionError(illegalAccessException0);
    }

    public Enum read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        Enum enum0 = (Enum)this.a.get(s);
        return enum0 == null ? ((Enum)this.b.get(s)) : enum0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public void write(v6.c c0, Enum enum0) {
        c0.value((enum0 == null ? null : ((String)this.c.get(enum0))));
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(v6.c c0, Object object0) {
        this.write(c0, ((Enum)object0));
    }
}

