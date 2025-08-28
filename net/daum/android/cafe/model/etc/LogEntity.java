package net.daum.android.cafe.model.etc;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003JO\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/model/etc/LogEntity;", "Ljava/io/Serializable;", "type", "", "model", "osver", "appver", "api", "msg", "key", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getModel", "getOsver", "getAppver", "getApi", "getMsg", "getKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LogEntity implements Serializable {
    public static final int $stable;
    private final String api;
    private final String appver;
    private final String key;
    private final String model;
    private final String msg;
    private final String osver;
    private final String type;

    public LogEntity(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "model");
        A.checkNotNullParameter(s2, "osver");
        A.checkNotNullParameter(s3, "appver");
        A.checkNotNullParameter(s4, "api");
        A.checkNotNullParameter(s5, "msg");
        A.checkNotNullParameter(s6, "key");
        super();
        this.type = s;
        this.model = s1;
        this.osver = s2;
        this.appver = s3;
        this.api = s4;
        this.msg = s5;
        this.key = s6;
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.model;
    }

    public final String component3() {
        return this.osver;
    }

    public final String component4() {
        return this.appver;
    }

    public final String component5() {
        return this.api;
    }

    public final String component6() {
        return this.msg;
    }

    public final String component7() {
        return this.key;
    }

    public final LogEntity copy(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "model");
        A.checkNotNullParameter(s2, "osver");
        A.checkNotNullParameter(s3, "appver");
        A.checkNotNullParameter(s4, "api");
        A.checkNotNullParameter(s5, "msg");
        A.checkNotNullParameter(s6, "key");
        return new LogEntity(s, s1, s2, s3, s4, s5, s6);
    }

    public static LogEntity copy$default(LogEntity logEntity0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, Object object0) {
        if((v & 1) != 0) {
            s = logEntity0.type;
        }
        if((v & 2) != 0) {
            s1 = logEntity0.model;
        }
        if((v & 4) != 0) {
            s2 = logEntity0.osver;
        }
        if((v & 8) != 0) {
            s3 = logEntity0.appver;
        }
        if((v & 16) != 0) {
            s4 = logEntity0.api;
        }
        if((v & 0x20) != 0) {
            s5 = logEntity0.msg;
        }
        if((v & 0x40) != 0) {
            s6 = logEntity0.key;
        }
        return logEntity0.copy(s, s1, s2, s3, s4, s5, s6);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LogEntity)) {
            return false;
        }
        if(!A.areEqual(this.type, ((LogEntity)object0).type)) {
            return false;
        }
        if(!A.areEqual(this.model, ((LogEntity)object0).model)) {
            return false;
        }
        if(!A.areEqual(this.osver, ((LogEntity)object0).osver)) {
            return false;
        }
        if(!A.areEqual(this.appver, ((LogEntity)object0).appver)) {
            return false;
        }
        if(!A.areEqual(this.api, ((LogEntity)object0).api)) {
            return false;
        }
        return A.areEqual(this.msg, ((LogEntity)object0).msg) ? A.areEqual(this.key, ((LogEntity)object0).key) : false;
    }

    public final String getApi() {
        return this.api;
    }

    public final String getAppver() {
        return this.appver;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getOsver() {
        return this.osver;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.key.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(this.type.hashCode() * 0x1F, 0x1F, this.model), 0x1F, this.osver), 0x1F, this.appver), 0x1F, this.api), 0x1F, this.msg);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("LogEntity(type=", this.type, ", model=", this.model, ", osver=");
        z.z(stringBuilder0, this.osver, ", appver=", this.appver, ", api=");
        z.z(stringBuilder0, this.api, ", msg=", this.msg, ", key=");
        return j0.r(stringBuilder0, this.key, ")");
    }
}

