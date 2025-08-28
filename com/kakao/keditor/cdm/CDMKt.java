package com.kakao.keditor.cdm;

import com.google.gson.d;
import com.google.gson.e;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\u001A\f\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toJson", "", "Lcom/kakao/keditor/cdm/CDM;", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CDMKt {
    public static final String toJson(CDM cDM0) {
        String s;
        A.checkNotNullParameter(cDM0, "<this>");
        Class class0 = JsonConverterKt.jsonConverterClass();
        if(A.areEqual(class0, d.class)) {
            s = new e().create().toJson(cDM0);
            A.checkNotNull(s);
            return s;
        }
        if(!A.areEqual(class0, h0.class)) {
            throw new MissingJsonConverterException();
        }
        s = new e0().add(new f7.d()).build().adapter(CDM.class).toJson(cDM0);
        A.checkNotNull(s);
        return s;
    }
}

