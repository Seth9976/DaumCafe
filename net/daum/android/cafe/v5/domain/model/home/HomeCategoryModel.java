package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "id", "", "name", "", "type", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getType", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryModel implements a {
    public static final int $stable;
    private final long id;
    private final String name;
    private final HomeCategoryTypeModel type;

    public HomeCategoryModel(long v, String s, HomeCategoryTypeModel homeCategoryTypeModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(homeCategoryTypeModel0, "type");
        super();
        this.id = v;
        this.name = s;
        this.type = homeCategoryTypeModel0;
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final HomeCategoryTypeModel component3() {
        return this.type;
    }

    public final HomeCategoryModel copy(long v, String s, HomeCategoryTypeModel homeCategoryTypeModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(homeCategoryTypeModel0, "type");
        return new HomeCategoryModel(v, s, homeCategoryTypeModel0);
    }

    public static HomeCategoryModel copy$default(HomeCategoryModel homeCategoryModel0, long v, String s, HomeCategoryTypeModel homeCategoryTypeModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeCategoryModel0.id;
        }
        if((v1 & 2) != 0) {
            s = homeCategoryModel0.name;
        }
        if((v1 & 4) != 0) {
            homeCategoryTypeModel0 = homeCategoryModel0.type;
        }
        return homeCategoryModel0.copy(v, s, homeCategoryTypeModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryModel)) {
            return false;
        }
        if(this.id != ((HomeCategoryModel)object0).id) {
            return false;
        }
        return A.areEqual(this.name, ((HomeCategoryModel)object0).name) ? this.type == ((HomeCategoryModel)object0).type : false;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final HomeCategoryTypeModel getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() + j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.name);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeCategoryModel(id=", this.id, ", name=", this.name);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

