package u0;

import android.content.LocusId;
import android.os.Build.VERSION;
import androidx.core.util.l;

public final class o {
    public final String a;
    public final LocusId b;

    public o(String s) {
        super();
        this.a = (String)l.checkStringNotEmpty(s, "id cannot be empty");
        if(Build.VERSION.SDK_INT >= 29) {
            this.b = n.a(s);
            return;
        }
        this.b = null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(o.class != class0) {
            return false;
        }
        String s = ((o)object0).a;
        return this.a == null ? s == null : this.a.equals(s);
    }

    public String getId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0x1F : this.a.hashCode() + 0x1F;
    }

    public LocusId toLocusId() {
        return this.b;
    }

    public static o toLocusIdCompat(LocusId locusId0) {
        l.checkNotNull(locusId0, "locusId cannot be null");
        return new o(((String)l.checkStringNotEmpty(n.b(locusId0), "id cannot be empty")));
    }

    @Override
    public String toString() {
        return "LocusIdCompat[" + (this.a.length() + "_chars") + "]";
    }
}

