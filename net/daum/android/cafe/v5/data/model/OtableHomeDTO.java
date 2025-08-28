package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableHomeModel;
import net.daum.android.cafe.v5.domain.model.OtableSimplifiedModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0019\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0006HÆ\u0003J\u001F\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\nHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;", "table", "Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;", "userTableSettings", "Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTable", "()Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;", "getUserTableSettings", "()Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableHomeDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableHomeDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableHomeDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableHomeDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableHomeDTO", otableHomeDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("userTableSettings", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(net.daum.android.cafe.v5.data.model.UserTableSettingsDTO..serializer.INSTANCE);
            return new b[]{net.daum.android.cafe.v5.data.model.OtableSimplifiedDTO..serializer.INSTANCE, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableHomeDTO deserialize(j j0) {
            int v;
            UserTableSettingsDTO userTableSettingsDTO0;
            OtableSimplifiedDTO otableSimplifiedDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                otableSimplifiedDTO0 = (OtableSimplifiedDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OtableSimplifiedDTO..serializer.INSTANCE, null);
                userTableSettingsDTO0 = (UserTableSettingsDTO)f0.decodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UserTableSettingsDTO..serializer.INSTANCE, null);
                v = 3;
            }
            else {
                int v1 = 0;
                otableSimplifiedDTO0 = null;
                UserTableSettingsDTO userTableSettingsDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            otableSimplifiedDTO0 = (OtableSimplifiedDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OtableSimplifiedDTO..serializer.INSTANCE, otableSimplifiedDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            userTableSettingsDTO1 = (UserTableSettingsDTO)f0.decodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UserTableSettingsDTO..serializer.INSTANCE, userTableSettingsDTO1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                userTableSettingsDTO0 = userTableSettingsDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableHomeDTO(v, otableSimplifiedDTO0, userTableSettingsDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableHomeDTO)object0));
        }

        public final void serialize(l l0, OtableHomeDTO otableHomeDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableHomeDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableHomeDTO.write$Self$app_prodRelease(otableHomeDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    public static final int $stable;
    public static final Companion Companion;
    private final OtableSimplifiedDTO table;
    private final UserTableSettingsDTO userTableSettings;

    static {
        OtableHomeDTO.Companion = new Companion(null);
    }

    public OtableHomeDTO(int v, OtableSimplifiedDTO otableSimplifiedDTO0, UserTableSettingsDTO userTableSettingsDTO0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.table = otableSimplifiedDTO0;
        this.userTableSettings = userTableSettingsDTO0;
    }

    public OtableHomeDTO(OtableSimplifiedDTO otableSimplifiedDTO0, UserTableSettingsDTO userTableSettingsDTO0) {
        A.checkNotNullParameter(otableSimplifiedDTO0, "table");
        super();
        this.table = otableSimplifiedDTO0;
        this.userTableSettings = userTableSettingsDTO0;
    }

    public final OtableSimplifiedDTO component1() {
        return this.table;
    }

    public final UserTableSettingsDTO component2() {
        return this.userTableSettings;
    }

    public final OtableHomeDTO copy(OtableSimplifiedDTO otableSimplifiedDTO0, UserTableSettingsDTO userTableSettingsDTO0) {
        A.checkNotNullParameter(otableSimplifiedDTO0, "table");
        return new OtableHomeDTO(otableSimplifiedDTO0, userTableSettingsDTO0);
    }

    public static OtableHomeDTO copy$default(OtableHomeDTO otableHomeDTO0, OtableSimplifiedDTO otableSimplifiedDTO0, UserTableSettingsDTO userTableSettingsDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            otableSimplifiedDTO0 = otableHomeDTO0.table;
        }
        if((v & 2) != 0) {
            userTableSettingsDTO0 = otableHomeDTO0.userTableSettings;
        }
        return otableHomeDTO0.copy(otableSimplifiedDTO0, userTableSettingsDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableHomeDTO)) {
            return false;
        }
        return A.areEqual(this.table, ((OtableHomeDTO)object0).table) ? A.areEqual(this.userTableSettings, ((OtableHomeDTO)object0).userTableSettings) : false;
    }

    public final OtableSimplifiedDTO getTable() {
        return this.table;
    }

    public final UserTableSettingsDTO getUserTableSettings() {
        return this.userTableSettings;
    }

    @Override
    public int hashCode() {
        int v = this.table.hashCode();
        return this.userTableSettings == null ? v * 0x1F : v * 0x1F + this.userTableSettings.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableHomeModel toModel() {
        OtableSimplifiedModel otableSimplifiedModel0 = this.table.toModel();
        return this.userTableSettings == null ? new OtableHomeModel(otableSimplifiedModel0, null) : new OtableHomeModel(otableSimplifiedModel0, this.userTableSettings.toModel());
    }

    @Override
    public String toString() {
        return "OtableHomeDTO(table=" + this.table + ", userTableSettings=" + this.userTableSettings + ")";
    }

    public static final void write$Self$app_prodRelease(OtableHomeDTO otableHomeDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OtableSimplifiedDTO..serializer.INSTANCE, otableHomeDTO0.table);
        h0.encodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UserTableSettingsDTO..serializer.INSTANCE, otableHomeDTO0.userTableSettings);
    }
}

