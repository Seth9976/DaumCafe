package com.google.gson.internal.sql;

import com.google.gson.internal.bind.b;
import java.sql.Timestamp;
import java.util.Date;

public final class a extends b {
    public final int b;

    public a(int v, Class class0) {
        this.b = v;
        super(class0);
    }

    @Override  // com.google.gson.internal.bind.b
    public final Date a(Date date0) {
        return this.b != 0 ? new Timestamp(date0.getTime()) : new java.sql.Date(date0.getTime());
    }
}

