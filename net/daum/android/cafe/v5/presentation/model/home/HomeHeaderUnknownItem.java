package net.daum.android.cafe.v5.presentation.model.home;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeHeaderUnknownItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0005HÆ\u0003J\u001F\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u00052\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderUnknownItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "message", "", "isAppUpdatable", "", "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeHeaderUnknownItem implements HomeHeaderItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderUnknownItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHeaderUnknownItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderUnknownItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeHeaderUnknownItemModel)a0));
        }

        public HomeHeaderUnknownItem from(HomeHeaderUnknownItemModel homeHeaderUnknownItemModel0) {
            A.checkNotNullParameter(homeHeaderUnknownItemModel0, "model");
            return new HomeHeaderUnknownItem(homeHeaderUnknownItemModel0.getMessage(), homeHeaderUnknownItemModel0.isAppUpdatable());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean isAppUpdatable;
    private final String message;

    static {
        HomeHeaderUnknownItem.Companion = new Companion(null);
    }

    public HomeHeaderUnknownItem(String s, boolean z) {
        super();
        this.message = s;
        this.isAppUpdatable = z;
    }

    public final String component1() {
        return this.message;
    }

    public final boolean component2() {
        return this.isAppUpdatable;
    }

    public final HomeHeaderUnknownItem copy(String s, boolean z) {
        return new HomeHeaderUnknownItem(s, z);
    }

    public static HomeHeaderUnknownItem copy$default(HomeHeaderUnknownItem homeHeaderUnknownItem0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeHeaderUnknownItem0.message;
        }
        if((v & 2) != 0) {
            z = homeHeaderUnknownItem0.isAppUpdatable;
        }
        return homeHeaderUnknownItem0.copy(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHeaderUnknownItem)) {
            return false;
        }
        return A.areEqual(this.message, ((HomeHeaderUnknownItem)object0).message) ? this.isAppUpdatable == ((HomeHeaderUnknownItem)object0).isAppUpdatable : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return super.getContentType();
    }

    public final String getMessage() {
        return this.message;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.message == null ? Boolean.hashCode(this.isAppUpdatable) : Boolean.hashCode(this.isAppUpdatable) + this.message.hashCode() * 0x1F;
    }

    public final boolean isAppUpdatable() {
        return this.isAppUpdatable;
    }

    @Override
    public String toString() {
        return "HomeHeaderUnknownItem(message=" + this.message + ", isAppUpdatable=" + this.isAppUpdatable + ")";
    }
}

