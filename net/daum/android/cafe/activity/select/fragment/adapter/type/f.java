package net.daum.android.cafe.activity.select.fragment.adapter.type;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.FavoriteTable;

public final class f extends g {
    public static final int $stable;
    public final FavoriteTable b;

    public f(FavoriteTable favoriteTable0) {
        A.checkNotNullParameter(favoriteTable0, "table");
        super(CafeAndTableSelectAdapter.ItemType.Otable, null);
        this.b = favoriteTable0;
    }

    public final FavoriteTable component1() {
        return this.b;
    }

    public final f copy(FavoriteTable favoriteTable0) {
        A.checkNotNullParameter(favoriteTable0, "table");
        return new f(favoriteTable0);
    }

    public static f copy$default(f f0, FavoriteTable favoriteTable0, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteTable0 = f0.b;
        }
        return f0.copy(favoriteTable0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final FavoriteTable getTable() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return "OtableType(table=" + this.b + ")";
    }
}

