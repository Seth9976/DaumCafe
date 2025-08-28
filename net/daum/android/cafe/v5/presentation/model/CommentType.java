package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CommentTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u000E2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000EB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001A\u00020\bJ\u0016\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\bj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CommentType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "COMMENT", "REPLY", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentType extends Enum implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CommentType$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "Lnet/daum/android/cafe/v5/presentation/model/CommentType;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[CommentTypeModel.values().length];
                try {
                    arr_v[CommentTypeModel.COMMENT.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[CommentTypeModel.REPLY.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((CommentTypeModel)a0));
        }

        public CommentType from(CommentTypeModel commentTypeModel0) {
            A.checkNotNullParameter(commentTypeModel0, "model");
            switch(WhenMappings.$EnumSwitchMapping$0[commentTypeModel0.ordinal()]) {
                case 1: {
                    return CommentType.COMMENT;
                }
                case 2: {
                    return CommentType.REPLY;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CommentType createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return CommentType.valueOf(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final CommentType[] newArray(int v) {
            return new CommentType[v];
        }
    }

    private static final kotlin.enums.a $ENTRIES;
    private static final CommentType[] $VALUES;
    public static final enum CommentType COMMENT;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final enum CommentType REPLY;

    private static final CommentType[] $values() [...] // Inlined contents

    static {
        CommentType.COMMENT = new CommentType("COMMENT", 0);
        CommentType.REPLY = new CommentType("REPLY", 1);
        CommentType[] arr_commentType = {CommentType.COMMENT, CommentType.REPLY};
        CommentType.$VALUES = arr_commentType;
        A.checkNotNullParameter(arr_commentType, "entries");
        CommentType.$ENTRIES = new EnumEntriesList(arr_commentType);
        CommentType.Companion = new Companion(null);
        CommentType.CREATOR = new Creator();
    }

    private CommentType(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static kotlin.enums.a getEntries() {
        return CommentType.$ENTRIES;
    }

    public static CommentType valueOf(String s) {
        return (CommentType)Enum.valueOf(CommentType.class, s);
    }

    public static CommentType[] values() {
        return (CommentType[])CommentType.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

