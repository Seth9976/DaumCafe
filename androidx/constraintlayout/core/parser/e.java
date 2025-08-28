package androidx.constraintlayout.core.parser;

public final class e extends c {
    public float g;

    public e(float f) {
        super(null);
        this.g = f;
    }

    public e(char[] arr_c) {
        super(arr_c);
        this.g = NaNf;
    }

    public static c allocate(char[] arr_c) {
        return new e(arr_c);
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 instanceof e) {
            float f = this.getFloat();
            float f1 = ((e)object0).getFloat();
            return !Float.isNaN(f) || !Float.isNaN(f1) ? f == f1 : true;
        }
        return false;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public float getFloat() {
        if(Float.isNaN(this.g) && this.hasContent()) {
            this.g = Float.parseFloat(this.content());
        }
        return this.g;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public int getInt() {
        if(Float.isNaN(this.g) && this.hasContent()) {
            this.g = (float)Integer.parseInt(this.content());
        }
        return (int)this.g;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public int hashCode() {
        int v = super.hashCode();
        return this.g == 0.0f ? v * 0x1F : v * 0x1F + Float.floatToIntBits(this.g);
    }

    public boolean isInt() {
        float f = this.getFloat();
        return ((float)(((int)f))) == f;
    }

    public void putValue(float f) {
        this.g = f;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toFormattedJSON(int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        c.a(v, stringBuilder0);
        float f = this.getFloat();
        if(((float)(((int)f))) == f) {
            stringBuilder0.append(((int)f));
            return stringBuilder0.toString();
        }
        stringBuilder0.append(f);
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public final String toJSON() {
        float f = this.getFloat();
        return Float.compare(((int)f), f) == 0 ? "" + ((int)f) : "" + f;
    }
}

