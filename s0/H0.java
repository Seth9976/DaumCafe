package s0;

import android.app.Notification.BigPictureStyle;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;

public final class h0 extends I0 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;
    public CharSequence h;
    public boolean i;

    public h0() {
        super();
    }

    public h0(q0 q00) {
        super();
        this.setBuilder(q00);
    }

    @Override  // s0.I0
    public final void a(Bundle bundle0) {
        super.a(bundle0);
        bundle0.remove("android.largeIcon.big");
        bundle0.remove("android.picture");
        bundle0.remove("android.pictureIcon");
        bundle0.remove("android.showBigPictureWhenCollapsed");
    }

    @Override  // s0.I0
    public void apply(E e0) {
        Notification.BigPictureStyle notification$BigPictureStyle0 = new Notification.BigPictureStyle(((S0)e0).getBuilder()).setBigContentTitle(this.b);
        IconCompat iconCompat0 = this.e;
        Context context0 = ((S0)e0).a;
        if(iconCompat0 != null) {
            if(Build.VERSION.SDK_INT >= 0x1F) {
                g0.a(notification$BigPictureStyle0, iconCompat0.toIcon(context0));
            }
            else if(iconCompat0.getType() == 1) {
                notification$BigPictureStyle0 = notification$BigPictureStyle0.bigPicture(this.e.getBitmap());
            }
        }
        if(this.g) {
            IconCompat iconCompat1 = this.f;
            if(iconCompat1 == null) {
                notification$BigPictureStyle0.bigLargeIcon(null);
            }
            else {
                f0.a(notification$BigPictureStyle0, iconCompat1.toIcon(context0));
            }
        }
        if(this.d) {
            notification$BigPictureStyle0.setSummaryText(this.c);
        }
        if(Build.VERSION.SDK_INT >= 0x1F) {
            g0.c(notification$BigPictureStyle0, this.i);
            g0.b(notification$BigPictureStyle0, this.h);
        }
    }

    public h0 bigLargeIcon(Bitmap bitmap0) {
        this.f = bitmap0 == null ? null : IconCompat.createWithBitmap(bitmap0);
        this.g = true;
        return this;
    }

    public h0 bigLargeIcon(Icon icon0) {
        this.f = icon0 == null ? null : IconCompat.createFromIcon(icon0);
        this.g = true;
        return this;
    }

    public h0 bigPicture(Bitmap bitmap0) {
        this.e = bitmap0 == null ? null : IconCompat.createWithBitmap(bitmap0);
        return this;
    }

    public h0 bigPicture(Icon icon0) {
        this.e = IconCompat.createFromIcon(icon0);
        return this;
    }

    @Override  // s0.I0
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override  // s0.I0
    public final void e(Bundle bundle0) {
        super.e(bundle0);
        if(bundle0.containsKey("android.largeIcon.big")) {
            this.f = h0.f(bundle0.getParcelable("android.largeIcon.big"));
            this.g = true;
        }
        this.e = h0.getPictureIcon(bundle0);
        this.i = bundle0.getBoolean("android.showBigPictureWhenCollapsed");
    }

    public static IconCompat f(Parcelable parcelable0) {
        if(parcelable0 != null) {
            if(parcelable0 instanceof Icon) {
                return IconCompat.createFromIcon(((Icon)parcelable0));
            }
            return parcelable0 instanceof Bitmap ? IconCompat.createWithBitmap(((Bitmap)parcelable0)) : null;
        }
        return null;
    }

    public static IconCompat getPictureIcon(Bundle bundle0) {
        if(bundle0 == null) {
            return null;
        }
        Parcelable parcelable0 = bundle0.getParcelable("android.picture");
        return parcelable0 == null ? h0.f(bundle0.getParcelable("android.pictureIcon")) : h0.f(parcelable0);
    }

    public h0 setBigContentTitle(CharSequence charSequence0) {
        this.b = q0.a(charSequence0);
        return this;
    }

    public h0 setContentDescription(CharSequence charSequence0) {
        this.h = charSequence0;
        return this;
    }

    public h0 setSummaryText(CharSequence charSequence0) {
        this.c = q0.a(charSequence0);
        this.d = true;
        return this;
    }

    public h0 showBigPictureWhenCollapsed(boolean z) {
        this.i = z;
        return this;
    }
}

