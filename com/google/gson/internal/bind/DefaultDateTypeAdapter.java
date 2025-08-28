package com.google.gson.internal.bind;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.G;
import com.google.gson.internal.v;
import com.google.gson.stream.JsonToken;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import s6.a;
import v6.c;

public final class DefaultDateTypeAdapter extends TypeAdapter {
    public final b a;
    public final ArrayList b;

    public DefaultDateTypeAdapter(b b0, int v) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.b = arrayList0;
        Objects.requireNonNull(b0);
        this.a = b0;
        Locale locale0 = Locale.US;
        arrayList0.add(DateFormat.getDateInstance(v, locale0));
        if(!Locale.getDefault().equals(locale0)) {
            arrayList0.add(DateFormat.getDateInstance(v));
        }
        if(v.isJava9OrLater()) {
            arrayList0.add(G.getUSDateFormat(v));
        }
    }

    public DefaultDateTypeAdapter(b b0, int v, int v1) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.b = arrayList0;
        Objects.requireNonNull(b0);
        this.a = b0;
        Locale locale0 = Locale.US;
        arrayList0.add(DateFormat.getDateTimeInstance(v, v1, locale0));
        if(!Locale.getDefault().equals(locale0)) {
            arrayList0.add(DateFormat.getDateTimeInstance(v, v1));
        }
        if(v.isJava9OrLater()) {
            arrayList0.add(G.getUSDateTimeFormat(v, v1));
        }
    }

    public DefaultDateTypeAdapter(b b0, String s) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.b = arrayList0;
        Objects.requireNonNull(b0);
        this.a = b0;
        Locale locale0 = Locale.US;
        arrayList0.add(new SimpleDateFormat(s, locale0));
        if(!Locale.getDefault().equals(locale0)) {
            arrayList0.add(new SimpleDateFormat(s));
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(v6.b b0) {
        return this.read(b0);
    }

    public Date read(v6.b b0) {
        Date date0;
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        ArrayList arrayList0 = this.b;
        __monitor_enter(arrayList0);
        try {
            Iterator iterator0 = this.b.iterator();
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
        return this.a.a(date0);
    label_17:
        __monitor_exit(arrayList0);
        try {
            date0 = a.parse(s, new ParsePosition(0));
            return this.a.a(date0);
        }
        catch(ParseException parseException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as Date; at path ");
            stringBuilder0.append(b0.getPreviousPath());
            throw new JsonSyntaxException(stringBuilder0.toString(), parseException0);
        }
    }

    @Override
    public String toString() {
        DateFormat dateFormat0 = (DateFormat)this.b.get(0);
        return dateFormat0 instanceof SimpleDateFormat ? "DefaultDateTypeAdapter(" + ((SimpleDateFormat)dateFormat0).toPattern() + ')' : "DefaultDateTypeAdapter(" + dateFormat0.getClass().getSimpleName() + ')';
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
        DateFormat dateFormat0 = (DateFormat)this.b.get(0);
        ArrayList arrayList0 = this.b;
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

