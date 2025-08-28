package x1;

import android.net.Uri;
import android.view.InputEvent;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public final List a;
    public final Uri b;
    public final InputEvent c;
    public final Uri d;
    public final Uri e;
    public final Uri f;

    public h(List list0, Uri uri0, InputEvent inputEvent0, Uri uri1, Uri uri2, Uri uri3) {
        A.checkNotNullParameter(list0, "webSourceParams");
        A.checkNotNullParameter(uri0, "topOriginUri");
        super();
        this.a = list0;
        this.b = uri0;
        this.c = inputEvent0;
        this.d = uri1;
        this.e = uri2;
        this.f = uri3;
    }

    public h(List list0, Uri uri0, InputEvent inputEvent0, Uri uri1, Uri uri2, Uri uri3, int v, s s0) {
        this(list0, uri0, ((v & 4) == 0 ? inputEvent0 : null), ((v & 8) == 0 ? uri1 : null), ((v & 16) == 0 ? uri2 : null), ((v & 0x20) == 0 ? uri3 : null));
    }

    // 去混淆评级： 低(23)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? A.areEqual(this.a, ((h)object0).a) && A.areEqual(this.e, ((h)object0).e) && A.areEqual(this.d, ((h)object0).d) && A.areEqual(this.b, ((h)object0).b) && A.areEqual(this.c, ((h)object0).c) && A.areEqual(this.f, ((h)object0).f) : false;
    }

    public final Uri getAppDestination() {
        return this.d;
    }

    public final InputEvent getInputEvent() {
        return this.c;
    }

    public final Uri getTopOriginUri() {
        return this.b;
    }

    public final Uri getVerifiedDestination() {
        return this.f;
    }

    public final Uri getWebDestination() {
        return this.e;
    }

    public final List getWebSourceParams() {
        return this.a;
    }

    @Override
    public int hashCode() {
        Uri uri0 = this.b;
        int v = uri0.hashCode() + this.a.hashCode() * 0x1F;
        InputEvent inputEvent0 = this.c;
        if(inputEvent0 != null) {
            v = v * 0x1F + inputEvent0.hashCode();
        }
        Uri uri1 = this.d;
        if(uri1 != null) {
            v = v * 0x1F + uri1.hashCode();
        }
        Uri uri2 = this.e;
        if(uri2 != null) {
            v = v * 0x1F + uri2.hashCode();
        }
        int v1 = inputEvent0 == null ? uri0.hashCode() + v * 0x1F : (uri0.hashCode() + v * 0x1F) * 0x1F + inputEvent0.hashCode();
        return this.f == null ? v1 : v1 * 0x1F + this.f.hashCode();
    }

    @Override
    public String toString() {
        return "WebSourceRegistrationRequest { " + ("WebSourceParams=[" + this.a + "], TopOriginUri=" + this.b + ", InputEvent=" + this.c + ", AppDestination=" + this.d + ", WebDestination=" + this.e + ", VerifiedDestination=" + this.f) + " }";
    }
}

