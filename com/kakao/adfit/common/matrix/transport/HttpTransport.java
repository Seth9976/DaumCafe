package com.kakao.adfit.common.matrix.transport;

import U7.l;
import com.kakao.adfit.common.matrix.MatrixItemType;
import com.kakao.adfit.f.b;
import com.kakao.adfit.f.h;
import com.kakao.adfit.j.e;
import com.kakao.adfit.j.j;
import com.kakao.adfit.k.c;
import com.kakao.adfit.k.d;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.s;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.L;
import kotlin.text.N;
import kotlin.text.T;

public final class HttpTransport implements e {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @s
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000E\n\u0002\b\u0011\b\u0083\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/adfit/common/matrix/transport/HttpTransport$DataCategory;", "", "", "a", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "category", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "All", "Default", "Error", "Session", "Attachment", "Transaction", "Security", "Unknown", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    static final class DataCategory extends Enum {
        public static final class a {
            private a() {
                super();
            }

            public a(kotlin.jvm.internal.s s0) {
                this();
            }

            public final DataCategory a(String s) {
                A.checkNotNullParameter(s, "category");
                try {
                    return DataCategory.valueOf(N.capitalize(s));
                }
                catch(IllegalArgumentException unused_ex) {
                    f.e(("Unknown category: " + s));
                    return DataCategory.Unknown;
                }
            }
        }

        public static final enum DataCategory All;
        public static final enum DataCategory Attachment;
        public static final a Companion;
        public static final enum DataCategory Default;
        public static final enum DataCategory Error;
        public static final enum DataCategory Security;
        public static final enum DataCategory Session;
        public static final enum DataCategory Transaction;
        public static final enum DataCategory Unknown;
        private final String a;
        private static final DataCategory[] b;

        static {
            DataCategory.All = new DataCategory("All", 0, "__all__");
            DataCategory.Default = new DataCategory("Default", 1, "default");
            DataCategory.Error = new DataCategory("Error", 2, "error");
            DataCategory.Session = new DataCategory("Session", 3, "session");
            DataCategory.Attachment = new DataCategory("Attachment", 4, "attachment");
            DataCategory.Transaction = new DataCategory("Transaction", 5, "transaction");
            DataCategory.Security = new DataCategory("Security", 6, "security");
            DataCategory.Unknown = new DataCategory("Unknown", 7, "unknown");
            DataCategory.b = new DataCategory[]{DataCategory.All, DataCategory.Default, DataCategory.Error, DataCategory.Session, DataCategory.Attachment, DataCategory.Transaction, DataCategory.Security, DataCategory.Unknown};
            DataCategory.Companion = new a(null);
        }

        private DataCategory(String s, int v, String s1) {
            super(s, v);
            this.a = s1;
        }

        private static final DataCategory[] a() [...] // Inlined contents

        public final String getCategory() {
            return this.a;
        }

        public static DataCategory valueOf(String s) {
            return (DataCategory)Enum.valueOf(DataCategory.class, s);
        }

