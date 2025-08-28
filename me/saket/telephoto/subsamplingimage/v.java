package me.saket.telephoto.subsamplingimage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.BitmapRegionDecoder;
import android.net.Uri;
import androidx.compose.ui.graphics.A0;
import java.io.InputStream;
import kotlin.coroutines.d;
import kotlin.io.c;
import kotlin.jvm.internal.A;

public final class v implements m {
    public final Uri b;
    public final A0 c;

    public v(Uri uri0, A0 a00) {
        A.checkNotNullParameter(uri0, "uri");
        super();
        this.b = uri0;
        this.c = a00;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public void close() {
        m.super.close();
    }

    public final A0 component2() {
        return this.c;
    }

    public final v copy(Uri uri0, A0 a00) {
        A.checkNotNullParameter(uri0, "uri");
        return new v(uri0, a00);
    }

    public static v copy$default(v v0, Uri uri0, A0 a00, int v1, Object object0) {
        if((v1 & 1) != 0) {
            uri0 = v0.b;
        }
        if((v1 & 2) != 0) {
            a00 = v0.c;
        }
        return v0.copy(uri0, a00);
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public Object decoder(Context context0, d d0) {
        Object object0;
        InputStream inputStream0 = this.peek(context0);
        try {
            object0 = BitmapRegionDecoder.newInstance(inputStream0, false);
            A.checkNotNull(object0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(inputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(inputStream0, null);
        A.checkNotNullExpressionValue(object0, "use(...)");
        return object0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return A.areEqual(this.b, ((v)object0).b) ? A.areEqual(this.c, ((v)object0).c) : false;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public A0 getPreview() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        return this.c == null ? v * 0x1F : v * 0x1F + this.c.hashCode();
    }

    public final InputStream peek(Context context0) {
        A.checkNotNullParameter(context0, "context");
        ContentResolver contentResolver0 = context0.getContentResolver();
        Uri uri0 = this.b;
        InputStream inputStream0 = contentResolver0.openInputStream(uri0);
        if(inputStream0 == null) {
            throw new IllegalStateException(("Failed to read uri: " + uri0).toString());
        }
        return inputStream0;
    }

    @Override
    public String toString() {
        return "UriImageSource(uri=" + this.b + ", preview=" + this.c + ")";
    }
}

