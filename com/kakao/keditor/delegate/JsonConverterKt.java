package com.kakao.keditor.delegate;

import com.google.gson.d;
import com.google.gson.e;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001A\n\u0010\u0000\u001A\u0006\u0012\u0002\b\u00030\u0001\u001A\u001C\u0010\u0002\u001A\u0004\u0018\u0001H\u0003\"\u0006\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u0005\u001A&\u0010\u0006\u001A\u00020\u0004\"\u0006\b\u0000\u0010\u0003\u0018\u0001*\u0002H\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"jsonConverterClass", "Ljava/lang/Class;", "toJsonObject", "T", "", "(Ljava/lang/String;)Ljava/lang/Object;", "toJsonString", "adapter", "", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class JsonConverterKt {
    public static final Class jsonConverterClass() {
        try {
            A.checkNotNull(h0.class);
            return h0.class;
        }
        catch(Exception unused_ex) {
            A.checkNotNull(d.class);
            return d.class;
        }
    }

    public static final Object toJsonObject(String s) {
        A.checkNotNullParameter(s, "<this>");
        Class class0 = JsonConverterKt.jsonConverterClass();
        boolean z = A.areEqual(class0, h0.class);
        Class class1 = Object.class;
        if(z) {
            h0 h00 = new e0().add(new f7.d()).build();
            A.reifiedOperationMarker(4, "T");
            return h00.adapter(class1).fromJson(s);
        }
        if(!A.areEqual(class0, d.class)) {
            throw new MissingJsonConverterException();
        }
        d d0 = new e().create();
        A.reifiedOperationMarker(4, "T");
        return d0.fromJson(s, class1);
    }

    public static final String toJsonString(Object object0, Object object1) {
        String s;
        Class class0 = JsonConverterKt.jsonConverterClass();
        if(A.areEqual(class0, d.class)) {
            s = new e().create().toJson(object0);
            A.checkNotNull(s);
            return s;
        }
        if(!A.areEqual(class0, h0.class)) {
            throw new MissingJsonConverterException();
        }
        e0 e00 = new e0().add(new f7.d());
        if(object1 != null) {
            e00.add(object1);
        }
        h0 h00 = e00.build();
        A.reifiedOperationMarker(4, "T");
        s = h00.adapter(Object.class).toJson(object0);
        A.checkNotNull(s);
        return s;
    }

    public static String toJsonString$default(Object object0, Object object1, int v, Object object2) {
        String s;
        if((v & 1) != 0) {
            object1 = null;
        }
        Class class0 = JsonConverterKt.jsonConverterClass();
        if(A.areEqual(class0, d.class)) {
            s = new e().create().toJson(object0);
            A.checkNotNull(s);
            return s;
        }
        if(!A.areEqual(class0, h0.class)) {
            throw new MissingJsonConverterException();
        }
        e0 e00 = new e0().add(new f7.d());
        if(object1 != null) {
            e00.add(object1);
        }
        h0 h00 = e00.build();
        A.reifiedOperationMarker(4, "T");
        s = h00.adapter(Object.class).toJson(object0);
        A.checkNotNull(s);
        return s;
    }
}

