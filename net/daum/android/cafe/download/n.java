package net.daum.android.cafe.download;

import android.net.Uri;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public static final int $stable = 8;
    public final int a;
    public String b;
    public int c;
    public Uri d;

    public n() {
        this(0, null, 0, null, 15, null);
    }

    public n(int v, String s, int v1, Uri uri0) {
        A.checkNotNullParameter(s, "message");
        super();
        this.a = v;
        this.b = s;
        this.c = v1;
        this.d = uri0;
    }

    public n(int v, String s, int v1, Uri uri0, int v2, s s1) {
        if((v2 & 1) != 0) {
            v = (int)System.currentTimeMillis();
        }
        if((v2 & 2) != 0) {
            s = "";
        }
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        if((v2 & 8) != 0) {
            uri0 = null;
        }
        this(v, s, v1, uri0);
    }

    public final int component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final Uri component4() {
        return this.d;
    }

    public final n copy(int v, String s, int v1, Uri uri0) {
        A.checkNotNullParameter(s, "message");
        return new n(v, s, v1, uri0);
    }

    public static n copy$default(n n0, int v, String s, int v1, Uri uri0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = n0.a;
        }
        if((v2 & 2) != 0) {
            s = n0.b;
        }
        if((v2 & 4) != 0) {
            v1 = n0.c;
        }
        if((v2 & 8) != 0) {
            uri0 = n0.d;
        }
        return n0.copy(v, s, v1, uri0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(this.a != ((n)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((n)object0).b)) {
            return false;
        }
        return this.c == ((n)object0).c ? A.areEqual(this.d, ((n)object0).d) : false;
    }

    public final Uri getDestFileUri() {
        return this.d;
    }

    public final String getMessage() {
        return this.b;
    }

    public final int getNotificationId() {
        return this.a;
    }

    public final int getProgressPercent() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.c, j0.e(this.a * 0x1F, 0x1F, this.b), 0x1F);
        return this.d == null ? v : v + this.d.hashCode();
    }

    public final void setDestFileUri(Uri uri0) {
        this.d = uri0;
    }

    public final void setMessage(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.b = s;
    }

    public final void setProgressPercent(int v) {
        this.c = v;
    }

    @Override
    public String toString() {
        String s = this.b;
        int v = this.c;
        Uri uri0 = this.d;
        StringBuilder stringBuilder0 = new StringBuilder("MultiDownloadInfo(notificationId=");
        j0.y(this.a, ", message=", s, ", progressPercent=", stringBuilder0);
        stringBuilder0.append(v);
        stringBuilder0.append(", destFileUri=");
        stringBuilder0.append(uri0);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

