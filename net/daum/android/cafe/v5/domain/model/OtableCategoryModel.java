package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCategoryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "id", "", "name", "", "categoryType", "Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCategoryType", "()Lnet/daum/android/cafe/v5/domain/model/CategoryTypeModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCategoryModel implements a {
    public static final int $stable;
    private final CategoryTypeModel categoryType;
    private final int id;
    private final String name;

    public OtableCategoryModel(int v, String s, CategoryTypeModel categoryTypeModel0) {
        A.checkNotNullParameter(s, "name");
        super();
        this.id = v;
        this.name = s;
        this.categoryType = categoryTypeModel0;
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final CategoryTypeModel component3() {
        return this.categoryType;
    }

    public final OtableCategoryModel copy(int v, String s, CategoryTypeModel categoryTypeModel0) {
        A.checkNotNullParameter(s, "name");
        return new OtableCategoryModel(v, s, categoryTypeModel0);
    }

    public static OtableCategoryModel copy$default(OtableCategoryModel otableCategoryModel0, int v, String s, CategoryTypeModel categoryTypeModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableCategoryModel0.id;
        }
        if((v1 & 2) != 0) {
            s = otableCategoryModel0.name;
        }
        if((v1 & 4) != 0) {
            categoryTypeModel0 = otableCategoryModel0.categoryType;
        }
        return otableCategoryModel0.copy(v, s, categoryTypeModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCategoryModel)) {
            return false;
        }
        if(this.id != ((OtableCategoryModel)object0).id) {
            return false;
        }
        return A.areEqual(this.name, ((OtableCategoryModel)object0).name) ? this.categoryType == ((OtableCategoryModel)object0).categoryType : false;
    }

    public final CategoryTypeModel getCategoryType() {
        return this.categoryType;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
        int v = j0.e(this.id * 0x1F, 0x1F, this.name);
        return this.categoryType == null ? v : v + this.categoryType.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("OtableCategoryModel(id=", this.id, ", name=", this.name, ", categoryType=");
        stringBuilder0.append(this.categoryType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

