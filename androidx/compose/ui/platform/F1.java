package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.WindowInsets.Builder;
import android.view.WindowInsets;

public abstract class f1 {
    public static int b(TextPaint textPaint0, CharSequence charSequence0, int v, int v1) {
        return textPaint0.getTextRunCursor(charSequence0, 0, v, false, v1, 2);
    }

    public static AssetFileDescriptor c(ContentResolver contentResolver0, Uri uri0, Bundle bundle0) {
        return contentResolver0.openTypedAssetFile(uri0, "image/*", bundle0, null);
    }

    public static WindowInsets.Builder e() {
        return new WindowInsets.Builder();
    }

    public static WindowInsets.Builder f(WindowInsets windowInsets0) {
        return new WindowInsets.Builder(windowInsets0);
    }

    public static void m(Canvas canvas0, BlendMode blendMode0) {
        canvas0.drawColor(0, blendMode0);
    }

    public static int w(TextPaint textPaint0, CharSequence charSequence0, int v, int v1) {
        return textPaint0.getTextRunCursor(charSequence0, 0, v, false, v1, 0);
    }
}

