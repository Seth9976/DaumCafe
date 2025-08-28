package com.kakao.adfit.d;

import com.kakao.adfit.n.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlin.text.T;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class w0 {
    public static final b a(JSONObject jSONObject0) {
        d r0$d2;
        d r0$d1;
        A.checkNotNullParameter(jSONObject0, "<this>");
        JSONObject jSONObject1 = jSONObject0.optJSONObject("backgroundImage");
        d r0$d0 = null;
        if(jSONObject1 == null) {
            r0$d1 = null;
        }
        else {
            A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
            r0$d1 = w0.c(jSONObject1);
        }
        if(r0$d1 == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject0.optJSONObject("textImage");
        if(jSONObject2 == null) {
            r0$d2 = null;
        }
        else {
            A.checkNotNullExpressionValue(jSONObject2, "optJSONObject(key)");
            r0$d2 = w0.c(jSONObject2);
        }
        if(r0$d2 == null) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject0.optJSONObject("objectImage");
        if(jSONObject3 != null) {
            A.checkNotNullExpressionValue(jSONObject3, "optJSONObject(key)");
            r0$d0 = w0.c(jSONObject3);
        }
        return new b(r0$d1, r0$d2, r0$d0);
    }

    public static final c b(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "type");
        if(s != null) {
            switch(s) {
                case "image": {
                    return w0.d(jSONObject0);
                }
                case "multi": {
                    return w0.i(jSONObject0);
                }
                case "video": {
                    return w0.n(jSONObject0);
                }
                default: {
                    return null;
                }
            }
        }
        return null;
    }

    public static final d c(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "url");
        f r0$f0 = null;
        if(s == null) {
            return null;
        }
        int v = jSONObject0.optInt("width");
        int v1 = jSONObject0.optInt("height");
        JSONObject jSONObject1 = jSONObject0.optJSONObject("link");
        if(jSONObject1 != null) {
            A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
            r0$f0 = w0.e(jSONObject1);
        }
        return new d(s, v, v1, r0$f0);
    }

    public static final e d(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        JSONArray jSONArray0 = jSONObject0.optJSONArray("images");
        k r0$k0 = null;
        if(jSONArray0 != null) {
            JSONObject jSONObject1 = jSONArray0.optJSONObject(0);
            if(jSONObject1 != null) {
                d r0$d0 = w0.c(jSONObject1);
                if(r0$d0 != null) {
                    JSONObject jSONObject2 = jSONObject0.optJSONObject("callToAction");
                    if(jSONObject2 != null) {
                        A.checkNotNullExpressionValue(jSONObject2, "optJSONObject(key)");
                        r0$k0 = w0.l(jSONObject2);
                    }
                    return new e(r0$d0, r0$k0, com.kakao.adfit.a.f.a(jSONObject0));
                }
            }
        }
        return null;
    }

    public static final f e(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "url");
        List list0 = null;
        if(s == null) {
            return null;
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("clicktrackers");
        if(jSONArray0 != null) {
            A.checkNotNullExpressionValue(jSONArray0, "optJSONArray(key)");
            ArrayList arrayList0 = new ArrayList(jSONArray0.length());
            int v = jSONArray0.length();
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = jSONArray0.opt(v1);
                if(!(object0 instanceof String)) {
                    object0 = null;
                }
                if(((String)object0) != null) {
                    arrayList0.add(((String)object0));
                }
            }
            list0 = arrayList0;
        }
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        return new f(s, list0);
    }

    public static final g f(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        g r0$g0 = w0.m(jSONObject0);
        if(r0$g0 == null) {
            JSONObject jSONObject1 = jSONObject0.optJSONObject("mainImage");
            if(jSONObject1 != null) {
                A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
                return w0.c(jSONObject1);
            }
            return null;
        }
        return r0$g0;
    }

    public static final h g(JSONObject jSONObject0) {
        d r0$d2;
        ArrayList arrayList0;
        d r0$d1;
        d r0$d0;
        A.checkNotNullParameter(jSONObject0, "<this>");
        l r0$l0 = w0.m(jSONObject0);
        if(r0$l0 != null) {
            l r0$l1 = r0$l0.a() == null ? null : r0$l0;
            if(r0$l1 != null) {
                JSONObject jSONObject1 = jSONObject0.optJSONObject("backgroundImage");
                if(jSONObject1 == null) {
                    r0$d0 = null;
                }
                else {
                    A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
                    r0$d0 = w0.c(jSONObject1);
                }
                if(r0$d0 == null) {
                    return null;
                }
                JSONObject jSONObject2 = jSONObject0.optJSONObject("textImage");
                if(jSONObject2 == null) {
                    r0$d1 = null;
                }
                else {
                    A.checkNotNullExpressionValue(jSONObject2, "optJSONObject(key)");
                    r0$d1 = w0.c(jSONObject2);
                }
                if(r0$d1 == null) {
                    return null;
                }
                JSONArray jSONArray0 = jSONObject0.optJSONArray("objectImages");
                if(jSONArray0 == null) {
                    arrayList0 = null;
                }
                else {
                    A.checkNotNullExpressionValue(jSONArray0, "optJSONArray(key)");
                    arrayList0 = new ArrayList(jSONArray0.length());
                    int v = jSONArray0.length();
                    for(int v1 = 0; v1 < v; ++v1) {
                        JSONObject jSONObject3 = jSONArray0.optJSONObject(v1);
                        if(jSONObject3 == null) {
                            r0$d2 = null;
                        }
                        else {
                            A.checkNotNullExpressionValue(jSONObject3, "optJSONObject(index)");
                            r0$d2 = w0.c(jSONObject3);
                        }
                        if(r0$d2 != null) {
                            arrayList0.add(r0$d2);
                        }
                    }
                }
                if(arrayList0 != null) {
                    ArrayList arrayList1 = arrayList0.isEmpty() ? null : arrayList0;
                    if(arrayList1 != null) {
                        String s = p.e(jSONObject0, "interval");
                        if(s != null) {
                            Long long0 = M.toLongOrNull(s);
                            return long0 == null ? new h(r0$l1, r0$d0, r0$d1, arrayList1, 0L, p.e(jSONObject0, "intervalKey")) : new h(r0$l1, r0$d0, r0$d1, arrayList1, ((long)long0) * 1000L, p.e(jSONObject0, "intervalKey"));
                        }
                        return new h(r0$l1, r0$d0, r0$d1, arrayList1, 0L, p.e(jSONObject0, "intervalKey"));
                    }
                }
            }
        }
        return null;
    }

    public static final a h(JSONObject jSONObject0) {
        d r0$d0;
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "landingUrl");
        k r0$k0 = null;
        if(s != null) {
            String s1 = T.isBlank(s) ? null : s;
            if(s1 != null) {
                JSONObject jSONObject1 = jSONObject0.optJSONObject("image");
                if(jSONObject1 == null) {
                    r0$d0 = null;
                }
                else {
                    A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
                    r0$d0 = w0.c(jSONObject1);
                }
                if(r0$d0 == null) {
                    return null;
                }
                String s2 = p.e(jSONObject0, "title");
                String s3 = p.e(jSONObject0, "price");
                String s4 = p.e(jSONObject0, "discountPrice");
                JSONObject jSONObject2 = jSONObject0.optJSONObject("callToAction");
                if(jSONObject2 != null) {
                    A.checkNotNullExpressionValue(jSONObject2, "optJSONObject(key)");
                    r0$k0 = w0.l(jSONObject2);
                }
                return new a(r0$d0, s2, s3, s4, r0$k0, s1, com.kakao.adfit.a.f.a(jSONObject0));
            }
        }
        return null;
    }

    public static final i i(JSONObject jSONObject0) {
        a r0$i$a0;
        ArrayList arrayList0;
        A.checkNotNullParameter(jSONObject0, "<this>");
        JSONArray jSONArray0 = jSONObject0.optJSONArray("multi");
        if(jSONArray0 == null) {
            arrayList0 = null;
        }
        else {
            A.checkNotNullExpressionValue(jSONArray0, "optJSONArray(key)");
            arrayList0 = new ArrayList(jSONArray0.length());
            int v = jSONArray0.length();
            for(int v1 = 0; v1 < v; ++v1) {
                JSONObject jSONObject1 = jSONArray0.optJSONObject(v1);
                if(jSONObject1 == null) {
                    r0$i$a0 = null;
                }
                else {
                    A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(index)");
                    r0$i$a0 = w0.h(jSONObject1);
                }
                if(r0$i$a0 != null) {
                    arrayList0.add(r0$i$a0);
                }
            }
        }
        if(arrayList0 != null) {
            if(arrayList0.isEmpty()) {
                arrayList0 = null;
            }
            return arrayList0 == null ? null : new i(arrayList0, com.kakao.adfit.a.f.a(jSONObject0));
        }
        return null;
    }

    public static final r0 j(JSONObject jSONObject0) {
        j r0$j0;
        d r0$d1;
        c r0$c0;
        b r0$b0;
        h r0$h0;
        f r0$f2;
        d r0$d0;
        f r0$f1;
        f r0$f0;
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "type");
        if(s != null) {
            if(!A.areEqual(s, "native")) {
                s = null;
            }
            if(s != null) {
                String s1 = p.e(jSONObject0, "landingUrl");
                if(s1 != null) {
                    String s2 = T.isBlank(s1) ? null : s1;
                    if(s2 != null) {
                        String s3 = p.e(jSONObject0, "adInfoUrl");
                        if(s3 != null) {
                            String s4 = T.isBlank(s3) ? null : s3;
                            if(s4 != null) {
                                String s5 = p.e(jSONObject0, "title");
                                JSONObject jSONObject1 = jSONObject0.optJSONObject("titleLink");
                                if(jSONObject1 == null) {
                                    r0$f0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
                                    r0$f0 = w0.e(jSONObject1);
                                }
                                String s6 = p.e(jSONObject0, "body");
                                JSONObject jSONObject2 = jSONObject0.optJSONObject("bodyLink");
                                if(jSONObject2 == null) {
                                    r0$f1 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject2, "optJSONObject(key)");
                                    r0$f1 = w0.e(jSONObject2);
                                }
                                JSONObject jSONObject3 = jSONObject0.optJSONObject("bodyExt");
                                JSONObject jSONObject4 = jSONObject0.optJSONObject("profileIcon");
                                if(jSONObject4 == null) {
                                    r0$d0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject4, "optJSONObject(key)");
                                    r0$d0 = w0.c(jSONObject4);
                                }
                                String s7 = p.e(jSONObject0, "profileName");
                                JSONObject jSONObject5 = jSONObject0.optJSONObject("profileNameLink");
                                if(jSONObject5 == null) {
                                    r0$f2 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject5, "optJSONObject(key)");
                                    r0$f2 = w0.e(jSONObject5);
                                }
                                g r0$g0 = w0.f(jSONObject0);
                                String s8 = p.e(jSONObject0, "callToAction");
                                if(r0$g0 == null && s5 == null && s6 == null && r0$d0 == null && s7 == null && s8 == null) {
                                    return null;
                                }
                                String s9 = p.e(jSONObject0, "dspId");
                                if(s9 == null) {
                                    s9 = "";
                                }
                                JSONObject jSONObject6 = jSONObject0.optJSONObject("motion");
                                if(jSONObject6 == null) {
                                    r0$h0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject6, "optJSONObject(key)");
                                    r0$h0 = w0.g(jSONObject6);
                                }
                                JSONObject jSONObject7 = jSONObject0.optJSONObject("custombiz");
                                if(jSONObject7 == null) {
                                    r0$b0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject7, "optJSONObject(key)");
                                    r0$b0 = w0.a(jSONObject7);
                                }
                                JSONObject jSONObject8 = jSONObject0.optJSONObject("expandable");
                                if(jSONObject8 == null) {
                                    r0$c0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject8, "optJSONObject(key)");
                                    r0$c0 = w0.b(jSONObject8);
                                }
                                JSONObject jSONObject9 = jSONObject0.optJSONObject("adInfoIcon");
                                if(jSONObject9 == null) {
                                    r0$d1 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject9, "optJSONObject(key)");
                                    r0$d1 = w0.c(jSONObject9);
                                }
                                boolean z = true;
                                boolean z1 = jSONObject0.optBoolean("useAdInfoIcon", true);
                                boolean z2 = jSONObject0.optBoolean("useAdInfoUrl", true);
                                JSONObject jSONObject10 = jSONObject0.optJSONObject("mainImageAdInfoPosition");
                                if(jSONObject10 == null) {
                                    r0$j0 = null;
                                }
                                else {
                                    A.checkNotNullExpressionValue(jSONObject10, "optJSONObject(key)");
                                    r0$j0 = w0.k(jSONObject10);
                                }
                                String s10 = p.e(jSONObject0, "altText");
                                String s11 = p.e(jSONObject0, "feedbackUrl");
                                String s12 = p.e(jSONObject0, "ckeywords");
                                if(!T.isBlank(s9) && !A.areEqual(s9, "ADFIT")) {
                                    z = false;
                                }
                                return new r0(s5, r0$f0, s6, r0$f1, jSONObject3, r0$d0, s7, r0$f2, r0$g0, s8, r0$h0, r0$b0, r0$c0, r0$d1, s4, z1, z2, r0$j0, s10, s11, s12, s2, z, s9, p.e(jSONObject0, "displayUrl"), com.kakao.adfit.a.f.a(jSONObject0));
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final j k(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        int v = jSONObject0.optInt("width");
        int v1 = jSONObject0.optInt("height");
        return v > 0 || v1 > 0 ? new j(jSONObject0.optInt("x"), jSONObject0.optInt("y"), v, v1) : null;
    }

    public static final k l(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "text");
        f r0$f0 = null;
        if(s == null) {
            return null;
        }
        JSONObject jSONObject1 = jSONObject0.optJSONObject("link");
        if(jSONObject1 != null) {
            A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
            r0$f0 = w0.e(jSONObject1);
        }
        return new k(s, r0$f0, jSONObject0.optJSONObject("ext"));
    }

    public static final l m(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = p.e(jSONObject0, "vastTag");
        d r0$d0 = null;
        if(s != null) {
            com.kakao.adfit.o.e e0 = new com.kakao.adfit.o.g().b(s);
            if(e0 != null) {
                List list0 = e0.c();
                if(list0 == null || !list0.isEmpty() != 1) {
                    e0 = null;
                }
                if(e0 != null) {
                    JSONObject jSONObject1 = jSONObject0.optJSONObject("videoImage");
                    if(jSONObject1 != null) {
                        A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
                        r0$d0 = w0.c(jSONObject1);
                    }
                    return new l(e0, r0$d0);
                }
            }
        }
        return null;
    }

    public static final m n(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        l r0$l0 = w0.m(jSONObject0);
        k r0$k0 = null;
        if(r0$l0 == null) {
            return null;
        }
        JSONObject jSONObject1 = jSONObject0.optJSONObject("callToAction");
        if(jSONObject1 != null) {
            A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
            r0$k0 = w0.l(jSONObject1);
        }
        return new m(r0$l0, r0$k0, com.kakao.adfit.a.f.a(jSONObject0));
    }
}

