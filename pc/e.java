package pc;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.uploader.UploadContentType;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final Context a;
    public final String b;
    public final String c;
    public UploadContentType d;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(Context context0, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "target");
        super();
        this.a = context0;
        this.b = s;
        this.c = s1;
        this.d = UploadContentType.CAFE_IMAGE;
    }

    public e(Context context0, String s, String s1, int v, s s2) {
        if((v & 2) != 0) {
            s = "";
        }
        if((v & 4) != 0) {
            s1 = "";
        }
        this(context0, s, s1);
    }

    public final n build() {
        return new h(this.a, this.d, this.b, this.c);
    }

    public static final e builder(Context context0, String s, String s1) {
        return e.Companion.builder(context0, s, s1);
    }

    public final Context getContext() {
        return this.a;
    }

    public final String getGrpCode() {
        return this.b;
    }

    public final String getTarget() {
        return this.c;
    }

    public final e type(UploadContentType uploadContentType0) {
        A.checkNotNullParameter(uploadContentType0, "type");
        this.d = uploadContentType0;
        return this;
    }
}

