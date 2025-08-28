package n6;

import androidx.compose.animation.j0;

public final class a extends e {
    public final String a;
    public final String b;

    public a(String s, String s1) {
        super();
        if(s == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.a = s;
        if(s1 == null) {
            throw new NullPointerException("Null version");
        }
        this.b = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof e) {
            String s = ((e)object0).getLibraryName();
            if(this.a.equals(s)) {
                String s1 = ((e)object0).getVersion();
                return this.b.equals(s1);
            }
            return false;
        }
        return false;
    }

    @Override  // n6.e
    public String getLibraryName() {
        return this.a;
    }

    @Override  // n6.e
    public String getVersion() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LibraryVersion{libraryName=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", version=");
        return j0.r(stringBuilder0, this.b, "}");
    }
}

