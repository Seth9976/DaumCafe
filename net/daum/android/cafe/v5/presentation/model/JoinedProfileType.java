package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "Landroid/os/Parcelable;", "<init>", "()V", "NotLoggedIn", "Public", "Certified", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$Certified;", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$NotLoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$Public;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class JoinedProfileType implements Parcelable {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$Certified;", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "profileId", "", "<init>", "(Ljava/lang/String;)V", "getProfileId", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Certified extends JoinedProfileType {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class Creator implements Parcelable.Creator {
            public Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final Certified createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new Certified(parcel0.readString());
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final Certified[] newArray(int v) {
                return new Certified[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        private final String profileId;

        static {
            Certified.CREATOR = new Creator();
            Certified.$stable = 8;
        }

        public Certified(String s) {
            A.checkNotNullParameter(s, "profileId");
            super(null);
            this.profileId = s;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeString(this.profileId);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005J\u0016\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u0005¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$NotLoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NotLoggedIn extends JoinedProfileType {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.JoinedProfileType.NotLoggedIn.Creator implements Parcelable.Creator {
            public net.daum.android.cafe.v5.presentation.model.JoinedProfileType.NotLoggedIn.Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final NotLoggedIn createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                parcel0.readInt();
                return NotLoggedIn.INSTANCE;
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final NotLoggedIn[] newArray(int v) {
                return new NotLoggedIn[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public static final NotLoggedIn INSTANCE;

        static {
            NotLoggedIn.INSTANCE = new NotLoggedIn();
            NotLoggedIn.CREATOR = new net.daum.android.cafe.v5.presentation.model.JoinedProfileType.NotLoggedIn.Creator();
            NotLoggedIn.$stable = 8;
        }

        private NotLoggedIn() {
            super(null);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005J\u0016\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u0005¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$Public;", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Public extends JoinedProfileType {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Public.Creator implements Parcelable.Creator {
            public net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Public.Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final Public createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                parcel0.readInt();
                return Public.INSTANCE;
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final Public[] newArray(int v) {
                return new Public[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public static final Public INSTANCE;

        static {
            Public.INSTANCE = new Public();
            Public.CREATOR = new net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Public.Creator();
            Public.$stable = 8;
        }

        private Public() {
            super(null);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeInt(1);
        }
    }

    public static final int $stable;

    private JoinedProfileType() {
        super();
    }

    public JoinedProfileType(s s0) {
        this();
    }
}

