package com.kakao.adfit.a;

import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.A;
import org.json.JSONArray;
import org.json.JSONObject;

public final class e {
    private final ArrayList a;
    private final ArrayList b;
    private final ArrayList c;
    private final ArrayList d;
    private final ArrayList e;

    public e() {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public e(JSONArray jSONArray0) {
        A.checkNotNullParameter(jSONArray0, "events");
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        int v = jSONArray0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            JSONObject jSONObject0 = jSONArray0.optJSONObject(v1);
            if(jSONObject0 != null) {
                String s = jSONObject0.optString("type");
                if(s != null) {
                    String s1 = jSONObject0.optString("url");
                    if(s1 != null) {
                        switch(z.m(Locale.ENGLISH, "ENGLISH", s, Locale.ENGLISH, "this as java.lang.String).toLowerCase(locale)")) {
                            case "click": {
                                this.d.add(s1);
                                break;
                            }
                            case "expose": {
                                this.c.add(s1);
                                break;
                            }
                            case "hide": {
                                this.e.add(s1);
                                break;
                            }
                            case "rendered": {
                                this.a.add(s1);
                                break;
                            }
                            case "viewable": {
                                this.b.add(s1);
                            }
                        }
                    }
                }
            }
        }
    }

    public final ArrayList a() {
        return this.d;
    }

    public final ArrayList b() {
        return this.c;
    }

    public final ArrayList c() {
        return this.e;
    }

    public final ArrayList d() {
        return this.a;
    }

    public final ArrayList e() {
        return this.b;
    }
}

