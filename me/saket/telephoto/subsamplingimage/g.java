package me.saket.telephoto.subsamplingimage;

import U7.a;
import android.content.Context;
import android.graphics.BitmapRegionDecoder;
import androidx.compose.ui.graphics.A0;
import java.io.Closeable;
import java.io.InputStream;
import kotlin.coroutines.d;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.N;
import okio.g0;
import okio.n;

public final class g implements m {
    public final a b;
    public final A0 c;
    public final Closeable d;

    public g(a a0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(a0, "source");
        super();
        this.b = a0;
        this.c = a00;
        this.d = closeable0;
    }

    public g(a a0, A0 a00, Closeable closeable0, int v, s s0) {
        if((v & 2) != 0) {
            a00 = null;
        }
        this(a0, a00, closeable0);
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public void close() {
        Closeable closeable0 = this.d;
        if(closeable0 != null) {
            closeable0.close();
        }
    }

    public final a component1() {
        return this.b;
    }

    public final A0 component2() {
        return this.c;
    }

    public final g copy(a a0, A0 a00, Closeable closeable0) {
        A.checkNotNullParameter(a0, "source");
        return new g(a0, a00, closeable0);
    }

    public static g copy$default(g g0, a a0, A0 a00, Closeable closeable0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = g0.b;
        }
        if((v & 2) != 0) {
            a00 = g0.c;
        }
        if((v & 4) != 0) {
            closeable0 = g0.d;
        }
        return g0.copy(a0, a00, closeable0);
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public Object decoder(Context context0, d d0) {
        Object object0;
        InputStream inputStream0 = N.buffer(((g0)this.b.invoke())).inputStream();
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
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((g)object0).c) ? A.areEqual(this.d, ((g)object0).d) : false;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public A0 getPreview() {
        return this.c;
    }

    public final a getSource() {
        return this.b;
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

    public final n peek() {
        return N.buffer(((g0)this.b.invoke())).peek();
    }

    @Override
    public String toString() {
        return "RawImageSource(source=" + this.b + ", preview=" + this.c + ", onClose=" + this.d + ")";
    }
}

