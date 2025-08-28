package p2;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable.Callback;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.E;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import w2.d;
import w2.j;

public final class b {
    public final Context a;
    public final String b;
    public final Map c;
    public static final Object d;

    static {
        b.d = new Object();
    }

    public b(Drawable.Callback drawable$Callback0, String s, com.airbnb.lottie.b b0, Map map0) {
        super();
        this.b = TextUtils.isEmpty(s) || s.charAt(s.length() - 1) == 0x2F ? s : s + "/";
        this.c = map0;
        if(!(drawable$Callback0 instanceof View)) {
            this.a = null;
            return;
        }
        this.a = ((View)drawable$Callback0).getContext().getApplicationContext();
    }

    public final void a(String s, Bitmap bitmap0) {
        Object object0 = b.d;
        __monitor_enter(object0);
        try {
            ((E)this.c.get(s)).setBitmap(bitmap0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public Bitmap bitmapForId(String s) {
        Bitmap bitmap2;
        InputStream inputStream0;
        byte[] arr_b;
        String s1 = this.b;
        E e0 = (E)this.c.get(s);
        if(e0 == null) {
            return null;
        }
        Bitmap bitmap0 = e0.getBitmap();
        if(bitmap0 != null) {
            return bitmap0;
        }
        Context context0 = this.a;
        if(context0 == null) {
            return null;
        }
        String s2 = e0.getFileName();
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inScaled = true;
        bitmapFactory$Options0.inDensity = 0xA0;
        if(s2.startsWith("data:") && s2.indexOf("base64,") > 0) {
            try {
                arr_b = Base64.decode(s2.substring(s2.indexOf(44) + 1), 0);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                d.warning("data URL did not have correct base64 format.", illegalArgumentException0);
                return null;
            }
            Bitmap bitmap1 = j.resizeBitmapIfNeeded(BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0), e0.getWidth(), e0.getHeight());
            this.a(s, bitmap1);
            return bitmap1;
        }
        try {
            if(TextUtils.isEmpty(s1)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            inputStream0 = context0.getAssets().open(s1 + s2);
        }
        catch(IOException iOException0) {
            d.warning("Unable to open asset.", iOException0);
            return null;
        }
        try {
            bitmap2 = BitmapFactory.decodeStream(inputStream0, null, bitmapFactory$Options0);
        }
        catch(IllegalArgumentException illegalArgumentException1) {
            d.warning(("Unable to decode image `" + s + "`."), illegalArgumentException1);
            return null;
        }
        if(bitmap2 == null) {
            d.warning(("Decoded image `" + s + "` is null."));
            return null;
        }
        Bitmap bitmap3 = j.resizeBitmapIfNeeded(bitmap2, e0.getWidth(), e0.getHeight());
        this.a(s, bitmap3);
        return bitmap3;
    }

    public E getImageAssetById(String s) {
        return (E)this.c.get(s);
    }

    public boolean hasSameContext(Context context0) {
        Context context1 = this.a;
        if(context1 instanceof Application) {
            context0 = context0.getApplicationContext();
        }
        return context0 == context1;
    }

    public void setDelegate(com.airbnb.lottie.b b0) {
    }

    public Bitmap updateBitmap(String s, Bitmap bitmap0) {
        Map map0 = this.c;
        if(bitmap0 == null) {
            E e0 = (E)map0.get(s);
            e0.setBitmap(null);
            return e0.getBitmap();
        }
        Bitmap bitmap1 = ((E)map0.get(s)).getBitmap();
        this.a(s, bitmap0);
        return bitmap1;
    }
}

