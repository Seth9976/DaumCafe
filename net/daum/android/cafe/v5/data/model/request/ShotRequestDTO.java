package net.daum.android.cafe.v5.data.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.domain.model.request.ShotRequestModel;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/ShotRequestDTO;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShotRequestDTO {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/ShotRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/ShotRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/ShotRequestDTO;", "<init>", "()V", "from", "requestModel", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(b b0) {
            return this.from(((ShotRequestModel)b0));
        }

        public ShotRequestDTO from(ShotRequestModel shotRequestModel0) {
            A.checkNotNullParameter(shotRequestModel0, "requestModel");
            return new ShotRequestDTO(shotRequestModel0.getName());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String name;

    static {
        ShotRequestDTO.Companion = new Companion(null);
    }

    public ShotRequestDTO(String s) {
        A.checkNotNullParameter(s, "name");
        super();
        this.name = s;
    }

    public final String component1() {
        return this.name;
    }

    public final ShotRequestDTO copy(String s) {
        A.checkNotNullParameter(s, "name");
        return new ShotRequestDTO(s);
    }

    public static ShotRequestDTO copy$default(ShotRequestDTO shotRequestDTO0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = shotRequestDTO0.name;
        }
        return shotRequestDTO0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof ShotRequestDTO ? A.areEqual(this.name, ((ShotRequestDTO)object0).name) : false;
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public String toString() {
        return "ShotRequestDTO(name=" + this.name + ")";
    }
}

