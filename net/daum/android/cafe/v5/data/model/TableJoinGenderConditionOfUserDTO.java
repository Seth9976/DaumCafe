package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableJoinGenderConditionOfUserModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00062\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001B\u001A\u00020\u0004HÖ\u0001J%\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u0011¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinGenderConditionOfUserModel;", "gender", "", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/String;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGender", "()Ljava/lang/String;", "()Z", "toModel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableJoinGenderConditionOfUserDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableJoinGenderConditionOfUserDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableJoinGenderConditionOfUserDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableJoinGenderConditionOfUserDTO", tableJoinGenderConditionOfUserDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("gender", false);
            pluginGeneratedSerialDescriptor0.addElement("isMatched", false);
            pluginGeneratedSerialDescriptor0.addElement("isCertified", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableJoinGenderConditionOfUserDTO deserialize(j j0) {
            int v;
            boolean z2;
            boolean z1;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                boolean z = f0.decodeBooleanElement(r0, 1);
                s1 = s;
                z1 = f0.decodeBooleanElement(r0, 2);
                z2 = z;
                v = 7;
            }
            else {
                String s2 = null;
                boolean z3 = false;
                boolean z4 = false;
                int v1 = 0;
                boolean z5 = true;
                while(z5) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z5 = false;
                            break;
                        }
                        case 0: {
                            s2 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            z4 = f0.decodeBooleanElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z3 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                s1 = s2;
                z1 = z3;
                z2 = z4;
                v = v1;
            }
            f0.endStructure(r0);
            return new TableJoinGenderConditionOfUserDTO(v, s1, z2, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TableJoinGenderConditionOfUserDTO)object0));
        }

        public final void serialize(l l0, TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableJoinGenderConditionOfUserDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableJoinGenderConditionOfUserDTO.write$Self$app_prodRelease(tableJoinGenderConditionOfUserDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String gender;
    private final boolean isCertified;
    private final boolean isMatched;

    static {
        TableJoinGenderConditionOfUserDTO.Companion = new Companion(null);
    }

    public TableJoinGenderConditionOfUserDTO(int v, String s, boolean z, boolean z1, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.gender = s;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public TableJoinGenderConditionOfUserDTO(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        super();
        this.gender = s;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final String component1() {
        return this.gender;
    }

    public final boolean component2() {
        return this.isMatched;
    }

    public final boolean component3() {
        return this.isCertified;
    }

    public final TableJoinGenderConditionOfUserDTO copy(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "gender");
        return new TableJoinGenderConditionOfUserDTO(s, z, z1);
    }

    public static TableJoinGenderConditionOfUserDTO copy$default(TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, String s, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            s = tableJoinGenderConditionOfUserDTO0.gender;
        }
        if((v & 2) != 0) {
            z = tableJoinGenderConditionOfUserDTO0.isMatched;
        }
        if((v & 4) != 0) {
            z1 = tableJoinGenderConditionOfUserDTO0.isCertified;
        }
        return tableJoinGenderConditionOfUserDTO0.copy(s, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinGenderConditionOfUserDTO)) {
            return false;
        }
        if(!A.areEqual(this.gender, ((TableJoinGenderConditionOfUserDTO)object0).gender)) {
            return false;
        }
        return this.isMatched == ((TableJoinGenderConditionOfUserDTO)object0).isMatched ? this.isCertified == ((TableJoinGenderConditionOfUserDTO)object0).isCertified : false;
    }

    public final String getGender() {
        return this.gender;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isCertified) + j0.f(this.gender.hashCode() * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableJoinGenderConditionOfUserModel toModel() {
        return new TableJoinGenderConditionOfUserModel(this.gender, this.isMatched, this.isCertified);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TableJoinGenderConditionOfUserDTO(gender=");
        stringBuilder0.append(this.gender);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(", isCertified=");
        return z.l(stringBuilder0, this.isCertified, ")");
    }

    public static final void write$Self$app_prodRelease(TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, tableJoinGenderConditionOfUserDTO0.gender);
        h0.encodeBooleanElement(r0, 1, tableJoinGenderConditionOfUserDTO0.isMatched);
        h0.encodeBooleanElement(r0, 2, tableJoinGenderConditionOfUserDTO0.isCertified);
    }
}

