package c1;

import android.content.res.ColorStateList;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable = 8;
    public final ColorStateList a;
    public final ColorStateList b;

    public e(ColorStateList colorStateList0, ColorStateList colorStateList1) {
        super();
        this.a = colorStateList0;
        this.b = colorStateList1;
    }

    public final ColorStateList component1() {
        return this.a;
    }

    public final ColorStateList component2() {
        return this.b;
    }

    public final e copy(ColorStateList colorStateList0, ColorStateList colorStateList1) {
        return new e(colorStateList0, colorStateList1);
    }

    public static e copy$default(e e0, ColorStateList colorStateList0, ColorStateList colorStateList1, int v, Object object0) {
        if((v & 1) != 0) {
            colorStateList0 = e0.a;
        }
        if((v & 2) != 0) {
            colorStateList1 = e0.b;
        }
        return e0.copy(colorStateList0, colorStateList1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    public final ColorStateList getDay() {
        return this.a;
    }

    public final ColorStateList getNight() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "DayNightColorStateList(day=" + this.a + ", night=" + this.b + ')';
    }
}

