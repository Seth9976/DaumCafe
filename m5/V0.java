package M5;

import androidx.compose.animation.j0;

public final class v0 extends v1 {
    public final String a;
    public final String b;

    public v0(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof v1) {
            String s = ((v1)object0).getRolloutId();
            if(this.a.equals(s)) {
                String s1 = ((v1)object0).getVariantId();
                return this.b.equals(s1);
            }
            return false;
        }
        return false;
    }

    @Override  // M5.v1
    public String getRolloutId() {
        return this.a;
    }

    @Override  // M5.v1
    public String getVariantId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RolloutVariant{rolloutId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", variantId=");
        return j0.r(stringBuilder0, this.b, "}");
    }
}

