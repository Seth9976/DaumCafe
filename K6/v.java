package k6;

import N4.j;
import N4.k;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.kakao.keditor.widget.extention.a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import jeb.synthetic.TWR;
import u4.s;

public final class v implements Closeable {
    public final URL b;
    public volatile Future c;
    public j d;

    public v(URL uRL0) {
        super();
        this.b = uRL0;
    }

    public Bitmap blockingDownload() {
        byte[] arr_b;
        boolean z = Log.isLoggable("FirebaseMessaging", 4);
        URL uRL0 = this.b;
        if(z) {
            Log.i("FirebaseMessaging", "Starting download of: " + uRL0);
        }
        URLConnection uRLConnection0 = uRL0.openConnection();
        if(uRLConnection0.getContentLength() > 0x100000) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream0 = uRLConnection0.getInputStream();
        try {
            arr_b = f.toByteArray(f.limit(inputStream0, 0x100001L));
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(inputStream0, throwable0);
            throw throwable0;
        }
        if(inputStream0 != null) {
            inputStream0.close();
        }
        if(Log.isLoggable("FirebaseMessaging", 2)) {
            Log.v("FirebaseMessaging", "Downloaded " + arr_b.length + " bytes from " + uRL0);
        }
        if(arr_b.length > 0x100000) {
            throw new IOException("Image exceeds max size of 1048576");
        }
        Bitmap bitmap0 = BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length);
        if(bitmap0 == null) {
            throw new IOException("Failed to decode image: " + uRL0);
        }
        if(Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + uRL0);
        }
        return bitmap0;
    }

    @Override
    public void close() {
        this.c.cancel(true);
    }

    public static v create(String s) {
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        try {
            return new v(new URL(s));
        }
        catch(MalformedURLException unused_ex) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + s);
            return null;
        }
    }

    public j getTask() {
        return (j)s.checkNotNull(this.d);
    }

    public void start(ExecutorService executorService0) {
        k k0 = new k();
        this.c = executorService0.submit(new a(8, this, k0));
        this.d = k0.getTask();
    }
}

