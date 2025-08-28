package com.google.gson.internal.sql;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.v;
import java.sql.Timestamp;
import java.util.Date;
import u6.a;
import v6.b;
import v6.c;

class SqlTimestampTypeAdapter extends TypeAdapter {
    public final TypeAdapter a;
    public static final v b;

    static {
        SqlTimestampTypeAdapter.b = new v() {
            {
                super();
            }

            @Override  // com.google.gson.v
            public TypeAdapter create(d d0, a a0) {
                return a0.getRawType() == Timestamp.class ? new SqlTimestampTypeAdapter(d0.getAdapter(Date.class)) : null;
            }
        };
    }

    public SqlTimestampTypeAdapter(TypeAdapter typeAdapter0) {
        super();
        this.a = typeAdapter0;
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Timestamp read(b b0) {
        Date date0 = (Date)this.a.read(b0);
        return date0 == null ? null : new Timestamp(date0.getTime());
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Timestamp)object0));
    }

    public void write(c c0, Timestamp timestamp0) {
        this.a.write(c0, timestamp0);
    }
}

