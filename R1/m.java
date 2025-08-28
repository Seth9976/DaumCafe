package r1;

import android.text.TextUtils;
import androidx.core.util.f;

public abstract class m implements k {
    public final String a;
    public final int b;
    public final int c;

    public m(String s, int v, int v1) {
        super();
        this.a = s;
        this.b = v;
        this.c = v1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        return this.b < 0 || ((m)object0).b < 0 ? TextUtils.equals(this.a, ((m)object0).a) && this.c == ((m)object0).c : TextUtils.equals(this.a, ((m)object0).a) && this.b == ((m)object0).b && this.c == ((m)object0).c;
    }

    @Override  // r1.k
    public String getPackageName() {
        return this.a;
    }

    @Override  // r1.k
    public int getPid() {
        return this.b;
    }

    @Override  // r1.k
    public int getUid() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return f.hash(new Object[]{this.a, this.c});
    }
}

