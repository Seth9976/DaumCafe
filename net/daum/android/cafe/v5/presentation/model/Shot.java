package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Shot;", "Landroid/os/Parcelable;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "User", "Normal", "Lnet/daum/android/cafe/v5/presentation/model/Shot$Normal;", "Lnet/daum/android/cafe/v5/presentation/model/Shot$User;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class Shot implements Parcelable {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\tR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Shot$Normal;", "Lnet/daum/android/cafe/v5/presentation/model/Shot;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Normal extends Shot {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class Creator implements Parcelable.Creator {
            public Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final Normal createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new Normal(parcel0.readString());
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final Normal[] newArray(int v) {
                return new Normal[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        private final String name;

        static {
            Normal.CREATOR = new Creator();
            Normal.$stable = 8;
        }

        public Normal(String s) {
            A.checkNotNullParameter(s, "name");
            super(s, null);
            this.name = s;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.Shot
        public String getName() {
            return this.name;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeString(this.name);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\tR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Shot$User;", "Lnet/daum/android/cafe/v5/presentation/model/Shot;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class User extends Shot {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.Shot.User.Creator implements Parcelable.Creator {
            public net.daum.android.cafe.v5.presentation.model.Shot.User.Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final User createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                return new User(parcel0.readString());
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final User[] newArray(int v) {
                return new User[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        private final String name;

        static {
            User.CREATOR = new net.daum.android.cafe.v5.presentation.model.Shot.User.Creator();
            User.$stable = 8;
        }

        public User(String s) {
            A.checkNotNullParameter(s, "name");
            super(s, null);
            this.name = s;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.Shot
        public String getName() {
            return this.name;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeString(this.name);
        }
    }

    public static final int $stable;
    private final String name;

    private Shot(String s) {
        super();
        this.name = s;
    }

    public Shot(String s, s s1) {
        this(s);
    }

    public String getName() {
        return this.name;
    }
}

