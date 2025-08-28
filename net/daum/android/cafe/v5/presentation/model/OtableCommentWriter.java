package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0001\u001DB\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\bHÆ\u0003J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter;", "", "profileId", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "nickname", "suspendStatus", "Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;)V", "getProfileId", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getNickname", "getSuspendStatus", "()Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentWriter {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableCommentWriterModel)a0));
        }

        public OtableCommentWriter from(OtableCommentWriterModel otableCommentWriterModel0) {
            Object object0 = null;
            A.checkNotNullParameter(otableCommentWriterModel0, "model");
            String s = otableCommentWriterModel0.getProfileId();
            OcafeImage ocafeImage0 = new OcafeImage(otableCommentWriterModel0.getImageUrl());
            String s1 = otableCommentWriterModel0.getNickname();
            for(Object object1: WriterSuspendStatus.getEntries()) {
                if(A.areEqual(((WriterSuspendStatus)object1).name(), otableCommentWriterModel0.getSuspendStatus())) {
                    object0 = object1;
                    break;
                }
            }
            WriterSuspendStatus writerSuspendStatus0 = (WriterSuspendStatus)object0;
            if(writerSuspendStatus0 == null) {
                writerSuspendStatus0 = WriterSuspendStatus.NORMAL;
            }
            return new OtableCommentWriter(s, ocafeImage0, s1, writerSuspendStatus0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OcafeImage image;
    private final String nickname;
    private final String profileId;
    private final WriterSuspendStatus suspendStatus;

    static {
        OtableCommentWriter.Companion = new Companion(null);
        OtableCommentWriter.$stable = 8;
    }

    public OtableCommentWriter(String s, OcafeImage ocafeImage0, String s1, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(writerSuspendStatus0, "suspendStatus");
        super();
        this.profileId = s;
        this.image = ocafeImage0;
        this.nickname = s1;
        this.suspendStatus = writerSuspendStatus0;
    }

    public final String component1() {
        return this.profileId;
    }

    public final OcafeImage component2() {
        return this.image;
    }

    public final String component3() {
        return this.nickname;
    }

    public final WriterSuspendStatus component4() {
        return this.suspendStatus;
    }

    public final OtableCommentWriter copy(String s, OcafeImage ocafeImage0, String s1, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(writerSuspendStatus0, "suspendStatus");
        return new OtableCommentWriter(s, ocafeImage0, s1, writerSuspendStatus0);
    }

    public static OtableCommentWriter copy$default(OtableCommentWriter otableCommentWriter0, String s, OcafeImage ocafeImage0, String s1, WriterSuspendStatus writerSuspendStatus0, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableCommentWriter0.profileId;
        }
        if((v & 2) != 0) {
            ocafeImage0 = otableCommentWriter0.image;
        }
        if((v & 4) != 0) {
            s1 = otableCommentWriter0.nickname;
        }
        if((v & 8) != 0) {
            writerSuspendStatus0 = otableCommentWriter0.suspendStatus;
        }
        return otableCommentWriter0.copy(s, ocafeImage0, s1, writerSuspendStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCommentWriter)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OtableCommentWriter)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.image, ((OtableCommentWriter)object0).image)) {
            return false;
        }
        return A.areEqual(this.nickname, ((OtableCommentWriter)object0).nickname) ? this.suspendStatus == ((OtableCommentWriter)object0).suspendStatus : false;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final WriterSuspendStatus getSuspendStatus() {
        return this.suspendStatus;
    }

    @Override
    public int hashCode() {
        return this.suspendStatus.hashCode() + j0.e(z.d(this.image, this.profileId.hashCode() * 0x1F, 0x1F), 0x1F, this.nickname);
    }

    @Override
    public String toString() {
        return "OtableCommentWriter(profileId=" + this.profileId + ", image=" + this.image + ", nickname=" + this.nickname + ", suspendStatus=" + this.suspendStatus + ")";
    }
}

