package me.saket.telephoto.subsamplingimage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapRegionDecoder;
import androidx.compose.ui.graphics.A0;
import java.io.InputStream;
import kotlin.coroutines.d;
import kotlin.io.c;
import kotlin.jvm.internal.A;

public final class h implements m {
    public final int b;
    public final A0 c;

    public h(int v, A0 a00) {
        super();
        this.b = v;
        this.c = a00;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public void close() {
        m.super.close();
    }

    public final int component1() {
        return this.b;
    }

    public final A0 component2() {
        return this.c;
    }

    public final h copy(int v, A0 a00) {
        return new h(v, a00);
    }

    public static h copy$default(h h0, int v, A0 a00, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.b;
        }
        if((v1 & 2) != 0) {
            a00 = h0.c;
        }
        return h0.copy(v, a00);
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
        if(!(object0 instanceof h)) {
            return false;
        }
        return this.b == ((h)object0).b ? A.areEqual(this.c, ((h)object0).c) : false;
    }

    public final int getId() {
        return this.b;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public A0 getPreview() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c == null ? this.b * 0x1F : this.b * 0x1F + this.c.hashCode();
    }

    @SuppressLint({"ResourceType"})
    public final InputStream peek(Context context0) {
        A.checkNotNullParameter(context0, "context");
        InputStream inputStream0 = context0.getResources().openRawResource(this.b);
        A.checkNotNullExpressionValue(inputStream0, "openRawResource(...)");
        return inputStream0;
    }

    @Override
    public String toString() {
        return "ResourceImageSource(id=" + this.b + ", preview=" + this.c + ")";
    }
}

