package net.daum.android.cafe.appwidget.composable;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.D0;
import androidx.glance.B;
import androidx.glance.ImageKt;
import j2.c;
import kotlin.jvm.internal.A;

public final class b implements c {
    public final D0 b;

    public b(D0 d00) {
        this.b = d00;
        super();
    }

    @Override  // j2.c
    public void onError(Drawable drawable0) {
    }

    @Override  // j2.c
    public void onStart(Drawable drawable0) {
    }

    @Override  // j2.c
    public void onSuccess(Drawable drawable0) {
        if(drawable0 instanceof BitmapDrawable) {
            Bitmap bitmap0 = ((BitmapDrawable)drawable0).getBitmap();
            A.checkNotNullExpressionValue(bitmap0, "getBitmap(...)");
            B b0 = ImageKt.ImageProvider(bitmap0);
            CafeGlanceAsyncImageKt.access$CafeGlanceAsyncImage_GOa9KEI$lambda$2(this.b, b0);
        }
    }
}

