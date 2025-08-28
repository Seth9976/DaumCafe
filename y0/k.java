package y0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.InputStream;

public abstract class k {
    public static j create(Resources resources0, Bitmap bitmap0) {
        return new i(resources0, bitmap0);  // 初始化器: Ly0/j;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V
    }

    public static j create(Resources resources0, InputStream inputStream0) {
        j j0 = k.create(resources0, BitmapFactory.decodeStream(inputStream0));
        if(j0.getBitmap() == null) {
            Log.w("RoundedBitmapDrawableFa", "RoundedBitmapDrawable cannot decode " + inputStream0);
        }
        return j0;
    }

    public static j create(Resources resources0, String s) {
        j j0 = k.create(resources0, BitmapFactory.decodeFile(s));
        if(j0.getBitmap() == null) {
            Log.w("RoundedBitmapDrawableFa", "RoundedBitmapDrawable cannot decode " + s);
        }
        return j0;
    }
}

