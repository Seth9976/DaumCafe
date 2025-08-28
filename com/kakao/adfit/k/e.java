package com.kakao.adfit.k;

import com.kakao.adfit.f.h;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.io.Writer;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import org.json.JSONException;
import org.json.JSONObject;

public final class e implements d {
    public e() {
        super();
    }

    @Override  // com.kakao.adfit.k.d
    public h a(Reader reader0) {
        JSONObject jSONObject0;
        A.checkNotNullParameter(reader0, "reader");
        String s = (reader0 instanceof BufferedReader ? ((BufferedReader)reader0) : new BufferedReader(reader0, 0x2000)).readLine();
        if(s != null && !T.isBlank(s)) {
            try {
                A.checkNotNullExpressionValue(s, "line");
                jSONObject0 = new JSONObject(s);
            }
            catch(JSONException unused_ex) {
                return null;
            }
            return h.s.a(jSONObject0);
        }
        return null;
    }

    @Override  // com.kakao.adfit.k.d
    public void a(h h0, Writer writer0) {
        A.checkNotNullParameter(h0, "event");
        A.checkNotNullParameter(writer0, "writer");
        String s = h0.p().toString();
        A.checkNotNullExpressionValue(s, "event.toJsonObject().toString()");
        BufferedWriter bufferedWriter0 = writer0 instanceof BufferedWriter ? ((BufferedWriter)writer0) : new BufferedWriter(writer0, 0x2000);
        bufferedWriter0.write(s);
        bufferedWriter0.flush();
    }
}

