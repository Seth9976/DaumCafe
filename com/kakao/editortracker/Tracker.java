package com.kakao.editortracker;

import U7.l;
import U7.p;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import androidx.work.x;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001B\u0010\f\u001A\u00020\u000B*\u00020\b2\u0006\u0010\n\u001A\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJG\u0010\u0015\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u000E*\u00020\b2\u0012\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00000\u000F2\u0018\u0010\u0014\u001A\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00000\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001A\u00020\u0017*\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001A\u001A\u00020\u0017*\u00020\u0013H\u0002¢\u0006\u0004\b\u001A\u0010\u0019J\'\u0010\u001D\u001A\u00020\u000B*\u00020\u00102\u0012\u0010\u001C\u001A\u000E\u0012\u0004\u0012\u00020\u001B\u0012\u0004\u0012\u00020\u000B0\u000FH\u0002¢\u0006\u0004\b\u001D\u0010\u001EJ\u0013\u0010!\u001A\u00020 *\u00020\u001FH\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001A\u00020 H\u0096@¢\u0006\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/kakao/editortracker/Tracker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Ljava/net/HttpURLConnection;", "", "body", "Lkotlin/L;", "request", "(Ljava/net/HttpURLConnection;[B)V", "R", "Lkotlin/Function1;", "Ljava/io/InputStream;", "onSuccess", "Lkotlin/Function2;", "", "onFailure", "response", "(Ljava/net/HttpURLConnection;LU7/l;LU7/p;)Ljava/lang/Object;", "", "isSuccessful", "(I)Z", "isServerError", "", "read", "readLine", "(Ljava/io/InputStream;LU7/l;)V", "Landroidx/work/x;", "Landroidx/work/w;", "retryOrFailure", "(Landroidx/work/x;)Landroidx/work/w;", "doWork", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Tracker extends CoroutineWorker {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/editortracker/Tracker$Companion;", "", "()V", "JSON_STRING", "", "URL", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    public static final String JSON_STRING = "JSON_STRING";
    public static final String URL = "URL";

    static {
        Tracker.Companion = new Companion(null);
    }

    public Tracker(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "workerParameters");
        super(context0, workerParameters0);
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        com.kakao.editortracker.Tracker.doWork.1 tracker$doWork$10;
        if(d0 instanceof com.kakao.editortracker.Tracker.doWork.1) {
            tracker$doWork$10 = (com.kakao.editortracker.Tracker.doWork.1)d0;
            int v = tracker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                tracker$doWork$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        Tracker.this = tracker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Tracker.this.doWork(this);
                    }
                };
            }
            else {
                tracker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            tracker$doWork$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    Tracker.this = tracker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Tracker.this.doWork(this);
                }
            };
        }
        Object object0 = tracker$doWork$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tracker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                com.kakao.editortracker.Tracker.doWork.2 tracker$doWork$20 = new p(null) {
                    int label;

                    {
                        Tracker.this = tracker0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.editortracker.Tracker.doWork.2(Tracker.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.editortracker.Tracker.doWork.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1;
                        HttpURLConnection httpURLConnection1;
                        HttpURLConnection httpURLConnection0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        URL uRL0 = new URL(Tracker.this.getInputData().getString("URL"));
                        String s = Tracker.this.getInputData().getString("JSON_STRING");
                        A.checkNotNull(s);
                        String s1 = TrackerKt.access$getTAG$p();
                        A.checkNotNullExpressionValue(s1, "access$getTAG$p(...)");
                        Logger.INSTANCE.debug(s1, "Tracker request url : " + uRL0, new Object[0]);
                        String s2 = TrackerKt.access$getTAG$p();
                        A.checkNotNullExpressionValue(s2, "access$getTAG$p(...)");
                        Logger.INSTANCE.debug(s2, "Tracker request body : " + s, new Object[0]);
                        Charset charset0 = Charset.forName("UTF-8");
                        A.checkNotNullExpressionValue(charset0, "forName(...)");
                        byte[] arr_b = s.getBytes(charset0);
                        A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
                        if(arr_b.length > 80000) {
                            return w.failure();
                        }
                        try {
                            httpURLConnection0 = null;
                            URLConnection uRLConnection0 = uRL0.openConnection();
                            A.checkNotNull(uRLConnection0, "null cannot be cast to non-null type java.net.HttpURLConnection");
                            httpURLConnection1 = (HttpURLConnection)uRLConnection0;
                            httpURLConnection1.setRequestMethod("POST");
                            httpURLConnection1.setDoOutput(true);
                            httpURLConnection1.setDoInput(true);
                            httpURLConnection1.setReadTimeout(5000);
                            httpURLConnection1.setConnectTimeout(5000);
                            httpURLConnection1.setRequestProperty("Connection", "Close");
                            httpURLConnection1.addRequestProperty("Content-Type", "application/json; charset=UTF-8");
                        }
                        catch(SocketTimeoutException socketTimeoutException0) {
                            goto label_42;
                        }
                        catch(ConnectException connectException0) {
                            goto label_51;
                        }
                        catch(Throwable throwable0) {
                            goto label_65;
                        }
                        try {
                            Tracker.this.request(httpURLConnection1, arr_b);
                            com.kakao.editortracker.Tracker.doWork.2.2 tracker$doWork$2$20 = new l() {
                                {
                                    Tracker.this = tracker0;
                                    super(1);
                                }

                                public final w invoke(InputStream inputStream0) {
                                    A.checkNotNullParameter(inputStream0, "inputStream");
                                    Tracker.this.readLine(inputStream0, com.kakao.editortracker.Tracker.doWork.2.2.1.INSTANCE);
                                    return w.success();

                                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                    final class com.kakao.editortracker.Tracker.doWork.2.2.1 extends Lambda implements l {
                                        public static final com.kakao.editortracker.Tracker.doWork.2.2.1 INSTANCE;

                                        static {
                                            com.kakao.editortracker.Tracker.doWork.2.2.1.INSTANCE = new com.kakao.editortracker.Tracker.doWork.2.2.1();
                                        }

                                        public com.kakao.editortracker.Tracker.doWork.2.2.1() {
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((String)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(String s) {
                                            A.checkNotNullParameter(s, "it");
                                            String s1 = TrackerKt.access$getTAG$p();
                                            A.checkNotNullExpressionValue(s1, "access$getTAG$p(...)");
                                            Logger.INSTANCE.debug(s1, "Tracker response SUCCESS : " + s, new Object[0]);
                                        }
                                    }

                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return this.invoke(((InputStream)object0));
                                }
                            };
                            com.kakao.editortracker.Tracker.doWork.2.3 tracker$doWork$2$30 = new p() {
                                {
                                    Tracker.this = tracker0;
                                    super(2);
                                }

                                public final w invoke(int v, InputStream inputStream0) {
                                    A.checkNotNullParameter(inputStream0, "inputStream");
                                    Tracker.this.readLine(inputStream0, com.kakao.editortracker.Tracker.doWork.2.3.1.INSTANCE);
                                    if(Tracker.this.isServerError(v)) {
                                        return Tracker.this.retryOrFailure(Tracker.this);
                                    }
                                    w w0 = w.failure();
                                    A.checkNotNull(w0);
                                    return w0;

                                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                                    final class com.kakao.editortracker.Tracker.doWork.2.3.1 extends Lambda implements l {
                                        public static final com.kakao.editortracker.Tracker.doWork.2.3.1 INSTANCE;

                                        static {
                                            com.kakao.editortracker.Tracker.doWork.2.3.1.INSTANCE = new com.kakao.editortracker.Tracker.doWork.2.3.1();
                                        }

                                        public com.kakao.editortracker.Tracker.doWork.2.3.1() {
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((String)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(String s) {
                                            A.checkNotNullParameter(s, "it");
                                            String s1 = TrackerKt.access$getTAG$p();
                                            A.checkNotNullExpressionValue(s1, "access$getTAG$p(...)");
                                            Logger.INSTANCE.error(s1, "Tracker response FAILURE : " + s, new Object[0]);
                                        }
                                    }

                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((Number)object0).intValue(), ((InputStream)object1));
                                }
                            };
                            object1 = (w)Tracker.this.response(httpURLConnection1, tracker$doWork$2$20, tracker$doWork$2$30);
                            goto label_78;
                        }
                        catch(SocketTimeoutException socketTimeoutException0) {
                        }
                        catch(ConnectException connectException0) {
                            goto label_50;
                        }
                        catch(Throwable throwable0) {
                            goto label_64;
                        }
                        httpURLConnection0 = httpURLConnection1;
                        try {
                        label_42:
                            String s3 = TrackerKt.access$getTAG$p();
                            A.checkNotNullExpressionValue(s3, "access$getTAG$p(...)");
                            String s4 = g.stackTraceToString(socketTimeoutException0);
                            Logger.INSTANCE.error(s3, s4, new Object[0]);
                            object1 = Tracker.this.retryOrFailure(Tracker.this);
                            if(httpURLConnection0 == null) {
                                return object1;
                            label_50:
                                httpURLConnection0 = httpURLConnection1;
                            label_51:
                                String s5 = TrackerKt.access$getTAG$p();
                                A.checkNotNullExpressionValue(s5, "access$getTAG$p(...)");
                                String s6 = uRL0.toString();
                                A.checkNotNullExpressionValue(s6, "toString(...)");
                                Logger.INSTANCE.error(s5, s6, new Object[0]);
                                String s7 = TrackerKt.access$getTAG$p();
                                A.checkNotNullExpressionValue(s7, "access$getTAG$p(...)");
                                String s8 = g.stackTraceToString(connectException0);
                                Logger.INSTANCE.error(s7, s8, new Object[0]);
                                object1 = Tracker.this.retryOrFailure(Tracker.this);
                                if(httpURLConnection0 == null) {
                                    return object1;
                                }
                                goto label_76;
                            label_64:
                                httpURLConnection0 = httpURLConnection1;
                            label_65:
                                String s9 = TrackerKt.access$getTAG$p();
                                A.checkNotNullExpressionValue(s9, "access$getTAG$p(...)");
                                String s10 = g.stackTraceToString(throwable0);
                                Logger.INSTANCE.error(s9, s10, new Object[0]);
                                object1 = w.failure();
                                if(httpURLConnection0 == null) {
                                    return object1;
                                }
                            }
                        }
                        catch(Throwable throwable1) {
                            if(httpURLConnection0 != null) {
                                httpURLConnection0.disconnect();
                            }
                            throw throwable1;
                        }
                    label_76:
                        httpURLConnection0.disconnect();
                        return object1;
                    label_78:
                        httpURLConnection1.disconnect();
                        return object1;
                    }
                };
                tracker$doWork$10.label = 1;
                object0 = j.withContext(j0.getIO(), tracker$doWork$20, tracker$doWork$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        A.checkNotNullExpressionValue(object0, "withContext(...)");
        return object0;
    }

    private final boolean isServerError(int v) {
        return 500 <= v && v < 600;
    }

    private final boolean isSuccessful(int v) {
        return 200 <= v && v < 300;
    }

    private final void readLine(InputStream inputStream0, l l0) {
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
        String s = bufferedReader0.readLine();
        A.checkNotNullExpressionValue(s, "readLine(...)");
        l0.invoke(s);
        bufferedReader0.close();
    }

    private final void request(HttpURLConnection httpURLConnection0, byte[] arr_b) {
        OutputStream outputStream0 = httpURLConnection0.getOutputStream();
        outputStream0.write(arr_b);
        outputStream0.close();
    }

    private final Object response(HttpURLConnection httpURLConnection0, l l0, p p0) {
        int v = httpURLConnection0.getResponseCode();
        if(this.isSuccessful(v)) {
            InputStream inputStream0 = httpURLConnection0.getInputStream();
            A.checkNotNullExpressionValue(inputStream0, "getInputStream(...)");
            return l0.invoke(inputStream0);
        }
        InputStream inputStream1 = httpURLConnection0.getErrorStream();
        A.checkNotNullExpressionValue(inputStream1, "getErrorStream(...)");
        return p0.invoke(v, inputStream1);
    }

    private final w retryOrFailure(x x0) {
        w w0;
        if(x0.getRunAttemptCount() < 2) {
            w0 = w.retry();
            A.checkNotNull(w0);
            return w0;
        }
        w0 = w.failure();
        A.checkNotNull(w0);
        return w0;
    }
}

