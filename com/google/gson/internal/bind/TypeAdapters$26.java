package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.util.Calendar;
import java.util.GregorianCalendar;
import v6.b;
import v6.c;

class TypeAdapters.26 extends TypeAdapter {
    public TypeAdapters.26() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Calendar read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        b0.beginObject();
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        while(b0.peek() != JsonToken.END_OBJECT) {
            String s = b0.nextName();
            int v6 = b0.nextInt();
            if("year".equals(s)) {
                v = v6;
            }
            else if("month".equals(s)) {
                v1 = v6;
            }
            else if("dayOfMonth".equals(s)) {
                v2 = v6;
            }
            else if("hourOfDay".equals(s)) {
                v3 = v6;
            }
            else if("minute".equals(s)) {
                v4 = v6;
            }
            else if("second".equals(s)) {
                v5 = v6;
            }
        }
        b0.endObject();
        return new GregorianCalendar(v, v1, v2, v3, v4, v5);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Calendar)object0));
    }

    public void write(c c0, Calendar calendar0) {
        if(calendar0 == null) {
            c0.nullValue();
            return;
        }
        c0.beginObject();
        c0.name("year");
        c0.value(((long)calendar0.get(1)));
        c0.name("month");
        c0.value(((long)calendar0.get(2)));
        c0.name("dayOfMonth");
        c0.value(((long)calendar0.get(5)));
        c0.name("hourOfDay");
        c0.value(((long)calendar0.get(11)));
        c0.name("minute");
        c0.value(((long)calendar0.get(12)));
        c0.name("second");
        c0.value(((long)calendar0.get(13)));
        c0.endObject();
    }
}

