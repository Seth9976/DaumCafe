package a6;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import jeb.synthetic.TWR;
import n6.i;
import org.json.JSONArray;
import org.json.JSONObject;

public final class b implements Callable {
    public final int b;
    public final c c;

    public b(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override
    public final Object call() {
        Object object0;
        if(this.b != 0) {
            c c0 = this.c;
            __monitor_enter(c0);
            try {
                ((h)c0.a.get()).h(System.currentTimeMillis(), ((n6.b)(((i)c0.c.get()))).getUserAgent());
            }
            catch(Throwable throwable0) {
                __monitor_exit(c0);
                throw throwable0;
            }
            __monitor_exit(c0);
            return null;
        }
        c c1 = this.c;
        __monitor_enter(c1);
        try {
            h h0 = (h)c1.a.get();
            ArrayList arrayList0 = h0.c();
            h0.b();
            JSONArray jSONArray0 = new JSONArray();
            for(int v = 0; v < arrayList0.size(); ++v) {
                a6.i i0 = (a6.i)arrayList0.get(v);
                JSONObject jSONObject0 = new JSONObject();
                jSONObject0.put("agent", i0.getUserAgent());
                jSONObject0.put("dates", new JSONArray(i0.getUsedDates()));
                jSONArray0.put(jSONObject0);
            }
            JSONObject jSONObject1 = new JSONObject();
            jSONObject1.put("heartbeats", jSONArray0);
            jSONObject1.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream0 = new Base64OutputStream(byteArrayOutputStream0, 11);
            try {
                GZIPOutputStream gZIPOutputStream0 = new GZIPOutputStream(base64OutputStream0);
                try {
                    gZIPOutputStream0.write(jSONObject1.toString().getBytes("UTF-8"));
                }
                catch(Throwable throwable3) {
                    TWR.safeClose$NT(gZIPOutputStream0, throwable3);
                    throw throwable3;
                }
                gZIPOutputStream0.close();
            }
            catch(Throwable throwable2) {
                TWR.safeClose$NT(base64OutputStream0, throwable2);
                throw throwable2;
            }
            base64OutputStream0.close();
            object0 = byteArrayOutputStream0.toString("UTF-8");
        }
        catch(Throwable throwable1) {
            __monitor_exit(c1);
            throw throwable1;
        }
        __monitor_exit(c1);
        return object0;
    }
}

