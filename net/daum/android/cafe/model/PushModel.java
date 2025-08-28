package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.L;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001E2\u00020\u0001:\u0001\u001EB;\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J\u000B\u0010\u0016\u001A\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\f¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/model/PushModel;", "", "token", "", "version", "deviceid", "push", "Lnet/daum/android/cafe/model/PushSetting;", "userid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/PushSetting;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getVersion", "getDeviceid", "getPush", "()Lnet/daum/android/cafe/model/PushSetting;", "getUserid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PushModel {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u0016\u0010\b\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u0007¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/model/PushModel$Companion;", "", "<init>", "()V", "getInstance", "Lnet/daum/android/cafe/model/PushModel;", "token", "", "getInstanceForUnregisterLastLoginUser", "userId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PushModel getInstance(String s) {
            A.checkNotNullParameter(s, "token");
            return new PushModel(s, null, null, null, null, 30, null);
        }

        public final PushModel getInstanceForUnregisterLastLoginUser(String s, String s1) {
            A.checkNotNullParameter(s, "token");
            A.checkNotNullParameter(s1, "userId");
            PushModel pushModel0 = new PushModel(s, null, null, null, s1, 14, null);
            pushModel0.getPush().turnOff();
            return pushModel0;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String deviceid;
    private final PushSetting push;
    private final String token;
    private final String userid;
    private final String version;

    static {
        PushModel.Companion = new Companion(null);
        PushModel.$stable = 8;
    }

    private PushModel(String s, String s1, String s2, PushSetting pushSetting0, String s3) {
        super();
        this.token = s;
        this.version = s1;
        this.deviceid = s2;
        this.push = pushSetting0;
        this.userid = s3;
    }

    public PushModel(String s, String s1, String s2, PushSetting pushSetting0, String s3, int v, s s4) {
        if((v & 2) != 0) {
            s1 = "6050101|6.5.1";
        }
        if((v & 4) != 0) {
            s2 = L.INSTANCE.getUUID();
        }
        if((v & 8) != 0) {
            pushSetting0 = PushSetting.Companion.getInstanceBySettingManager();
        }
        if((v & 16) != 0) {
            s3 = null;
        }
        this(s, s1, s2, pushSetting0, s3);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.deviceid;
    }

    public final PushSetting component4() {
        return this.push;
    }

    public final String component5() {
        return this.userid;
    }

    public final PushModel copy(String s, String s1, String s2, PushSetting pushSetting0, String s3) {
        A.checkNotNullParameter(s, "token");
        A.checkNotNullParameter(s1, "version");
        A.checkNotNullParameter(s2, "deviceid");
        A.checkNotNullParameter(pushSetting0, "push");
        return new PushModel(s, s1, s2, pushSetting0, s3);
    }

    public static PushModel copy$default(PushModel pushModel0, String s, String s1, String s2, PushSetting pushSetting0, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = pushModel0.token;
        }
        if((v & 2) != 0) {
            s1 = pushModel0.version;
        }
        if((v & 4) != 0) {
            s2 = pushModel0.deviceid;
        }
        if((v & 8) != 0) {
            pushSetting0 = pushModel0.push;
        }
        if((v & 16) != 0) {
            s3 = pushModel0.userid;
        }
        return pushModel0.copy(s, s1, s2, pushSetting0, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PushModel)) {
            return false;
        }
        if(!A.areEqual(this.token, ((PushModel)object0).token)) {
            return false;
        }
        if(!A.areEqual(this.version, ((PushModel)object0).version)) {
            return false;
        }
        if(!A.areEqual(this.deviceid, ((PushModel)object0).deviceid)) {
            return false;
        }
        return A.areEqual(this.push, ((PushModel)object0).push) ? A.areEqual(this.userid, ((PushModel)object0).userid) : false;
    }

    public final String getDeviceid() {
        return this.deviceid;
    }

    public final PushSetting getPush() {
        return this.push;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUserid() {
        return this.userid;
    }

    public final String getVersion() {
        return this.version;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.token.hashCode() * 0x1F, 0x1F, this.version), 0x1F, this.deviceid);
        int v1 = this.push.hashCode();
        return this.userid == null ? (v1 + v) * 0x1F : (v1 + v) * 0x1F + this.userid.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("PushModel(token=", this.token, ", version=", this.version, ", deviceid=");
        stringBuilder0.append(this.deviceid);
        stringBuilder0.append(", push=");
        stringBuilder0.append(this.push);
        stringBuilder0.append(", userid=");
        return j0.r(stringBuilder0, this.userid, ")");
    }
}

