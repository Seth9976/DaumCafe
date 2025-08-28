package u1;

import android.net.Uri;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class a {
    public final Uri a;
    public final String b;

    public a(Uri uri0, String s) {
        A.checkNotNullParameter(uri0, "renderUri");
        A.checkNotNullParameter(s, "metadata");
        super();
        this.a = uri0;
        this.b = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) && A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final String getMetadata() {
        return this.b;
    }

    public final Uri getRenderUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AdData: renderUri=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", metadata=\'");
        return j0.q(stringBuilder0, this.b, '\'');
    }
}

