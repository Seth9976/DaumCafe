package s0;

import android.annotation.SuppressLint;
import android.app.Notification.BubbleMetadata;
import android.app.PendingIntent;
import android.os.Build.VERSION;
import androidx.core.graphics.drawable.IconCompat;

public final class m0 {
    public PendingIntent a;
    public PendingIntent b;
    public IconCompat c;
    public int d;
    public int e;
    public int f;
    public String g;

    public static m0 fromPlatform(Notification.BubbleMetadata notification$BubbleMetadata0) {
        if(notification$BubbleMetadata0 == null) {
            return null;
        }
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            return k0.a(notification$BubbleMetadata0);
        }
        return v == 29 ? j0.a(notification$BubbleMetadata0) : null;
    }

    public boolean getAutoExpandBubble() {
        return (this.f & 1) != 0;
    }

    public PendingIntent getDeleteIntent() {
        return this.b;
    }

    public int getDesiredHeight() {
        return this.d;
    }

    public int getDesiredHeightResId() {
        return this.e;
    }

    @SuppressLint({"InvalidNullConversion"})
    public IconCompat getIcon() {
        return this.c;
    }

    @SuppressLint({"InvalidNullConversion"})
    public PendingIntent getIntent() {
        return this.a;
    }

    public String getShortcutId() {
        return this.g;
    }

    public boolean isNotificationSuppressed() {
        return (this.f & 2) != 0;
    }

    public void setFlags(int v) {
        this.f = v;
    }

    public static Notification.BubbleMetadata toPlatform(m0 m00) {
        if(m00 == null) {
            return null;
        }
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            return k0.b(m00);
        }
        return v == 29 ? j0.b(m00) : null;
    }
}

