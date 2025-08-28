package com.google.gson.internal.sql;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import u6.a;
import v6.b;
import v6.c;

final class SqlDateTypeAdapter extends TypeAdapter {
    public final SimpleDateFormat a;
    public static final v b;

    static {
        SqlDateTypeAdapter.b = new v() {
            {
                super();
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.getRawType() == Date.class ? new SqlDateTypeAdapter(0) : null;
            }
        };
    }

    private SqlDateTypeAdapter() {
        super();
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }

    public SqlDateTypeAdapter(int v) {
        this();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Date read(b b0) {
        java.util.Date date0;
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        try {
            __monitor_enter(this);
            try {
                date0 = this.a.parse(s);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            return new Date(date0.getTime());
        }
        catch(ParseException parseException0) {
            StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as SQL Date; at path ");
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
        __monitor_enter(this);
        try {
            s = this.a.format(date0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        c0.value(s);
    }
}

