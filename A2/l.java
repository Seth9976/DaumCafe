package a2;

public final class l extends q {
    public final boolean a;

    public l(boolean z) {
        super(0);
        this.a = z;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? this.a == ((l)object0).a : false;
    }

    @Override
    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override
    public final String toString() {
        return "SaveAllPhoto(generateBitmap=" + this.a + ")";
    }
}

