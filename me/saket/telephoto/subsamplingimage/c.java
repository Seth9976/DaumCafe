package me.saket.telephoto.subsamplingimage;

import android.content.Context;
import android.graphics.BitmapRegionDecoder;
import android.os.ParcelFileDescriptor;
import androidx.compose.ui.graphics.A0;
import java.io.Closeable;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import okio.V;

public final class c implements m {
    public final V b;
    public final A0 c;
    public final Closeable d;

    public c(V v0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(v0, "path");
        super();
        this.b = v0;
        this.c = a00;
        this.d = closeable0;
        if(!v0.isAbsolute()) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public void close() {
        Closeable closeable0 = this.d;
        if(closeable0 != null) {
            closeable0.close();
        }
    }

    public final V component1() {
        return this.b;
    }

    public final A0 component2() {
        return this.c;
    }

    public final Closeable component3() {
        return this.d;
    }

    public final c copy(V v0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(v0, "path");
        return new c(v0, a00, closeable0);
    }

    public static c copy$default(c c0, V v0, A0 a00, Closeable closeable0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v0 = c0.b;
        }
        if((v1 & 2) != 0) {
            a00 = c0.c;
        }
        if((v1 & 4) != 0) {
            closeable0 = c0.d;
        }
        return c0.copy(v0, a00, closeable0);
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public Object decoder(Context context0, d d0) {
        Object object0;
        ParcelFileDescriptor parcelFileDescriptor0 = ParcelFileDescriptor.open(this.b.toFile(), 0x10000000);
        try {
            object0 = BitmapRegionDecoder.newInstance(parcelFileDescriptor0.getFileDescriptor(), false);
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(parcelFileDescriptor0, throwable0);
            throw throwable0;
        }
        kotlin.io.c.closeFinally(parcelFileDescriptor0, null);
        A.checkNotNullExpressionValue(object0, "use(...)");
        return object0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(!A.areEqual(this.b, ((c)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((c)object0).c) ? A.areEqual(this.d, ((c)object0).d) : false;
    }

    public final Closeable getOnClose() {
        return this.d;
    }

    public final V getPath() {
        return this.b;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public A0 getPreview() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        int v1 = 0;
        int v2 = this.c == null ? 0 : this.c.hashCode();
        Closeable closeable0 = this.d;
        if(closeable0 != null) {
            v1 = closeable0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "FileImageSource(path=" + this.b + ", preview=" + this.c + ", onClose=" + this.d + ")";
    }
}

