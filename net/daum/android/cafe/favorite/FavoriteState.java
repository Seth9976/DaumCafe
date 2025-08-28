package net.daum.android.cafe.favorite;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \f2\u00020\u0001:\u0003\n\u000B\fJ\u0010\u0010\u0002\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0004H\u0016J\b\u0010\u0005\u001A\u00020\u0000H&J\b\u0010\u0006\u001A\u00020\u0000H&J\b\u0010\u0007\u001A\u00020\bH\u0016J\b\u0010\t\u001A\u00020\bH\u0016\u0082\u0001\u0002\r\u000E¨\u0006\u000FÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteState;", "Landroid/os/Parcelable;", "afterToggle", "toggleType", "Lnet/daum/android/cafe/favorite/FavoriteToggleType;", "afterToggleFavorite", "afterToggleSubscribe", "isSubscribed", "", "isFavorite", "None", "Favorite", "Companion", "Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;", "Lnet/daum/android/cafe/favorite/FavoriteState$None;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface FavoriteState extends Parcelable {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;", "Lnet/daum/android/cafe/favorite/FavoriteState;", "<init>", "()V", "Subscribed", "UnSubscribed", "Lnet/daum/android/cafe/favorite/FavoriteState$Favorite$Subscribed;", "Lnet/daum/android/cafe/favorite/FavoriteState$Favorite$UnSubscribed;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class Favorite implements FavoriteState {
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\b\u0010\u0006\u001A\u00020\u0005H\u0016J\u0006\u0010\u0007\u001A\u00020\bJ\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\bHÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\u0016\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\b¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteState$Favorite$Subscribed;", "Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;", "<init>", "()V", "afterToggleFavorite", "Lnet/daum/android/cafe/favorite/FavoriteState;", "afterToggleSubscribe", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Subscribed extends Favorite {
            public static final int $stable;
            public static final Parcelable.Creator CREATOR;
            public static final Subscribed INSTANCE;

            static {
                Subscribed.INSTANCE = new Subscribed(null);  // 初始化器: Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;-><init>(Lkotlin/jvm/internal/s;)V
                Subscribed.CREATOR = new z();
                Subscribed.$stable = 8;
            }

            @Override  // net.daum.android.cafe.favorite.FavoriteState$Favorite
            public FavoriteState afterToggleFavorite() {
                return None.INSTANCE;
            }

            @Override  // net.daum.android.cafe.favorite.FavoriteState$Favorite
            public FavoriteState afterToggleSubscribe() {
                return UnSubscribed.INSTANCE;
            }

            @Override  // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            // 去混淆评级： 低(20)
            @Override
            public boolean equals(Object object0) {
                return this == object0 ? true : object0 instanceof Subscribed;
            }

            @Override
            public int hashCode() {
                return 0xF6F8D3EB;
            }

            @Override
            public String toString() {
                return "Subscribed";
            }

            @Override  // android.os.Parcelable
            public final void writeToParcel(Parcel parcel0, int v) {
                A.checkNotNullParameter(parcel0, "dest");
                parcel0.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H\u0016J\b\u0010\u0006\u001A\u00020\u0005H\u0016J\u0006\u0010\u0007\u001A\u00020\bJ\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\bHÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\u0016\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\b¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteState$Favorite$UnSubscribed;", "Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;", "<init>", "()V", "afterToggleFavorite", "Lnet/daum/android/cafe/favorite/FavoriteState;", "afterToggleSubscribe", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class UnSubscribed extends Favorite {
            public static final int $stable;
            public static final Parcelable.Creator CREATOR;
            public static final UnSubscribed INSTANCE;

            static {
                UnSubscribed.INSTANCE = new UnSubscribed(null);  // 初始化器: Lnet/daum/android/cafe/favorite/FavoriteState$Favorite;-><init>(Lkotlin/jvm/internal/s;)V
                UnSubscribed.CREATOR = new net.daum.android.cafe.favorite.A();
                UnSubscribed.$stable = 8;
            }

            @Override  // net.daum.android.cafe.favorite.FavoriteState$Favorite
            public FavoriteState afterToggleFavorite() {
                return None.INSTANCE;
            }

            @Override  // net.daum.android.cafe.favorite.FavoriteState$Favorite
            public FavoriteState afterToggleSubscribe() {
                return Subscribed.INSTANCE;
            }

            @Override  // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            // 去混淆评级： 低(20)
            @Override
            public boolean equals(Object object0) {
                return this == object0 ? true : object0 instanceof UnSubscribed;
            }

            @Override
            public int hashCode() {
                return 0xB51C7324;
            }

            @Override
            public String toString() {
                return "UnSubscribed";
            }

            @Override  // android.os.Parcelable
            public final void writeToParcel(Parcel parcel0, int v) {
                A.checkNotNullParameter(parcel0, "dest");
                parcel0.writeInt(1);
            }
        }

        public static final int $stable;

        public Favorite(s s0) {
            super();
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public FavoriteState afterToggle(FavoriteToggleType favoriteToggleType0) {
            return FavoriteState.super.afterToggle(favoriteToggleType0);
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public abstract FavoriteState afterToggleFavorite();

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public abstract FavoriteState afterToggleSubscribe();

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public boolean isFavorite() {
            return FavoriteState.super.isFavorite();
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public boolean isSubscribed() {
            return FavoriteState.super.isSubscribed();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0001H\u0016J\b\u0010\u0005\u001A\u00020\u0001H\u0016J\u0006\u0010\u0006\u001A\u00020\u0007J\u0013\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BHÖ\u0003J\t\u0010\f\u001A\u00020\u0007HÖ\u0001J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\u0016\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\u0007¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteState$None;", "Lnet/daum/android/cafe/favorite/FavoriteState;", "<init>", "()V", "afterToggleFavorite", "afterToggleSubscribe", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class None implements FavoriteState {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public static final None INSTANCE;

        static {
            None.INSTANCE = new None();  // 初始化器: Ljava/lang/Object;-><init>()V
            None.CREATOR = new B();
            None.$stable = 8;
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public FavoriteState afterToggle(FavoriteToggleType favoriteToggleType0) {
            return FavoriteState.super.afterToggle(favoriteToggleType0);
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public FavoriteState afterToggleFavorite() {
            return UnSubscribed.INSTANCE;
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public FavoriteState afterToggleSubscribe() {
            return Subscribed.INSTANCE;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof None;
        }

        @Override
        public int hashCode() {
            return 0x8DB01D39;
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public boolean isFavorite() {
            return FavoriteState.super.isFavorite();
        }

        @Override  // net.daum.android.cafe.favorite.FavoriteState
        public boolean isSubscribed() {
            return FavoriteState.super.isSubscribed();
        }

        @Override
        public String toString() {
            return "None";
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeInt(1);
        }
    }

    public static final y Companion;

    static {
        FavoriteState.Companion = y.a;
    }

    static FavoriteState access$afterToggle$jd(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0) {
        return favoriteState0.super.afterToggle(favoriteToggleType0);
    }

    static boolean access$isFavorite$jd(FavoriteState favoriteState0) {
        return favoriteState0.super.isFavorite();
    }

    static boolean access$isSubscribed$jd(FavoriteState favoriteState0) {
        return favoriteState0.super.isSubscribed();
    }

    default FavoriteState afterToggle(FavoriteToggleType favoriteToggleType0) {
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        switch(C.$EnumSwitchMapping$0[favoriteToggleType0.ordinal()]) {
            case 1: {
                return this.afterToggleFavorite();
            }
            case 2: {
                return this.afterToggleSubscribe();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    FavoriteState afterToggleFavorite();

    FavoriteState afterToggleSubscribe();

    default boolean isFavorite() {
        return this instanceof Favorite;
    }

    default boolean isSubscribed() {
        return A.areEqual(this, Subscribed.INSTANCE);
    }
}

