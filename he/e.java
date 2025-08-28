package he;

import android.util.Log;
import be.k;
import ee.g;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import kotlin.text.Y;
import okhttp3.t0;

public final class e {
    public static final e INSTANCE;
    public static final CopyOnWriteArraySet a;
    public static final Map b;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.a = new CopyOnWriteArraySet();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        Class class0 = t0.class;
        Package package0 = class0.getPackage();
        String s = package0 == null ? null : package0.getName();
        if(s != null) {
            linkedHashMap0.put(s, "OkHttp");
        }
        String s1 = class0.getName();
        A.checkNotNullExpressionValue(s1, "OkHttpClient::class.java.name");
        linkedHashMap0.put(s1, "okhttp.OkHttpClient");
        String s2 = g.class.getName();
        A.checkNotNullExpressionValue(s2, "Http2::class.java.name");
        linkedHashMap0.put(s2, "okhttp.Http2");
        String s3 = k.class.getName();
        A.checkNotNullExpressionValue(s3, "TaskRunner::class.java.name");
        linkedHashMap0.put(s3, "okhttp.TaskRunner");
        linkedHashMap0.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        e.b = G0.toMap(linkedHashMap0);
    }

    public final void androidLog$okhttp(String s, int v, String s1, Throwable throwable0) {
        A.checkNotNullParameter(s, "loggerName");
        A.checkNotNullParameter(s1, "message");
        String s2 = (String)e.b.get(s);
        if(s2 == null) {
            s2 = Y.take(s, 23);
        }
        if(Log.isLoggable(s2, v)) {
            if(throwable0 != null) {
                s1 = s1 + '\n' + Log.getStackTraceString(throwable0);
            }
            int v1 = s1.length();
            for(int v2 = 0; v2 < v1; v2 = v4 + 1) {
                int v3 = T.indexOf$default(s1, '\n', v2, false, 4, null);
                if(v3 == -1) {
                    v3 = v1;
                }
                while(true) {
                    int v4 = Math.min(v3, v2 + 4000);
                    String s3 = s1.substring(v2, v4);
                    A.checkNotNullExpressionValue(s3, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(v, s2, s3);
                    if(v4 >= v3) {
                        break;
                    }
                    v2 = v4;
                }
            }
        }
    }

    public final void enable() {
        Level level0;
        for(Object object0: e.b.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String s1 = (String)((Map.Entry)object0).getValue();
            Logger logger0 = Logger.getLogger(s);
            if(e.a.add(logger0)) {
                logger0.setUseParentHandlers(false);
                if(Log.isLoggable(s1, 3)) {
                    level0 = Level.FINE;
                }
                else {
                    level0 = Log.isLoggable(s1, 4) ? Level.INFO : Level.WARNING;
                }
                logger0.setLevel(level0);
                logger0.addHandler(f.INSTANCE);
            }
        }
    }
}

