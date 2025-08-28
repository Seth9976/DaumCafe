package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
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
import net.daum.android.cafe.v5.domain.model.JoinedTablesModel;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&\'B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0013\u001A\u00020\u0002H\u0016J\t\u0010\u0014\u001A\u00020\u0004HÆ\u0003J\u000F\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J#\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J%\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020\u00002\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinedTablesDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/JoinedTablesModel;", "profile", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "joinedTables", "", "Lnet/daum/android/cafe/v5/data/model/JoinedTableDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfile", "()Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "getJoinedTables", "()Ljava/util/List;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class JoinedTablesDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/JoinedTablesDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinedTablesDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer joinedTablesDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = joinedTablesDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.JoinedTablesDTO", joinedTablesDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("profile", false);
            pluginGeneratedSerialDescriptor0.addElement("joinedTables", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = JoinedTablesDTO.$childSerializers;
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final JoinedTablesDTO deserialize(j j0) {
            int v;
            List list0;
            OcafeProfileDTO ocafeProfileDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = JoinedTablesDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                ocafeProfileDTO0 = (OcafeProfileDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, null);
                list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v = 3;
            }
            else {
                int v1 = 0;
                List list1 = null;
                OcafeProfileDTO ocafeProfileDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafeProfileDTO1 = (OcafeProfileDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, ocafeProfileDTO1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                ocafeProfileDTO0 = ocafeProfileDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new JoinedTablesDTO(v, ocafeProfileDTO0, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((JoinedTablesDTO)object0));
        }

        public final void serialize(J8.l l0, JoinedTablesDTO joinedTablesDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(joinedTablesDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            JoinedTablesDTO.write$Self$app_prodRelease(joinedTablesDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinedTablesDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinedTablesDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List joinedTables;
    private final OcafeProfileDTO profile;

    static {
        JoinedTablesDTO.Companion = new Companion(null);
        JoinedTablesDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(5);
        JoinedTablesDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public JoinedTablesDTO(int v, OcafeProfileDTO ocafeProfileDTO0, List list0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profile = ocafeProfileDTO0;
        this.joinedTables = list0;
    }

    public JoinedTablesDTO(OcafeProfileDTO ocafeProfileDTO0, List list0) {
        A.checkNotNullParameter(ocafeProfileDTO0, "profile");
        A.checkNotNullParameter(list0, "joinedTables");
        super();
        this.profile = ocafeProfileDTO0;
        this.joinedTables = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.JoinedTableDTO..serializer.INSTANCE);
    }

    public final OcafeProfileDTO component1() {
        return this.profile;
    }

    public final List component2() {
        return this.joinedTables;
    }

    public final JoinedTablesDTO copy(OcafeProfileDTO ocafeProfileDTO0, List list0) {
        A.checkNotNullParameter(ocafeProfileDTO0, "profile");
        A.checkNotNullParameter(list0, "joinedTables");
        return new JoinedTablesDTO(ocafeProfileDTO0, list0);
    }

    public static JoinedTablesDTO copy$default(JoinedTablesDTO joinedTablesDTO0, OcafeProfileDTO ocafeProfileDTO0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeProfileDTO0 = joinedTablesDTO0.profile;
        }
        if((v & 2) != 0) {
            list0 = joinedTablesDTO0.joinedTables;
        }
        return joinedTablesDTO0.copy(ocafeProfileDTO0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinedTablesDTO)) {
            return false;
        }
        return A.areEqual(this.profile, ((JoinedTablesDTO)object0).profile) ? A.areEqual(this.joinedTables, ((JoinedTablesDTO)object0).joinedTables) : false;
    }

    public final List getJoinedTables() {
        return this.joinedTables;
    }

    public final OcafeProfileDTO getProfile() {
        return this.profile;
    }

    @Override
    public int hashCode() {
        return this.joinedTables.hashCode() + this.profile.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public JoinedTablesModel toModel() {
        OcafeProfileModel ocafeProfileModel0 = this.profile.toModel();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.joinedTables, 10));
        for(Object object0: this.joinedTables) {
            arrayList0.add(((JoinedTableDTO)object0).toModel());
        }
        return new JoinedTablesModel(ocafeProfileModel0, arrayList0);
    }

    @Override
    public String toString() {
        return "JoinedTablesDTO(profile=" + this.profile + ", joinedTables=" + this.joinedTables + ")";
    }

    public static final void write$Self$app_prodRelease(JoinedTablesDTO joinedTablesDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, joinedTablesDTO0.profile);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)JoinedTablesDTO.$childSerializers[1].getValue()), joinedTablesDTO0.joinedTables);
    }
}

