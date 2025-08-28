package Xa;

import android.os.Bundle;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.CafesAndFavoriteTables;
import net.daum.android.cafe.model.FavoriteFolders;
import net.daum.android.cafe.model.hotply.BoardWithHotplys;

public final class w {
    public static final int $stable = 8;
    public final Bundle a;

    public w() {
        super();
        this.a = new Bundle();
    }

    public final B build(Class class0) {
        B b0;
        A.checkNotNullParameter(class0, "clazz");
        if(A.areEqual(class0, Cafes.class)) {
            b0 = new e();
        }
        else {
            if(A.areEqual(class0, CafesAndFavoriteTables.class)) {
                b0 = new c();
                b0.setArguments(this.a);
                return b0;
            }
            if(A.areEqual(class0, FavoriteFolders.class)) {
                b0 = new o();
            }
            else if(A.areEqual(class0, BoardWithHotplys.class)) {
                b0 = new a();
            }
            else {
                throw new IllegalStateException("NO RELEASE");
            }
        }
        b0.setArguments(this.a);
        return b0;
    }

    public final w setCafe(Cafe cafe0) {
        this.a.putSerializable("Cafe", cafe0);
        return this;
    }
}