        public static DataCategory[] values() {
            return (DataCategory[])DataCategory.b.clone();
        }
    }

    public static final class com.kakao.adfit.common.matrix.transport.HttpTransport.a {
        private com.kakao.adfit.common.matrix.transport.HttpTransport.a() {
            super();
        }

        public com.kakao.adfit.common.matrix.transport.HttpTransport.a(kotlin.jvm.internal.s s0) {
            this();
        }

        public static final String a(com.kakao.adfit.common.matrix.transport.HttpTransport.a httpTransport$a0, b b0) {
            return httpTransport$a0.a(b0);
        }

        private final String a(b b0) {
            StringBuilder stringBuilder0 = new StringBuilder("Sentry sentry_version=7,sentry_client=com.kakao.adfit.ads/3.15.3,sentry_key=");
            stringBuilder0.append(b0.a());
            String s = b0.b();
            if(s != null && s.length() > 0) {
                stringBuilder0.append(",sentry_secret=");
                stringBuilder0.append(b0.b());
            }
            String s1 = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            return s1;
        }

        public static final URL b(com.kakao.adfit.common.matrix.transport.HttpTransport.a httpTransport$a0, b b0) {
            return httpTransport$a0.b(b0);
        }

        private final URL b(b b0) {
            try {
                URI uRI0 = b0.c();
                URL uRL0 = uRI0.resolve(uRI0.getPath() + "/store/").toURL();
                A.checkNotNullExpressionValue(uRL0, "uri.let { it.resolve(it.…th + \"/store/\").toURL() }");
                return uRL0;
            }
            catch(URISyntaxException uRISyntaxException0) {
                throw new IllegalArgumentException("Failed to compose the Sentry\'s server URL.", uRISyntaxException0);
            }
            catch(MalformedURLException malformedURLException0) {
                throw new IllegalArgumentException("Failed to compose the Sentry\'s server URL.", malformedURLException0);
            }
        }
    }

    public abstract class com.kakao.adfit.common.matrix.transport.HttpTransport.b {
        public static final int[] a;

        static {
            int[] arr_v = new int[MatrixItemType.values().length];
            try {
                arr_v[MatrixItemType.Event.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[MatrixItemType.Session.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[MatrixItemType.Attachment.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[MatrixItemType.Transaction.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.kakao.adfit.common.matrix.transport.HttpTransport.b.a = arr_v;
        }
    }

    private final d a;
    private final c b;
    private final Proxy c;
    private final int d;
    private final int e;
    private final URL f;
    private final String g;
    private final Map h;
    public static final com.kakao.adfit.common.matrix.transport.HttpTransport.a i;

    static {
        HttpTransport.i = new com.kakao.adfit.common.matrix.transport.HttpTransport.a(null);
    }

    public HttpTransport(b b0, d d0, c c0, Proxy proxy0, int v, int v1) {
        A.checkNotNullParameter(b0, "dsn");
        A.checkNotNullParameter(d0, "serializer");
        A.checkNotNullParameter(c0, "currentDateProvider");
        super();
        this.a = d0;
        this.b = c0;
        this.c = proxy0;
        this.d = v;
        this.e = v1;
        this.f = com.kakao.adfit.common.matrix.transport.HttpTransport.a.b(HttpTransport.i, b0);
        this.g = com.kakao.adfit.common.matrix.transport.HttpTransport.a.a(HttpTransport.i, b0);
        this.h = new ConcurrentHashMap();
    }

    public HttpTransport(b b0, d d0, c c0, Proxy proxy0, int v, int v1, int v2, kotlin.jvm.internal.s s0) {
        if((v2 & 8) != 0) {
            proxy0 = null;
        }
        this(b0, d0, c0, proxy0, ((v2 & 16) == 0 ? v : 5000), ((v2 & 0x20) == 0 ? v1 : 5000));
    }

    private final long a(String s) {
        if(s != null) {
            Double double0 = L.toDoubleOrNull(s);
            return double0 == null ? 60000L : ((long)(((double)double0) * 1000.0));
        }
        return 60000L;
    }

    private final j a(HttpURLConnection httpURLConnection0, String s) {
        j j2;
        j j1;
        j j0;
        int v;
        try {
            v = httpURLConnection0.getResponseCode();
            this.a(httpURLConnection0, v);
            if(!this.a(v)) {
                f.b(("Request failed, API returned " + v));
                j0 = j.c.a(v);
                goto label_5;
            }
            j1 = j.c.b(v);
            goto label_16;
        }
        catch(IOException unused_ex) {
            goto label_9;
        }
        catch(Throwable throwable0) {
            this.a(httpURLConnection0);
            throw throwable0;
        }
    label_5:
        this.a(httpURLConnection0);
        return j0;
        try {
            try {
                j1 = j.c.b(v);
                goto label_16;
            }
            catch(IOException unused_ex) {
            }
        label_9:
            f.b("Error reading and logging the response stream");
            j2 = com.kakao.adfit.j.j.a.a(j.c, 0, 1, null);
        }
        catch(Throwable throwable0) {
            this.a(httpURLConnection0);
            throw throwable0;
        }
        this.a(httpURLConnection0);
        return j2;
    label_16:
        this.a(httpURLConnection0);
        return j1;
    }

    private final Object a(HttpURLConnection httpURLConnection0, l l0) {
        Object object0;
        OutputStream outputStream0 = httpURLConnection0.getOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream0 = new GZIPOutputStream(outputStream0);
            try {
                BufferedWriter bufferedWriter0 = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream0, kotlin.text.e.UTF_8), 0x2000);
                try {
                    object0 = l0.invoke(bufferedWriter0);
                }
                catch(Throwable throwable2) {
                    kotlin.io.c.closeFinally(bufferedWriter0, throwable2);
                    throw throwable2;
                }
                kotlin.io.c.closeFinally(bufferedWriter0, null);
            }
            catch(Throwable throwable1) {
                kotlin.io.c.closeFinally(gZIPOutputStream0, throwable1);
                throw throwable1;
            }
            kotlin.io.c.closeFinally(gZIPOutputStream0, null);
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(outputStream0, throwable0);
            throw throwable0;
        }
        kotlin.io.c.closeFinally(outputStream0, null);
        return object0;
    }

    private final HttpURLConnection a() {
        HttpURLConnection httpURLConnection0 = this.a(this.c);
        httpURLConnection0.setRequestMethod("POST");
        httpURLConnection0.setDoOutput(true);
        httpURLConnection0.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection0.setRequestProperty("Content-Type", "application/json");
        httpURLConnection0.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection0.setRequestProperty("Accept", "application/json");
        httpURLConnection0.setRequestProperty("X-Sentry-Auth", this.g);
        httpURLConnection0.setRequestProperty("Connection", "close");
        httpURLConnection0.setConnectTimeout(this.d);
        httpURLConnection0.setReadTimeout(this.e);
        httpURLConnection0.connect();
        return httpURLConnection0;
    }

    private final void a(DataCategory httpTransport$DataCategory0, Date date0) {
        Date date1 = (Date)this.h.get(httpTransport$DataCategory0);
        if(date1 == null || date0.after(date1)) {
            this.h.put(httpTransport$DataCategory0, date0);
        }
    }

    private final void a(String s, String s1, int v) {
        if(s != null) {
            for(Object object0: T.split$default(s, new String[]{","}, false, 0, 6, null)) {
                List list0 = T.split$default(N.replace$default(((String)object0), " ", "", false, 4, null), new String[]{":"}, false, 0, 6, null);
                if(!list0.isEmpty()) {
                    long v1 = this.a(((String)list0.get(0)));
                    if(list0.size() > 1) {
                        Date date0 = new Date(this.b.a() + v1);
                        String s2 = (String)list0.get(1);
                        if(s2.length() == 0) {
                            this.a(DataCategory.All, date0);
                        }
                        else {
                            for(Object object1: T.split$default(s2, new String[]{";"}, false, 0, 6, null)) {
                                DataCategory httpTransport$DataCategory0 = DataCategory.Companion.a(((String)object1));
                                if(DataCategory.Unknown != httpTransport$DataCategory0) {
                                    this.a(httpTransport$DataCategory0, date0);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        if(v == 429) {
            long v2 = this.a(s1);
            Date date1 = new Date(this.b.a() + v2);
            this.a(DataCategory.All, date1);
        }
    }

    private final void a(HttpURLConnection httpURLConnection0) {
        try {
            httpURLConnection0.getInputStream().close();
        }
        catch(IOException unused_ex) {
            httpURLConnection0.disconnect();
            return;
        }
        catch(Throwable throwable0) {
            httpURLConnection0.disconnect();
            throw throwable0;
        }
        httpURLConnection0.disconnect();
    }

    private final void a(HttpURLConnection httpURLConnection0, int v) {
        String s = httpURLConnection0.getHeaderField("Retry-After");
        this.a(httpURLConnection0.getHeaderField("X-Sentry-Rate-Limits"), s, v);
    }

    private final boolean a(int v) {
        return v == 200 || 200 <= v && v < 300;
    }

    @Override  // com.kakao.adfit.j.e
    public j a(h h0) {
        static final class com.kakao.adfit.common.matrix.transport.HttpTransport.c extends Lambda implements l {
            final HttpTransport a;
            final h b;

            public com.kakao.adfit.common.matrix.transport.HttpTransport.c(HttpTransport httpTransport0, h h0) {
                this.a = httpTransport0;
                this.b = h0;
                super(1);
            }

            public final void a(BufferedWriter bufferedWriter0) {
                A.checkNotNullParameter(bufferedWriter0, "writer");
                this.a.a.a(this.b, bufferedWriter0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((BufferedWriter)object0));
                return kotlin.L.INSTANCE;
            }
        }

        A.checkNotNullParameter(h0, "event");
        HttpURLConnection httpURLConnection0 = this.a();
        try {
            try {
                this.a(httpURLConnection0, new com.kakao.adfit.common.matrix.transport.HttpTransport.c(this, h0));
                return this.a(httpURLConnection0, "Event sent " + h0.g() + " successfully");
            }
            catch(IOException iOException0) {
            }
            f.b("An exception occurred while submitting the event to the Sentry server.", iOException0);
        }
        catch(Throwable unused_ex) {
            return this.a(httpURLConnection0, "Event sent " + h0.g() + " successfully");
        }
        return this.a(httpURLConnection0, "Event sent " + h0.g() + " successfully");
    }

    public final HttpURLConnection a(Proxy proxy0) {
        return this.a(this.f, proxy0);
    }

    public final HttpURLConnection a(URL uRL0, Proxy proxy0) {
        A.checkNotNullParameter(uRL0, "url");
        if(proxy0 == null) {
            proxy0 = Proxy.NO_PROXY;
        }
        URLConnection uRLConnection0 = uRL0.openConnection(proxy0);
        A.checkNotNull(uRLConnection0, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection)uRLConnection0;
    }

    @Override  // com.kakao.adfit.j.e
    public boolean a(MatrixItemType matrixItemType0) {
        A.checkNotNullParameter(matrixItemType0, "itemType");
        Date date0 = new Date(this.b.a());
        Date date1 = (Date)this.h.get(DataCategory.All);
        if(date1 != null && !date0.after(date1)) {
            return true;
        }
        DataCategory httpTransport$DataCategory0 = this.b(matrixItemType0);
        if(httpTransport$DataCategory0 == DataCategory.Unknown) {
            return false;
        }
        Date date2 = (Date)this.h.get(httpTransport$DataCategory0);
        return date2 == null ? false : !date0.after(date2);
    }

    private final DataCategory b(MatrixItemType matrixItemType0) {
        switch(com.kakao.adfit.common.matrix.transport.HttpTransport.b.a[matrixItemType0.ordinal()]) {
            case 1: {
                return DataCategory.Error;
            }
            case 2: {
                return DataCategory.Session;
            }
            case 3: {
                return DataCategory.Attachment;
            }
            case 4: {
                return DataCategory.Transaction;
            }
            default: {
                return DataCategory.Unknown;
            }
        }
    }

    @Override
    public void close() {
    }
}

