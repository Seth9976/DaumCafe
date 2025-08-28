package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001B\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\r\u001A\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000E\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeTopImageAndItemsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "topImage", "Lnet/daum/android/cafe/v5/domain/model/OcafeTopImageModel;", "homeItems", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OcafeTopImageModel;Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;)V", "getTopImage", "()Lnet/daum/android/cafe/v5/domain/model/OcafeTopImageModel;", "getHomeItems", "()Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeTopImageAndItemsModel implements a {
    public static final int $stable = 8;
    private final OcafeMainHomeItemListModel homeItems;
    private final OcafeTopImageModel topImage;

    public OcafeTopImageAndItemsModel(OcafeTopImageModel ocafeTopImageModel0, OcafeMainHomeItemListModel ocafeMainHomeItemListModel0) {
        super();
        this.topImage = ocafeTopImageModel0;
        this.homeItems = ocafeMainHomeItemListModel0;
    }

    public final OcafeTopImageModel component1() {
        return this.topImage;
    }

    public final OcafeMainHomeItemListModel component2() {
        return this.homeItems;
    }

    public final OcafeTopImageAndItemsModel copy(OcafeTopImageModel ocafeTopImageModel0, OcafeMainHomeItemListModel ocafeMainHomeItemListModel0) {
        return new OcafeTopImageAndItemsModel(ocafeTopImageModel0, ocafeMainHomeItemListModel0);
    }

    public static OcafeTopImageAndItemsModel copy$default(OcafeTopImageAndItemsModel ocafeTopImageAndItemsModel0, OcafeTopImageModel ocafeTopImageModel0, OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeTopImageModel0 = ocafeTopImageAndItemsModel0.topImage;
        }
        if((v & 2) != 0) {
            ocafeMainHomeItemListModel0 = ocafeTopImageAndItemsModel0.homeItems;
        }
        return ocafeTopImageAndItemsModel0.copy(ocafeTopImageModel0, ocafeMainHomeItemListModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeTopImageAndItemsModel)) {
            return false;
        }
        return A.areEqual(this.topImage, ((OcafeTopImageAndItemsModel)object0).topImage) ? A.areEqual(this.homeItems, ((OcafeTopImageAndItemsModel)object0).homeItems) : false;
    }

    public final OcafeMainHomeItemListModel getHomeItems() {
        return this.homeItems;
    }

    public final OcafeTopImageModel getTopImage() {
        return this.topImage;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.topImage == null ? 0 : this.topImage.hashCode();
        OcafeMainHomeItemListModel ocafeMainHomeItemListModel0 = this.homeItems;
        if(ocafeMainHomeItemListModel0 != null) {
            v = ocafeMainHomeItemListModel0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "OcafeTopImageAndItemsModel(topImage=" + this.topImage + ", homeItems=" + this.homeItems + ")";
    }
}

