package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.internal.G;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import u6.a;
import v6.b;
import v6.c;

public final class DateTypeAdapter extends TypeAdapter {
    public static final v FACTORY;
    public final ArrayList a;

    static {
        DateTypeAdapter.FACTORY = new v() {
            {
                super();
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.getRawType() == Date.class ? new DateTypeAdapter() : null;
            }
        };
    }

    public DateTypeAdapter() {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.a = arrayList0;
        Locale locale0 = Locale.US;
        arrayList0.add(DateFormat.getDateTimeInstance(2, 2, locale0));
        if(!Locale.getDefault().equals(locale0)) {
            arrayList0.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if(com.google.gson.internal.v.isJava9OrLater()) {
            arrayList0.add(G.getUSDateTimeFormat(2, 2));
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Date read(b b0) {
        Date date0;
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        ArrayList arrayList0 = this.a;
        __monitor_enter(arrayList0);
        try {
            Iterator iterator0 = this.a.iterator();
        label_7:
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                DateFormat dateFormat0 = (DateFormat)object0;
                try {
                    date0 = dateFormat0.parse(s);
                    goto label_15;
                }
                catch(ParseException unused_ex) {
                    goto label_7;
                }
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
    label_15:
        __monitor_exit(arrayList0);
        return date0;
    label_17:
        __monitor_exit(arrayList0);
        try {
            return s6.a.parse(s, new ParsePosition(0));
        }
        catch(ParseException parseException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as Date; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), parseException0);
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Date)object0));
    }

    public void write(c c0, Date date0) {
        String s;
        if(date0 == null) {
            c0.nullValue();
            return;
        }
        DateFormat dateFormat0 = (DateFormat)this.a.get(0);
        ArrayList arrayList0 = this.a;
        __monitor_enter(arrayList0);
        try {
            s = dateFormat0.format(date0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
        c0.value(s);
    }
}

