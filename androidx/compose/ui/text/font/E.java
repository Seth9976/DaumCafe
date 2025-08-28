package androidx.compose.ui.text.font;

import Z7.B;

public final class e implements d0 {
    public static final int $stable;
    public final int a;

    public e(int v) {
        super();
        this.a = v;
    }

    public final e copy(int v) {
        return new e(v);
    }

    public static e copy$default(e e0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = e0.a;
        }
        return e0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a : false;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.d0
    public t interceptFontFamily(t t0) {
        return d0.super.interceptFontFamily(t0);
    }

    @Override  // androidx.compose.ui.text.font.d0
    public int interceptFontStyle-T2F_aPo(int v) {
        return d0.super.interceptFontStyle-T2F_aPo(v);
    }

    @Override  // androidx.compose.ui.text.font.d0
    public int interceptFontSynthesis-Mscr08Y(int v) {
        return d0.super.interceptFontSynthesis-Mscr08Y(v);
    }

    @Override  // androidx.compose.ui.text.font.d0
    public T interceptFontWeight(T t0) {
        return this.a == 0 || this.a == 0x7FFFFFFF ? t0 : new T(B.coerceIn(t0.getWeight() + this.a, 1, 1000));
    }

    @Override
    public String toString() {
        return B.e.r(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.a, ')');
    }
}

