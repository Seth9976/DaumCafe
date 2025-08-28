package U3;

import j4.Y;

public final class e {
    public final String id;
    public final String schemeIdUri;
    public final String value;

    public e(String s, String s1, String s2) {
        super();
        this.schemeIdUri = s;
        this.value = s1;
        this.id = s2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return e.class == class0 && (Y.areEqual(this.schemeIdUri, ((e)object0).schemeIdUri) && Y.areEqual(this.value, ((e)object0).value) && Y.areEqual(this.id, ((e)object0).id));
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = this.schemeIdUri.hashCode();
        int v1 = 0;
        int v2 = this.value == null ? 0 : this.value.hashCode();
        String s = this.id;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }
}

