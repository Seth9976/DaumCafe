package net.daum.android.cafe.model.uploader;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.B0;
import okhttp3.j0;
import okio.N;
import okio.e0;
import okio.l;
import okio.m;
import okio.y;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0001\u0012\u0016\b\u0002\u0010\u0003\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000B\u001A\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001A\u00020\u000EH\u0016J\u0010\u0010\u000F\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\u0011H\u0016R\u000E\u0010\u0002\u001A\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001C\u0010\u0003\u001A\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/model/uploader/MainThreadHandlerProgressRequestBody;", "Lokhttp3/RequestBody;", "delegate", "onUIThreadProgressUpdate", "Lkotlin/Function1;", "", "", "<init>", "(Lokhttp3/RequestBody;Lkotlin/jvm/functions/Function1;)V", "handler", "Landroid/os/Handler;", "contentType", "Lokhttp3/MediaType;", "contentLength", "", "writeTo", "sink", "Lokio/BufferedSink;", "CountingSink", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@f
public final class MainThreadHandlerProgressRequestBody extends B0 {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000E2\u0006\u0010\u000F\u001A\u00020\u0007H\u0016R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/model/uploader/MainThreadHandlerProgressRequestBody$CountingSink;", "Lokio/ForwardingSink;", "delegate", "Lokio/Sink;", "<init>", "(Lnet/daum/android/cafe/model/uploader/MainThreadHandlerProgressRequestBody;Lokio/Sink;)V", "bytesWritten", "", "contentLength", "lastPercent", "", "write", "", "source", "Lokio/Buffer;", "byteCount", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public final class CountingSink extends y {
        private long bytesWritten;
        private long contentLength;
        private int lastPercent;

        public CountingSink(MainThreadHandlerProgressRequestBody mainThreadHandlerProgressRequestBody0, e0 e00) {
            A.checkNotNullParameter(e00, "delegate");
            MainThreadHandlerProgressRequestBody.this = mainThreadHandlerProgressRequestBody0;
            super(e00);
            this.contentLength = -1L;
            this.contentLength = mainThreadHandlerProgressRequestBody0.contentLength();
        }

        @Override  // okio.y
        public void write(l l0, long v) {
            A.checkNotNullParameter(l0, "source");
            super.write(l0, v);
            long v1 = this.bytesWritten + v;
            this.bytesWritten = v1;
            int v2 = (int)(v1 * 100L / this.contentLength);
            if(v2 > this.lastPercent) {
                this.lastPercent = v2;
                if(MainThreadHandlerProgressRequestBody.this.onUIThreadProgressUpdate != null) {
                    MainThreadHandlerProgressRequestBody.this.handler.post(new Bd.f(MainThreadHandlerProgressRequestBody.this, v2, 4));
                }
            }
        }

        private static final void write$lambda$0(MainThreadHandlerProgressRequestBody mainThreadHandlerProgressRequestBody0, int v) {
            mainThreadHandlerProgressRequestBody0.onUIThreadProgressUpdate.invoke(v);
        }
    }

    public static final int $stable = 8;
    private final B0 delegate;
    private final Handler handler;
    private final U7.l onUIThreadProgressUpdate;

    public MainThreadHandlerProgressRequestBody(B0 b00, U7.l l0) {
        A.checkNotNullParameter(b00, "delegate");
        super();
        this.delegate = b00;
        this.onUIThreadProgressUpdate = l0;
        this.handler = new Handler(Looper.getMainLooper());
    }

    public MainThreadHandlerProgressRequestBody(B0 b00, U7.l l0, int v, s s0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        this(b00, l0);
    }

    @Override  // okhttp3.B0
    public long contentLength() {
        try {
            return this.delegate.contentLength();
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            return -1L;
        }
    }

    @Override  // okhttp3.B0
    public j0 contentType() {
        return this.delegate.contentType();
    }

    @Override  // okhttp3.B0
    public void writeTo(m m0) {
        A.checkNotNullParameter(m0, "sink");
        m m1 = N.buffer(new CountingSink(this, m0));
        this.delegate.writeTo(m1);
        m1.flush();
    }
}

