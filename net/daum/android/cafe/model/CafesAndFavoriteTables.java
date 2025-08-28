package net.daum.android.cafe.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001A\u00020\u000EJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u000E2\b\u0010\u0013\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/CafesAndFavoriteTables;", "", "cafes", "Lnet/daum/android/cafe/model/Cafes;", "tables", "", "Lnet/daum/android/cafe/v5/presentation/model/FavoriteTable;", "<init>", "(Lnet/daum/android/cafe/model/Cafes;Ljava/util/List;)V", "getCafes", "()Lnet/daum/android/cafe/model/Cafes;", "getTables", "()Ljava/util/List;", "isEmpty", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafesAndFavoriteTables {
    public static final int $stable = 8;
    private final Cafes cafes;
    private final List tables;

    public CafesAndFavoriteTables(Cafes cafes0, List list0) {
        A.checkNotNullParameter(cafes0, "cafes");
        A.checkNotNullParameter(list0, "tables");
        super();
        this.cafes = cafes0;
        this.tables = list0;
    }

    public final Cafes component1() {
        return this.cafes;
    }

    public final List component2() {
        return this.tables;
    }

    public final CafesAndFavoriteTables copy(Cafes cafes0, List list0) {
        A.checkNotNullParameter(cafes0, "cafes");
        A.checkNotNullParameter(list0, "tables");
        return new CafesAndFavoriteTables(cafes0, list0);
    }

    public static CafesAndFavoriteTables copy$default(CafesAndFavoriteTables cafesAndFavoriteTables0, Cafes cafes0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            cafes0 = cafesAndFavoriteTables0.cafes;
        }
        if((v & 2) != 0) {
            list0 = cafesAndFavoriteTables0.tables;
        }
        return cafesAndFavoriteTables0.copy(cafes0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafesAndFavoriteTables)) {
            return false;
        }
        return A.areEqual(this.cafes, ((CafesAndFavoriteTables)object0).cafes) ? A.areEqual(this.tables, ((CafesAndFavoriteTables)object0).tables) : false;
    }

    public final Cafes getCafes() {
        return this.cafes;
    }

    public final List getTables() {
        return this.tables;
    }

    @Override
    public int hashCode() {
        return this.tables.hashCode() + this.cafes.hashCode() * 0x1F;
    }

    // 去混淆评级： 低(20)
    public final boolean isEmpty() {
        return this.cafes.getList().isEmpty() && this.tables.isEmpty();
    }

    @Override
    public String toString() {
        return "CafesAndFavoriteTables(cafes=" + this.cafes + ", tables=" + this.tables + ")";
    }
}

