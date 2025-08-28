package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "LatestPostModel", "NativeAdPlaceholderModel", "UnknownItemModel", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$LatestPostModel;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$NativeAdPlaceholderModel;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$UnknownItemModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class LatestPostItemModel implements a {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$LatestPostModel;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "data", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/PostForListModel;)V", "getData", "()Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LatestPostModel extends LatestPostItemModel {
        public static final int $stable = 8;
        private final PostForListModel data;

        public LatestPostModel(PostForListModel postForListModel0) {
            A.checkNotNullParameter(postForListModel0, "data");
            super(null);
            this.data = postForListModel0;
        }

        public final PostForListModel component1() {
            return this.data;
        }

        public final LatestPostModel copy(PostForListModel postForListModel0) {
            A.checkNotNullParameter(postForListModel0, "data");
            return new LatestPostModel(postForListModel0);
        }

        public static LatestPostModel copy$default(LatestPostModel latestPostItemModel$LatestPostModel0, PostForListModel postForListModel0, int v, Object object0) {
            if((v & 1) != 0) {
                postForListModel0 = latestPostItemModel$LatestPostModel0.data;
            }
            return latestPostItemModel$LatestPostModel0.copy(postForListModel0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof LatestPostModel ? A.areEqual(this.data, ((LatestPostModel)object0).data) : false;
        }

        public final PostForListModel getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data.hashCode();
        }

        @Override
        public String toString() {
            return "LatestPostModel(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$NativeAdPlaceholderModel;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NativeAdPlaceholderModel extends LatestPostItemModel {
        public static final int $stable;
        public static final NativeAdPlaceholderModel INSTANCE;

        static {
            NativeAdPlaceholderModel.INSTANCE = new NativeAdPlaceholderModel();
        }

        private NativeAdPlaceholderModel() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel$UnknownItemModel;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UnknownItemModel extends LatestPostItemModel {
        public static final int $stable;
        public static final UnknownItemModel INSTANCE;

        static {
            UnknownItemModel.INSTANCE = new UnknownItemModel();
        }

        private UnknownItemModel() {
            super(null);
        }
    }

    public static final int $stable;

    private LatestPostItemModel() {
        super();
    }

    public LatestPostItemModel(s s0) {
        this();
    }
}

