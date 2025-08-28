package s0;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

public final class l0 {
    public PendingIntent a;
    public IconCompat b;
    public int c;
    public int d;
    public int e;
    public PendingIntent f;
    public final String g;

    @Deprecated
    public l0() {
        super();
    }

    public l0(PendingIntent pendingIntent0, IconCompat iconCompat0) {
        super();
        if(pendingIntent0 == null) {
            throw new NullPointerException("Bubble requires non-null pending intent");
        }
        if(iconCompat0 == null) {
            throw new NullPointerException("Bubbles require non-null icon");
        }
        this.a = pendingIntent0;
        this.b = iconCompat0;
    }

    public l0(String s) {
        super();
        if(TextUtils.isEmpty(s)) {
            throw new NullPointerException("Bubble requires a non-null shortcut id");
        }
        this.g = s;
    }

    public m0 build() {
        String s = this.g;
        if(s == null && this.a == null) {
            throw new NullPointerException("Must supply pending intent or shortcut to bubble");
        }
        if(s == null && this.b == null) {
            throw new NullPointerException("Must supply an icon or shortcut for the bubble");
        }
        PendingIntent pendingIntent0 = this.a;
        PendingIntent pendingIntent1 = this.f;
        IconCompat iconCompat0 = this.b;
        int v = this.c;
        int v1 = this.d;
        int v2 = this.e;
        m0 m00 = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
        m00.a = pendingIntent0;
        m00.c = iconCompat0;
        m00.d = v;
        m00.e = v1;
        m00.b = pendingIntent1;
        m00.f = v2;
        m00.g = s;
        m00.setFlags(v2);
        return m00;
    }

    public l0 setAutoExpandBubble(boolean z) {
        if(z) {
            this.e |= 1;
            return this;
        }
        this.e &= -2;
        return this;
    }

    public l0 setDeleteIntent(PendingIntent pendingIntent0) {
        this.f = pendingIntent0;
        return this;
    }

    public l0 setDesiredHeight(int v) {
        this.c = Math.max(v, 0);
        this.d = 0;
        return this;
    }

    public l0 setDesiredHeightResId(int v) {
        this.d = v;
        this.c = 0;
        return this;
    }

    public l0 setIcon(IconCompat iconCompat0) {
        if(this.g != null) {
            throw new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
        }
        if(iconCompat0 == null) {
            throw new NullPointerException("Bubbles require non-null icon");
        }
        this.b = iconCompat0;
        return this;
    }

    public l0 setIntent(PendingIntent pendingIntent0) {
        if(this.g != null) {
            throw new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
        }
        if(pendingIntent0 == null) {
            throw new NullPointerException("Bubble requires non-null pending intent");
        }
        this.a = pendingIntent0;
        return this;
    }

    public l0 setSuppressNotification(boolean z) {
        if(z) {
            this.e |= 2;
            return this;
        }
        this.e &= -3;
        return this;
    }
}

