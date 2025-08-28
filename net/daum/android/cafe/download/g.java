package net.daum.android.cafe.download;

import android.net.Uri;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public static final int $stable = 8;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public Uri f;
    public Uri g;
    public int h;
    public boolean i;

    public g(String s, String s1, String s2, boolean z, int v, Uri uri0, Uri uri1, int v1, boolean z1) {
        A.checkNotNullParameter(s, "sourceUrl");
        A.checkNotNullParameter(s1, "sourceFileName");
        A.checkNotNullParameter(s2, "sourceMimeType");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = z;
        this.e = v;
        this.f = uri0;
        this.g = uri1;
        this.h = v1;
        this.i = z1;
    }

    public g(String s, String s1, String s2, boolean z, int v, Uri uri0, Uri uri1, int v1, boolean z1, int v2, s s3) {
        this(s, s1, s2, ((v2 & 8) == 0 ? z : false), ((v2 & 16) == 0 ? v : ((int)System.currentTimeMillis())), ((v2 & 0x20) == 0 ? uri0 : null), ((v2 & 0x40) == 0 ? uri1 : null), ((v2 & 0x80) == 0 ? v1 : 0), ((v2 & 0x100) == 0 ? z1 : false));
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final Uri component6() {
        return this.f;
    }

    public final Uri component7() {
        return this.g;
    }

    public final int component8() {
        return this.h;
    }

    public final boolean component9() {
        return this.i;
    }

    public final g copy(String s, String s1, String s2, boolean z, int v, Uri uri0, Uri uri1, int v1, boolean z1) {
        A.checkNotNullParameter(s, "sourceUrl");
        A.checkNotNullParameter(s1, "sourceFileName");
        A.checkNotNullParameter(s2, "sourceMimeType");
        return new g(s, s1, s2, z, v, uri0, uri1, v1, z1);
    }

    public static g copy$default(g g0, String s, String s1, String s2, boolean z, int v, Uri uri0, Uri uri1, int v1, boolean z1, int v2, Object object0) {
        String s3 = (v2 & 1) == 0 ? s : g0.a;
        String s4 = (v2 & 2) == 0 ? s1 : g0.b;
        String s5 = (v2 & 4) == 0 ? s2 : g0.c;
        boolean z2 = (v2 & 8) == 0 ? z : g0.d;
        int v3 = (v2 & 16) == 0 ? v : g0.e;
        Uri uri2 = (v2 & 0x20) == 0 ? uri0 : g0.f;
        Uri uri3 = (v2 & 0x40) == 0 ? uri1 : g0.g;
        int v4 = (v2 & 0x80) == 0 ? v1 : g0.h;
        return (v2 & 0x100) == 0 ? g0.copy(s3, s4, s5, z2, v3, uri2, uri3, v4, z1) : g0.copy(s3, s4, s5, z2, v3, uri2, uri3, v4, g0.i);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((g)object0).c)) {
            return false;
        }
        if(this.d != ((g)object0).d) {
            return false;
        }
        if(this.e != ((g)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((g)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((g)object0).g)) {
            return false;
        }
        return this.h == ((g)object0).h ? this.i == ((g)object0).i : false;
    }

    public final Uri getDestFileUri() {
        return this.g;
    }

    public final int getNotificationId() {
        return this.e;
    }

    public final int getProgressPercent() {
        return this.h;
    }

    public final String getSourceFileName() {
        return this.b;
    }

    public final String getSourceMimeType() {
        return this.c;
    }

    public final String getSourceUrl() {
        return this.a;
    }

    public final Uri getTemporaryFileUri() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.e, j0.f(j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F);
        int v1 = 0;
        int v2 = this.f == null ? 0 : this.f.hashCode();
        Uri uri0 = this.g;
        if(uri0 != null) {
            v1 = uri0.hashCode();
        }
        return Boolean.hashCode(this.i) + j0.c(this.h, ((v + v2) * 0x1F + v1) * 0x1F, 0x1F);
    }

    public final boolean isDownloadFinished() {
        return this.i;
    }

    public final boolean isSaveToPublicScope() {
        return this.d;
    }

    public final void setDestFileUri(Uri uri0) {
        this.g = uri0;
    }

    public final void setDownloadFinished(boolean z) {
        this.i = z;
    }

    public final void setProgressPercent(int v) {
        this.h = v;
    }

    public final void setTemporaryFileUri(Uri uri0) {
        this.f = uri0;
    }

    @Override
    public String toString() {
        Uri uri0 = this.f;
        Uri uri1 = this.g;
        int v = this.h;
        boolean z = this.i;
        StringBuilder stringBuilder0 = new StringBuilder("DownloadInfo(sourceUrl=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", sourceFileName=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", sourceMimeType=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isSaveToPublicScope=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", notificationId=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", temporaryFileUri=");
        stringBuilder0.append(uri0);
        stringBuilder0.append(", destFileUri=");
        stringBuilder0.append(uri1);
        stringBuilder0.append(", progressPercent=");
        stringBuilder0.append(v);
        stringBuilder0.append(", isDownloadFinished=");
        return z.l(stringBuilder0, z, ")");
    }
}

