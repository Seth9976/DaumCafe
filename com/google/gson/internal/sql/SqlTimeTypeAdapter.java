package com.google.gson.internal.sql;

import B.e;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import u6.a;
import v6.b;
import v6.c;

final class SqlTimeTypeAdapter extends TypeAdapter {
    public final SimpleDateFormat a;
    public static final v b;

    static {
        SqlTimeTypeAdapter.b = new v() {
            {
                super();
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.getRawType() == Time.class ? new SqlTimeTypeAdapter(0) : null;
            }
        };
    }

    private SqlTimeTypeAdapter() {
        super();
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }

    public SqlTimeTypeAdapter(int v) {
        this();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Time read(b b0) {
        if(b0.peek() == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        String s = b0.nextString();
        try {
            return new Time(this.a.parse(s).getTime());
        }
        catch(Throwable throwable0) {
            try {
                __monitor_exit(this);
                throw throwable0;
            }
            catch(ParseException parseException0) {
                StringBuilder stringBuilder0 = e.y("Failed parsing \'", s, "\' as SQL Time; at path ");
                stringBuilder0.append(b0.getPreviousPath());
                throw new JsonSyntaxException(stringBuilder0.toString(), parseException0);
            }
        }
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Time)object0));
    }

    public void write(c c0, Time time0) {
        String s;
        if(time0 == null) {
            c0.nullValue();
            return;
        }
        __monitor_enter(this);
        try {
            s = this.a.format(time0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        c0.value(s);
    }
}

