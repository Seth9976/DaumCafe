package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableJoinBirthConditionOfUserModel;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B+\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u00A2\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\t\u0010\u000EJ\b\u0010\u0014\u001A\u00020\u0002H\u0016J\u0010\u0010\u0015\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0010J\t\u0010\u0017\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\u0018\u001A\u00020\u0007H\u00C6\u0003J:\u0010\u0019\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u0007H\u00C6\u0001\u00A2\u0006\u0002\u0010\u001AJ\u0013\u0010\u001B\u001A\u00020\u00072\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DH\u00D6\u0003J\t\u0010\u001E\u001A\u00020\u0004H\u00D6\u0001J\t\u0010\u001F\u001A\u00020 H\u00D6\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001\u00A2\u0006\u0002\b(R\u0015\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\n\n\u0002\u0010\u0011\u001A\u0004\b\u000F\u0010\u0010R\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\n\n\u0002\u0010\u0011\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0013R\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0013\u00A8\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinBirthConditionOfUserModel;", "from", "", "to", "isMatched", "", "isCertified", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/Integer;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFrom", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTo", "()Z", "toModel", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ZZ)Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableJoinBirthConditionOfUserDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableJoinBirthConditionOfUserDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableJoinBirthConditionOfUserDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableJoinBirthConditionOfUserDTO", tableJoinBirthConditionOfUserDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("from", false);
            pluginGeneratedSerialDescriptor0.addElement("to", false);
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
            return new b[]{I8.a.getNullable(S.INSTANCE), I8.a.getNullable(S.INSTANCE), i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableJoinBirthConditionOfUserDTO deserialize(j j0) {
            Integer integer3;
            int v;
            boolean z2;
            boolean z1;
            Integer integer2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 0, S.INSTANCE, null);
                Integer integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                boolean z = f0.decodeBooleanElement(r0, 2);
                integer2 = integer1;
                z1 = f0.decodeBooleanElement(r0, 3);
                z2 = z;
                v = 15;
                integer3 = integer0;
            }
            else {
                boolean z3 = false;
                int v1 = 0;
                Integer integer4 = null;
                Integer integer5 = null;
                boolean z4 = false;
                boolean z5 = true;
                while(z5) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z5 = false;
                            break;
                        }
                        case 0: {
                            integer4 = (Integer)f0.decodeNullableSerializableElement(r0, 0, S.INSTANCE, integer4);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            integer5 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, integer5);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z4 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            z3 = f0.decodeBooleanElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z1 = z3;
                z2 = z4;
                v = v1;
                integer3 = integer4;
                integer2 = integer5;
            }
            f0.endStructure(r0);
            return new TableJoinBirthConditionOfUserDTO(v, integer3, integer2, z2, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TableJoinBirthConditionOfUserDTO)object0));
        }

        public final void serialize(l l0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableJoinBirthConditionOfUserDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableJoinBirthConditionOfUserDTO.write$Self$app_prodRelease(tableJoinBirthConditionOfUserDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final Integer from;
    private final boolean isCertified;
    private final boolean isMatched;
    private final Integer to;

    static {
        TableJoinBirthConditionOfUserDTO.Companion = new Companion(null);
    }

    public TableJoinBirthConditionOfUserDTO(int v, Integer integer0, Integer integer1, boolean z, boolean z1, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.from = integer0;
        this.to = integer1;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public TableJoinBirthConditionOfUserDTO(Integer integer0, Integer integer1, boolean z, boolean z1) {
        super();
        this.from = integer0;
        this.to = integer1;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public final Integer component1() {
        return this.from;
    }

    public final Integer component2() {
        return this.to;
    }

    public final boolean component3() {
        return this.isMatched;
    }

    public final boolean component4() {
        return this.isCertified;
    }

    public final TableJoinBirthConditionOfUserDTO copy(Integer integer0, Integer integer1, boolean z, boolean z1) {
        return new TableJoinBirthConditionOfUserDTO(integer0, integer1, z, z1);
    }

    public static TableJoinBirthConditionOfUserDTO copy$default(TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, Integer integer0, Integer integer1, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = tableJoinBirthConditionOfUserDTO0.from;
        }
        if((v & 2) != 0) {
            integer1 = tableJoinBirthConditionOfUserDTO0.to;
        }
        if((v & 4) != 0) {
            z = tableJoinBirthConditionOfUserDTO0.isMatched;
        }
        if((v & 8) != 0) {
            z1 = tableJoinBirthConditionOfUserDTO0.isCertified;
        }
        return tableJoinBirthConditionOfUserDTO0.copy(integer0, integer1, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinBirthConditionOfUserDTO)) {
            return false;
        }
        if(!A.areEqual(this.from, ((TableJoinBirthConditionOfUserDTO)object0).from)) {
            return false;
        }
        if(!A.areEqual(this.to, ((TableJoinBirthConditionOfUserDTO)object0).to)) {
            return false;
        }
        return this.isMatched == ((TableJoinBirthConditionOfUserDTO)object0).isMatched ? this.isCertified == ((TableJoinBirthConditionOfUserDTO)object0).isCertified : false;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getTo() {
        return this.to;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.from == null ? 0 : this.from.hashCode();
        Integer integer0 = this.to;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return Boolean.hashCode(this.isCertified) + j0.f((v1 * 0x1F + v) * 0x1F, 0x1F, this.isMatched);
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

    public TableJoinBirthConditionOfUserModel toModel() {
        return new TableJoinBirthConditionOfUserModel(this.from, this.to, this.isMatched, this.isCertified);
    }

    @Override
    public String toString() {
        return "TableJoinBirthConditionOfUserDTO(from=" + this.from + ", to=" + this.to + ", isMatched=" + this.isMatched + ", isCertified=" + this.isCertified + ")";
    }

    public static final void write$Self$app_prodRelease(TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, h h0, r r0) {
        h0.encodeNullableSerializableElement(r0, 0, S.INSTANCE, tableJoinBirthConditionOfUserDTO0.from);
        h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, tableJoinBirthConditionOfUserDTO0.to);
        h0.encodeBooleanElement(r0, 2, tableJoinBirthConditionOfUserDTO0.isMatched);
        h0.encodeBooleanElement(r0, 3, tableJoinBirthConditionOfUserDTO0.isCertified);
    }
}

