package net.daum.android.cafe.model.popular;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J+\u0010\u000E\u001A\u00020\u00002\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularPages;", "Lnet/daum/android/cafe/model/RequestResult;", "categorys", "", "Lnet/daum/android/cafe/model/popular/PopularCategory;", "pages", "Lnet/daum/android/cafe/model/popular/PopularPage;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCategorys", "()Ljava/util/List;", "getPages", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularPages extends RequestResult {
    public static final int $stable = 8;
    private final List categorys;
    private final List pages;

    public PopularPages(List list0, List list1) {
        A.checkNotNullParameter(list1, "pages");
        super();
        this.categorys = list0;
        this.pages = list1;
    }

    public PopularPages(List list0, List list1, int v, s s0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        this(list0, list1);
    }

    public final List component1() {
        return this.categorys;
    }

    public final List component2() {
        return this.pages;
    }

    public final PopularPages copy(List list0, List list1) {
        A.checkNotNullParameter(list1, "pages");
        return new PopularPages(list0, list1);
    }

    public static PopularPages copy$default(PopularPages popularPages0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = popularPages0.categorys;
        }
        if((v & 2) != 0) {
            list1 = popularPages0.pages;
        }
        return popularPages0.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularPages)) {
            return false;
        }
        return A.areEqual(this.categorys, ((PopularPages)object0).categorys) ? A.areEqual(this.pages, ((PopularPages)object0).pages) : false;
    }

    public final List getCategorys() {
        return this.categorys;
    }

    public final List getPages() {
        return this.pages;
    }

    @Override
    public int hashCode() {
        return this.categorys == null ? this.pages.hashCode() : this.pages.hashCode() + this.categorys.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "PopularPages(categorys=" + this.categorys + ", pages=" + this.pages + ")";
    }
}

