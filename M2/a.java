package m2;

import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.os.Build.VERSION;
import android.os.LocaleList;
import w2.i;

public final class a extends Paint {
    public a() {
        super();
    }

    public a(int v) {
        super(v);
    }

    public a(int v, PorterDuff.Mode porterDuff$Mode0) {
        super(v);
        this.setXfermode(new PorterDuffXfermode(porterDuff$Mode0));
    }

    public a(PorterDuff.Mode porterDuff$Mode0) {
        super();
        this.setXfermode(new PorterDuffXfermode(porterDuff$Mode0));
    }

    @Override  // android.graphics.Paint
    public void setAlpha(int v) {
        if(Build.VERSION.SDK_INT < 30) {
            this.setColor(i.clamp(v, 0, 0xFF) << 24 | this.getColor() & 0xFFFFFF);
            return;
        }
        super.setAlpha(i.clamp(v, 0, 0xFF));
    }

    @Override  // android.graphics.Paint
    public void setTextLocales(LocaleList localeList0) {
    }
}

