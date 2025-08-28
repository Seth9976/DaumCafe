package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\tHÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J%\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO;", "", "type", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconType;", "data", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDataDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconType;Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDataDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconType;Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDataDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconType;", "getData", "()Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDataDTO;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class AppHomeMigrationIconDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer appHomeMigrationIconDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = appHomeMigrationIconDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDTO", appHomeMigrationIconDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{AppHomeMigrationIconDTO.$childSerializers[0].getValue(), net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDataDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final AppHomeMigrationIconDTO deserialize(j j0) {
            int v;
            AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0;
            AppHomeMigrationIconType appHomeMigrationIconType0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = AppHomeMigrationIconDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                appHomeMigrationIconType0 = (AppHomeMigrationIconType)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
                appHomeMigrationIconDataDTO0 = (AppHomeMigrationIconDataDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDataDTO..serializer.INSTANCE, null);
                v = 3;
            }
            else {
                int v1 = 0;
                AppHomeMigrationIconType appHomeMigrationIconType1 = null;
                AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            appHomeMigrationIconType1 = (AppHomeMigrationIconType)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), appHomeMigrationIconType1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            appHomeMigrationIconDataDTO1 = (AppHomeMigrationIconDataDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDataDTO..serializer.INSTANCE, appHomeMigrationIconDataDTO1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                appHomeMigrationIconType0 = appHomeMigrationIconType1;
                appHomeMigrationIconDataDTO0 = appHomeMigrationIconDataDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new AppHomeMigrationIconDTO(v, appHomeMigrationIconType0, appHomeMigrationIconDataDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((AppHomeMigrationIconDTO)object0));
        }

        public final void serialize(J8.l l0, AppHomeMigrationIconDTO appHomeMigrationIconDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(appHomeMigrationIconDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            AppHomeMigrationIconDTO.write$Self$app_prodRelease(appHomeMigrationIconDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final AppHomeMigrationIconDataDTO data;
    private final AppHomeMigrationIconType type;

    static {
        AppHomeMigrationIconDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(14);
        AppHomeMigrationIconDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null};
    }

    public AppHomeMigrationIconDTO(int v, AppHomeMigrationIconType appHomeMigrationIconType0, AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.type = appHomeMigrationIconType0;
        this.data = appHomeMigrationIconDataDTO0;
    }

    public AppHomeMigrationIconDTO(AppHomeMigrationIconType appHomeMigrationIconType0, AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0) {
        A.checkNotNullParameter(appHomeMigrationIconType0, "type");
        A.checkNotNullParameter(appHomeMigrationIconDataDTO0, "data");
        super();
        this.type = appHomeMigrationIconType0;
        this.data = appHomeMigrationIconDataDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return AppHomeMigrationIconType.Companion.serializer();
    }

    public static b a() {
        return AppHomeMigrationIconDTO._childSerializers$_anonymous_();
    }

    public final AppHomeMigrationIconType component1() {
        return this.type;
    }

    public final AppHomeMigrationIconDataDTO component2() {
        return this.data;
    }

    public final AppHomeMigrationIconDTO copy(AppHomeMigrationIconType appHomeMigrationIconType0, AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0) {
        A.checkNotNullParameter(appHomeMigrationIconType0, "type");
        A.checkNotNullParameter(appHomeMigrationIconDataDTO0, "data");
        return new AppHomeMigrationIconDTO(appHomeMigrationIconType0, appHomeMigrationIconDataDTO0);
    }

    public static AppHomeMigrationIconDTO copy$default(AppHomeMigrationIconDTO appHomeMigrationIconDTO0, AppHomeMigrationIconType appHomeMigrationIconType0, AppHomeMigrationIconDataDTO appHomeMigrationIconDataDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            appHomeMigrationIconType0 = appHomeMigrationIconDTO0.type;
        }
        if((v & 2) != 0) {
            appHomeMigrationIconDataDTO0 = appHomeMigrationIconDTO0.data;
        }
        return appHomeMigrationIconDTO0.copy(appHomeMigrationIconType0, appHomeMigrationIconDataDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AppHomeMigrationIconDTO)) {
            return false;
        }
        return this.type == ((AppHomeMigrationIconDTO)object0).type ? A.areEqual(this.data, ((AppHomeMigrationIconDTO)object0).data) : false;
    }

    public final AppHomeMigrationIconDataDTO getData() {
        return this.data;
    }

    public final AppHomeMigrationIconType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode() + this.type.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "AppHomeMigrationIconDTO(type=" + this.type + ", data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(AppHomeMigrationIconDTO appHomeMigrationIconDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)AppHomeMigrationIconDTO.$childSerializers[0].getValue()), appHomeMigrationIconDTO0.type);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDataDTO..serializer.INSTANCE, appHomeMigrationIconDTO0.data);
    }
}

