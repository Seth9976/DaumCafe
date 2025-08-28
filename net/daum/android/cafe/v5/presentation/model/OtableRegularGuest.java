package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableRegularGuestModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J;\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\t\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000F¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableRegularGuest;", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "rank", "", "name", "", "totalPostCount", "totalCommentCount", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;JLjava/lang/String;JJ)V", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getRank", "()J", "getName", "()Ljava/lang/String;", "getTotalPostCount", "getTotalCommentCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRegularGuest {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableRegularGuest$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableRegularGuestModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableRegularGuest;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableRegularGuestModel)a0));
        }

        public OtableRegularGuest from(OtableRegularGuestModel otableRegularGuestModel0) {
            A.checkNotNullParameter(otableRegularGuestModel0, "model");
            return new OtableRegularGuest(new OcafeImage(otableRegularGuestModel0.getImageUrl()), otableRegularGuestModel0.getRank(), otableRegularGuestModel0.getName(), otableRegularGuestModel0.getTotalPostCount(), otableRegularGuestModel0.getTotalCommentCount());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OcafeImage image;
    private final String name;
    private final long rank;
    private final long totalCommentCount;
    private final long totalPostCount;

    static {
        OtableRegularGuest.Companion = new Companion(null);
        OtableRegularGuest.$stable = 8;
    }

    public OtableRegularGuest(OcafeImage ocafeImage0, long v, String s, long v1, long v2) {
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s, "name");
        super();
        this.image = ocafeImage0;
        this.rank = v;
        this.name = s;
        this.totalPostCount = v1;
        this.totalCommentCount = v2;
    }

    public final OcafeImage component1() {
        return this.image;
    }

    public final long component2() {
        return this.rank;
    }

    public final String component3() {
        return this.name;
    }

    public final long component4() {
        return this.totalPostCount;
    }

    public final long component5() {
        return this.totalCommentCount;
    }

    public final OtableRegularGuest copy(OcafeImage ocafeImage0, long v, String s, long v1, long v2) {
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s, "name");
        return new OtableRegularGuest(ocafeImage0, v, s, v1, v2);
    }

    public static OtableRegularGuest copy$default(OtableRegularGuest otableRegularGuest0, OcafeImage ocafeImage0, long v, String s, long v1, long v2, int v3, Object object0) {
        OcafeImage ocafeImage1 = (v3 & 1) == 0 ? ocafeImage0 : otableRegularGuest0.image;
        long v4 = (v3 & 2) == 0 ? v : otableRegularGuest0.rank;
        String s1 = (v3 & 4) == 0 ? s : otableRegularGuest0.name;
        long v5 = (v3 & 8) == 0 ? v1 : otableRegularGuest0.totalPostCount;
        return (v3 & 16) == 0 ? otableRegularGuest0.copy(ocafeImage1, v4, s1, v5, v2) : otableRegularGuest0.copy(ocafeImage1, v4, s1, v5, otableRegularGuest0.totalCommentCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRegularGuest)) {
            return false;
        }
        if(!A.areEqual(this.image, ((OtableRegularGuest)object0).image)) {
            return false;
        }
        if(this.rank != ((OtableRegularGuest)object0).rank) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableRegularGuest)object0).name)) {
            return false;
        }
        return this.totalPostCount == ((OtableRegularGuest)object0).totalPostCount ? this.totalCommentCount == ((OtableRegularGuest)object0).totalCommentCount : false;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final long getRank() {
        return this.rank;
    }

    public final long getTotalCommentCount() {
        return this.totalCommentCount;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.totalCommentCount) + androidx.compose.ui.contentcapture.a.c(j0.e(androidx.compose.ui.contentcapture.a.c(this.image.hashCode() * 0x1F, 0x1F, this.rank), 0x1F, this.name), 0x1F, this.totalPostCount);
    }

    @Override
    public String toString() {
        return "OtableRegularGuest(image=" + this.image + ", rank=" + this.rank + ", name=" + this.name + ", totalPostCount=" + this.totalPostCount + ", totalCommentCount=" + this.totalCommentCount + ")";
    }
}

