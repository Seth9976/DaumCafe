package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.ui.contentcapture.a;
import com.kakao.adfit.ads.media.NativeAdBinder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.LatestPostModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.NativeAdPlaceholderModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel.UnknownItemModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.presentation.base.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000B\f\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "", "hasDivider", "", "<init>", "(Z)V", "getHasDivider", "()Z", "AdItem", "Notice", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$Notice;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class LatestPostItem {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "id", "", "<init>", "(J)V", "getId", "()J", "Ad", "Placeholder", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem$Ad;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem$Placeholder;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class AdItem extends LatestPostItem {
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem$Ad;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "nativeAdBinder", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "id", "", "<init>", "(Lcom/kakao/adfit/ads/media/NativeAdBinder;J)V", "getNativeAdBinder", "()Lcom/kakao/adfit/ads/media/NativeAdBinder;", "getId", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Ad extends AdItem {
            public static final int $stable = 8;
            private final long id;
            private final NativeAdBinder nativeAdBinder;

            public Ad(NativeAdBinder nativeAdBinder0, long v) {
                A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
                super(v, null);
                this.nativeAdBinder = nativeAdBinder0;
                this.id = v;
            }

            public Ad(NativeAdBinder nativeAdBinder0, long v, int v1, s s0) {
                if((v1 & 2) != 0) {
                    v = System.nanoTime();
                }
                this(nativeAdBinder0, v);
            }

            public final NativeAdBinder component1() {
                return this.nativeAdBinder;
            }

            public final long component2() {
                return this.id;
            }

            public final Ad copy(NativeAdBinder nativeAdBinder0, long v) {
                A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
                return new Ad(nativeAdBinder0, v);
            }

            public static Ad copy$default(Ad latestPostItem$AdItem$Ad0, NativeAdBinder nativeAdBinder0, long v, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    nativeAdBinder0 = latestPostItem$AdItem$Ad0.nativeAdBinder;
                }
                if((v1 & 2) != 0) {
                    v = latestPostItem$AdItem$Ad0.id;
                }
                return latestPostItem$AdItem$Ad0.copy(nativeAdBinder0, v);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                if(!(object0 instanceof Ad)) {
                    return false;
                }
                return A.areEqual(this.nativeAdBinder, ((Ad)object0).nativeAdBinder) ? this.id == ((Ad)object0).id : false;
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.LatestPostItem$AdItem
            public long getId() {
                return this.id;
            }

            public final NativeAdBinder getNativeAdBinder() {
                return this.nativeAdBinder;
            }

            @Override
            public int hashCode() {
                return Long.hashCode(this.id) + this.nativeAdBinder.hashCode() * 0x1F;
            }

            @Override
            public String toString() {
                return "Ad(nativeAdBinder=" + this.nativeAdBinder + ", id=" + this.id + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem$Placeholder;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$AdItem;", "id", "", "<init>", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Placeholder extends AdItem {
            public static final int $stable;
            private final long id;

            public Placeholder() {
                this(0L, 1, null);
            }

            public Placeholder(long v) {
                super(v, null);
                this.id = v;
            }

            public Placeholder(long v, int v1, s s0) {
                if((v1 & 1) != 0) {
                    v = System.nanoTime();
                }
                this(v);
            }

            public final long component1() {
                return this.id;
            }

            public final Placeholder copy(long v) {
                return new Placeholder(v);
            }

            public static Placeholder copy$default(Placeholder latestPostItem$AdItem$Placeholder0, long v, int v1, Object object0) {
                if((v1 & 1) != 0) {
                    v = latestPostItem$AdItem$Placeholder0.id;
                }
                return latestPostItem$AdItem$Placeholder0.copy(v);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                return object0 instanceof Placeholder ? this.id == ((Placeholder)object0).id : false;
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.LatestPostItem$AdItem
            public long getId() {
                return this.id;
            }

            @Override
            public int hashCode() {
                return Long.hashCode(this.id);
            }

            @Override
            public String toString() {
                return a.j(this.id, "Placeholder(id=", ")");
            }
        }

        public static final int $stable;
        private final long id;

        private AdItem(long v) {
            super(false, 1, null);
            this.id = v;
        }

        public AdItem(long v, s s0) {
            this(v);
        }

        public long getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001A\u0010\u0006\u001A\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(net.daum.android.cafe.v5.domain.base.a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((LatestPostItemModel)a0), b0);
        }

        public LatestPostItem from(LatestPostItemModel latestPostItemModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(latestPostItemModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            if(latestPostItemModel0 instanceof LatestPostModel) {
                PostForListModel postForListModel0 = ((LatestPostModel)latestPostItemModel0).getData();
                return LatestPost.Companion.from(postForListModel0, b0);
            }
            if(latestPostItemModel0 instanceof NativeAdPlaceholderModel) {
                return new Placeholder(0L, 1, null);
            }
            if(!(latestPostItemModel0 instanceof UnknownItemModel)) {
                throw new NoWhenBranchMatchedException();
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem$Notice;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "noticePost", "Lnet/daum/android/cafe/v5/presentation/model/NoticePost;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/NoticePost;)V", "getNoticePost", "()Lnet/daum/android/cafe/v5/presentation/model/NoticePost;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Notice extends LatestPostItem {
        public static final int $stable;
        private final NoticePost noticePost;

        public Notice(NoticePost noticePost0) {
            A.checkNotNullParameter(noticePost0, "noticePost");
            super(false, null);
            this.noticePost = noticePost0;
        }

        public final NoticePost component1() {
            return this.noticePost;
        }

        public final Notice copy(NoticePost noticePost0) {
            A.checkNotNullParameter(noticePost0, "noticePost");
            return new Notice(noticePost0);
        }

        public static Notice copy$default(Notice latestPostItem$Notice0, NoticePost noticePost0, int v, Object object0) {
            if((v & 1) != 0) {
                noticePost0 = latestPostItem$Notice0.noticePost;
            }
            return latestPostItem$Notice0.copy(noticePost0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Notice ? A.areEqual(this.noticePost, ((Notice)object0).noticePost) : false;
        }

        public final NoticePost getNoticePost() {
            return this.noticePost;
        }

        @Override
        public int hashCode() {
            return this.noticePost.hashCode();
        }

        @Override
        public String toString() {
            return "Notice(noticePost=" + this.noticePost + ")";
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean hasDivider;

    static {
        LatestPostItem.Companion = new Companion(null);
    }

    private LatestPostItem(boolean z) {
        super();
        this.hasDivider = z;
    }

    public LatestPostItem(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z, null);
    }

    public LatestPostItem(boolean z, s s0) {
        this(z);
    }

    public final boolean getHasDivider() {
        return this.hasDivider;
    }
}

