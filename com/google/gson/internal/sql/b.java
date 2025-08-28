package com.google.gson.internal.sql;

import com.google.gson.v;
import java.sql.Date;
import java.sql.Timestamp;

public abstract class b {
    public static final com.google.gson.internal.bind.b DATE_DATE_TYPE;
    public static final v DATE_FACTORY;
    public static final boolean SUPPORTS_SQL_TYPES;
    public static final com.google.gson.internal.bind.b TIMESTAMP_DATE_TYPE;
    public static final v TIMESTAMP_FACTORY;
    public static final v TIME_FACTORY;

    static {
        boolean z = false;
        try {
            Class.forName("java.sql.Date");
            z = true;
        }
        catch(ClassNotFoundException unused_ex) {
        }
        b.SUPPORTS_SQL_TYPES = z;
        if(z) {
            b.DATE_DATE_TYPE = new a(0, Date.class);
            b.TIMESTAMP_DATE_TYPE = new a(1, Timestamp.class);
            b.DATE_FACTORY = SqlDateTypeAdapter.b;
            b.TIME_FACTORY = SqlTimeTypeAdapter.b;
            b.TIMESTAMP_FACTORY = SqlTimestampTypeAdapter.b;
            return;
        }
        b.DATE_DATE_TYPE = null;
        b.TIMESTAMP_DATE_TYPE = null;
        b.DATE_FACTORY = null;
        b.TIME_FACTORY = null;
        b.TIMESTAMP_FACTORY = null;
    }
}

