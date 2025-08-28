package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;

public final class w extends y {
    public static final int $stable;
    public final OtableCategoryModel a;

    public w(OtableCategoryModel otableCategoryModel0) {
        A.checkNotNullParameter(otableCategoryModel0, "category");
        super(null);
        this.a = otableCategoryModel0;
    }

    public final OtableCategoryModel component1() {
        return this.a;
    }

    public final w copy(OtableCategoryModel otableCategoryModel0) {
        A.checkNotNullParameter(otableCategoryModel0, "category");
        return new w(otableCategoryModel0);
    }

    public static w copy$default(w w0, OtableCategoryModel otableCategoryModel0, int v, Object object0) {
        if((v & 1) != 0) {
            otableCategoryModel0 = w0.a;
        }
        return w0.copy(otableCategoryModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof w ? A.areEqual(this.a, ((w)object0).a) : false;
    }

    public final OtableCategoryModel getCategory() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Category(category=" + this.a + ")";
    }
}

