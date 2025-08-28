package me.saket.telephoto.subsamplingimage;

import android.content.Context;
import android.content.res.AssetManager.AssetInputStream;
import android.graphics.BitmapRegionDecoder;
import androidx.compose.ui.graphics.A0;
import java.io.InputStream;
import kotlin.coroutines.d;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements m {
    public final String b;
    public final A0 c;

    public a(String s, A0 a00, s s1) {
        A.checkNotNullParameter(s, "asset");
        super();
        this.b = s;
        this.c = a00;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public void close() {
        m.super.close();
    }

    public final A0 component2() {
        return this.c;
    }

    public final a copy-ZcQGMn0(String s, A0 a00) {
        A.checkNotNullParameter(s, "asset");
        return new a(s, a00, null);
    }

    public static a copy-ZcQGMn0$default(a a0, String s, A0 a00, int v, Object object0) {
        if((v & 1) != 0) {
            s = a0.b;
        }
        if((v & 2) != 0) {
            a00 = a0.c;
        }
        return a0.copy-ZcQGMn0(s, a00);
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public Object decoder(Context context0, d d0) {
        Object object0;
        InputStream inputStream0 = this.peek(context0);
        try {
            if(!(inputStream0 instanceof AssetManager.AssetInputStream)) {
                throw new IllegalStateException("BitmapRegionDecoder won\'t be able to optimize reading of this asset");
            }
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
        if(!(object0 instanceof a)) {
            return false;
        }
        return b.equals-impl0(this.b, ((a)object0).b) ? A.areEqual(this.c, ((a)object0).c) : false;
    }

    @Override  // me.saket.telephoto.subsamplingimage.m
    public A0 getPreview() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = b.hashCode-impl(this.b);
        return this.c == null ? v * 0x1F : v * 0x1F + this.c.hashCode();
    }

    public final InputStream peek(Context context0) {
        A.checkNotNullParameter(context0, "context");
        InputStream inputStream0 = context0.getAssets().open(this.b, 1);
        A.checkNotNullExpressionValue(inputStream0, "open(...)");
        return inputStream0;
    }

    @Override
    public String toString() {
        return "AssetImageSource(asset=" + b.toString-impl(this.b) + ", preview=" + this.c + ")";
    }
}

