package com.kakao.adfit.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.common.volley.g;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.t;
import com.kakao.adfit.q.e;
import com.kakao.adfit.q.j;
import java.util.Map.Entry;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import org.json.JSONArray;
import org.json.JSONObject;

public final class d {
    static final class a extends j {
        public a(String s, String s1) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(s1, "json");
            super(1, s, s1, new h(), new h());  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
            this.a(false);
            this.a(new com.kakao.adfit.p.a(15000, 0, 1.0f));
        }

        private static final void a(byte[] arr_b) {
            f.d("Action log is reported.");
        }

        @Override  // com.kakao.adfit.common.volley.e
        public g a(com.kakao.adfit.p.d d0) {
            A.checkNotNullParameter(d0, "response");
            com.kakao.adfit.common.volley.a.a a$a0 = e.a(d0);
            g g0 = g.a(d0.b, a$a0);
            A.checkNotNullExpressionValue(g0, "success(response.data, H…seCacheHeaders(response))");
            return g0;
        }

        private static final void c(VolleyError volleyError0) {
            f.b(("Failed to send action log data: " + volleyError0));
        }
    }

    private final Context a;

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
    }

    public static JSONObject a(d d0, b b0, String s, String s1, String s2, String s3, com.kakao.adfit.n.e e0, int v, Object object0) {
        if((v & 2) != 0) {
            s = "android";
        }
        if((v & 4) != 0) {
            s1 = b0.c();
        }
        if((v & 8) != 0) {
            s2 = UUID.randomUUID().toString();
            A.checkNotNullExpressionValue(s2, "randomUUID().toString()");
        }
        if((v & 16) != 0) {
            s3 = b0.a.c(d0.a);
        }
        if((v & 0x20) != 0) {
            if(!A.areEqual(b0.a.c(), Boolean.TRUE) && !A.areEqual(b0.a.b(), Boolean.FALSE)) {
                e0 = com.kakao.adfit.n.d.b(d0.a);
                A.checkNotNullExpressionValue(e0, "getInfo(context)");
                return d0.a(b0, s, s1, s2, s3, e0);
            }
            return d0.a(b0, s, s1, s2, s3, new com.kakao.adfit.n.e("", true));
        }
        return d0.a(b0, s, s1, s2, s3, e0);
    }

    private final void a(JSONObject jSONObject0) {
        com.kakao.adfit.a.g g0 = com.kakao.adfit.a.g.a(this.a);
        String s = jSONObject0.toString();
        A.checkNotNullExpressionValue(s, "body.toString()");
        g0.a(new a("https://kyson.kakao.com/sdk/sal", s));
    }

    public final JSONObject a(b b0, String s, String s1, String s2, String s3, com.kakao.adfit.n.e e0) {
        A.checkNotNullParameter(b0, "log");
        A.checkNotNullParameter(s, "sdkType");
        A.checkNotNullParameter(s1, "sdkVersion");
        A.checkNotNullParameter(s2, "reqId");
        A.checkNotNullParameter(s3, "sdkId");
        A.checkNotNullParameter(e0, "adIdInfo");
        JSONObject jSONObject0 = new JSONObject().put("sdk_type", s).put("sdk_version", s1);
        JSONObject jSONObject1 = new JSONObject();
        jSONObject1.put("reqid", s2);
        String s4 = e0.a();
        if(e0.b()) {
            s4 = null;
        }
        jSONObject1.put("adid", s4);
        jSONObject1.put("sdkid", s3);
        JSONArray jSONArray0 = new JSONArray();
        for(Object object0: b0.a().e().entrySet()) {
            String s5 = (String)((Map.Entry)object0).getKey();
            Map map0 = (Map)((Map.Entry)object0).getValue();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("date", b0.b());
            jSONObject2.put("adUnitId", s5);
            JSONArray jSONArray1 = new JSONArray();
            for(Object object1: map0.entrySet()) {
                String s6 = (String)((Map.Entry)object1).getKey();
                int v = ((Number)((Map.Entry)object1).getValue()).intValue();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("actionId", s6);
                jSONObject3.put("value", v);
                jSONArray1.put(jSONObject3);
            }
            jSONObject2.put("actionList", jSONArray1);
            jSONArray0.put(jSONObject2);
        }
        jSONObject1.put("dataList", jSONArray0);
        JSONObject jSONObject4 = jSONObject0.put("d", jSONObject1);
        A.checkNotNullExpressionValue(jSONObject4, "JSONObject()\n           …        })\n            })");
        return jSONObject4;
    }

    public final void a(b b0) {
        public static final class com.kakao.adfit.m.d.b extends BroadcastReceiver {
            final AtomicInteger a;
            final d b;
            final JSONObject c;

            public com.kakao.adfit.m.d.b(AtomicInteger atomicInteger0, d d0, JSONObject jSONObject0) {
                this.a = atomicInteger0;
                this.b = d0;
                this.c = jSONObject0;
                super();
            }

            public final void a(Context context0) {
                A.checkNotNullParameter(context0, "context");
                if(t.c(context0) && this.a.getAndIncrement() == 0) {
                    this.b.a(this.c);
                    this.b(context0);
                }
            }

            private final void b(Context context0) {
                try {
                    context0.unregisterReceiver(this);
                }
                catch(Exception unused_ex) {
                }
            }

            @Override  // android.content.BroadcastReceiver
            public void onReceive(Context context0, Intent intent0) {
                A.checkNotNullParameter(context0, "context");
                A.checkNotNullParameter(intent0, "intent");
                if(this.a.get() > 0) {
                    this.b(context0);
                    return;
                }
                this.a(context0);
            }
        }

        A.checkNotNullParameter(b0, "log");
        if(!b0.b().a() && !b0.a().isEmpty()) {
            for(Object object0: b0.a().entrySet()) {
                if(((Number)((Map.Entry)object0).getValue()).intValue() < 0) {
                    RuntimeException runtimeException0 = new RuntimeException("Action value overflow.");
                    com.kakao.adfit.f.f.a.a(runtimeException0);
                    return;
                }
                if(false) {
                    break;
                }
            }
            JSONObject jSONObject0 = d.a(this, b0, null, null, null, null, null, 62, null);
            if(t.c(this.a)) {
                this.a(jSONObject0);
                return;
            }
            com.kakao.adfit.m.d.b d$b0 = new com.kakao.adfit.m.d.b(new AtomicInteger(0), this, jSONObject0);
            IntentFilter intentFilter0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            Handler handler0 = new Handler(Looper.getMainLooper());
            this.a.registerReceiver(d$b0, intentFilter0, null, handler0);
            d$b0.a(this.a);
        }
    }
}

