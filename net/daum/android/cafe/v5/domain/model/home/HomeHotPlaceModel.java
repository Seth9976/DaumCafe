package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpName", "", "grpCode", "articles", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceArticleModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGrpName", "()Ljava/lang/String;", "getGrpCode", "getArticles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeHotPlaceModel implements a {
    public static final int $stable = 8;
    private final List articles;
    private final String grpCode;
    private final String grpName;

    public HomeHotPlaceModel(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "grpName");
        A.checkNotNullParameter(s1, "grpCode");
        A.checkNotNullParameter(list0, "articles");
        super();
        this.grpName = s;
        this.grpCode = s1;
        this.articles = list0;
    }

    public final String component1() {
        return this.grpName;
    }

    public final String component2() {
        return this.grpCode;
    }

    public final List component3() {
        return this.articles;
    }

    public final HomeHotPlaceModel copy(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "grpName");
        A.checkNotNullParameter(s1, "grpCode");
        A.checkNotNullParameter(list0, "articles");
        return new HomeHotPlaceModel(s, s1, list0);
    }

    public static HomeHotPlaceModel copy$default(HomeHotPlaceModel homeHotPlaceModel0, String s, String s1, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeHotPlaceModel0.grpName;
        }
        if((v & 2) != 0) {
            s1 = homeHotPlaceModel0.grpCode;
        }
        if((v & 4) != 0) {
            list0 = homeHotPlaceModel0.articles;
        }
        return homeHotPlaceModel0.copy(s, s1, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHotPlaceModel)) {
            return false;
        }
        if(!A.areEqual(this.grpName, ((HomeHotPlaceModel)object0).grpName)) {
            return false;
        }
        return A.areEqual(this.grpCode, ((HomeHotPlaceModel)object0).grpCode) ? A.areEqual(this.articles, ((HomeHotPlaceModel)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    public final String getGrpCode() {
        return this.grpCode;
    }

    public final String getGrpName() {
        return this.grpName;
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode() + j0.e(this.grpName.hashCode() * 0x1F, 0x1F, this.grpCode);
    }

    @Override
    public String toString() {
        return d.d(androidx.compose.ui.contentcapture.a.w("HomeHotPlaceModel(grpName=", this.grpName, ", grpCode=", this.grpCode, ", articles="), this.articles, ")");
    }
}

