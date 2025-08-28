package net.daum.android.cafe.v5.data.model.request;

import I8.a;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.JoinConditionRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtableCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.WriteConditionRequestModel;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \'2\u00020\u0001:\u0002\'(BM\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000EB_\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J%\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00002\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO;", "", "name", "", "description", "imageUrl", "selectedProfileId", "hasJoinCondition", "", "joinCondition", "Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "writeCondition", "Lnet/daum/android/cafe/v5/data/model/request/WriteConditionRequestDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;Lnet/daum/android/cafe/v5/data/model/request/WriteConditionRequestDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;Lnet/daum/android/cafe/v5/data/model/request/WriteConditionRequestDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getSelectedProfileId", "getHasJoinCondition", "()Z", "getJoinCondition", "()Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "getWriteCondition", "()Lnet/daum/android/cafe/v5/data/model/request/WriteConditionRequestDTO;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCreateRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCreateRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCreateRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.OtableCreateRequestDTO", otableCreateRequestDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("selectedProfileId", true);
            pluginGeneratedSerialDescriptor0.addElement("hasJoinCondition", false);
            pluginGeneratedSerialDescriptor0.addElement("joinCondition", true);
            pluginGeneratedSerialDescriptor0.addElement("writeCondition", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = a.getNullable(I0.INSTANCE);
            b b1 = a.getNullable(I0.INSTANCE);
            b b2 = a.getNullable(net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO..serializer.INSTANCE);
            b b3 = a.getNullable(net.daum.android.cafe.v5.data.model.request.WriteConditionRequestDTO..serializer.INSTANCE);
            return new b[]{I0.INSTANCE, I0.INSTANCE, b0, b1, i.INSTANCE, b2, b3};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCreateRequestDTO deserialize(j j0) {
            int v;
            String s7;
            String s6;
            boolean z1;
            String s5;
            JoinConditionRequestDTO joinConditionRequestDTO1;
            WriteConditionRequestDTO writeConditionRequestDTO0;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                boolean z = f0.decodeBooleanElement(r0, 4);
                JoinConditionRequestDTO joinConditionRequestDTO0 = (JoinConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO..serializer.INSTANCE, null);
                s4 = s;
                writeConditionRequestDTO0 = (WriteConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.request.WriteConditionRequestDTO..serializer.INSTANCE, null);
                joinConditionRequestDTO1 = joinConditionRequestDTO0;
                s5 = s3;
                z1 = z;
                s6 = s2;
                s7 = s1;
                v = 0x7F;
            }
            else {
                boolean z2 = false;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                JoinConditionRequestDTO joinConditionRequestDTO2 = null;
                WriteConditionRequestDTO writeConditionRequestDTO1 = null;
                int v1 = 0;
                boolean z3 = true;
                while(z3) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            v1 |= 1;
                            s8 = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            s9 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, s10);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s11);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            z2 = f0.decodeBooleanElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            joinConditionRequestDTO2 = (JoinConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO..serializer.INSTANCE, joinConditionRequestDTO2);
                            v1 |= 0x20;
                            break;
                        }
                        case 6: {
                            writeConditionRequestDTO1 = (WriteConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.request.WriteConditionRequestDTO..serializer.INSTANCE, writeConditionRequestDTO1);
                            v1 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z1 = z2;
                writeConditionRequestDTO0 = writeConditionRequestDTO1;
                v = v1;
                s4 = s8;
                s7 = s9;
                s6 = s10;
                s5 = s11;
                joinConditionRequestDTO1 = joinConditionRequestDTO2;
            }
            f0.endStructure(r0);
            return new OtableCreateRequestDTO(v, s4, s7, s6, s5, z1, joinConditionRequestDTO1, writeConditionRequestDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableCreateRequestDTO)object0));
        }

        public final void serialize(l l0, OtableCreateRequestDTO otableCreateRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCreateRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCreateRequestDTO.write$Self$app_prodRelease(otableCreateRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/OtableCreateRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((OtableCreateRequestModel)b0));
        }

        public OtableCreateRequestDTO from(OtableCreateRequestModel otableCreateRequestModel0) {
            A.checkNotNullParameter(otableCreateRequestModel0, "requestModel");
            String s = otableCreateRequestModel0.getName();
            String s1 = otableCreateRequestModel0.getDescription();
            String s2 = otableCreateRequestModel0.getImageUrl();
            String s3 = otableCreateRequestModel0.getSelectedProfileId();
            boolean z = otableCreateRequestModel0.getHasJoinCondition();
            JoinConditionRequestModel joinConditionRequestModel0 = otableCreateRequestModel0.getJoinCondition();
            JoinConditionRequestDTO joinConditionRequestDTO0 = joinConditionRequestModel0 == null ? null : JoinConditionRequestDTO.Companion.from(joinConditionRequestModel0);
            WriteConditionRequestModel writeConditionRequestModel0 = otableCreateRequestModel0.getWriteCondition();
            return writeConditionRequestModel0 == null ? new OtableCreateRequestDTO(s, s1, s2, s3, z, joinConditionRequestDTO0, null) : new OtableCreateRequestDTO(s, s1, s2, s3, z, joinConditionRequestDTO0, WriteConditionRequestDTO.Companion.from(writeConditionRequestModel0));
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private final boolean hasJoinCondition;
    private final String imageUrl;
    private final JoinConditionRequestDTO joinCondition;
    private final String name;
    private final String selectedProfileId;
    private final WriteConditionRequestDTO writeCondition;

    static {
        OtableCreateRequestDTO.Companion = new Companion(null);
    }

    public OtableCreateRequestDTO(int v, String s, String s1, String s2, String s3, boolean z, JoinConditionRequestDTO joinConditionRequestDTO0, WriteConditionRequestDTO writeConditionRequestDTO0, D0 d00) {
        if(23 != (v & 23)) {
            t0.throwMissingFieldException(v, 23, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.selectedProfileId = (v & 8) == 0 ? null : s3;
        this.hasJoinCondition = z;
        this.joinCondition = (v & 0x20) == 0 ? null : joinConditionRequestDTO0;
        if((v & 0x40) == 0) {
            this.writeCondition = null;
            return;
        }
        this.writeCondition = writeConditionRequestDTO0;
    }

    public OtableCreateRequestDTO(String s, String s1, String s2, String s3, boolean z, JoinConditionRequestDTO joinConditionRequestDTO0, WriteConditionRequestDTO writeConditionRequestDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        super();
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.selectedProfileId = s3;
        this.hasJoinCondition = z;
        this.joinCondition = joinConditionRequestDTO0;
        this.writeCondition = writeConditionRequestDTO0;
    }

    public OtableCreateRequestDTO(String s, String s1, String s2, String s3, boolean z, JoinConditionRequestDTO joinConditionRequestDTO0, WriteConditionRequestDTO writeConditionRequestDTO0, int v, s s4) {
        this(s, s1, s2, ((v & 8) == 0 ? s3 : null), z, ((v & 0x20) == 0 ? joinConditionRequestDTO0 : null), ((v & 0x40) == 0 ? writeConditionRequestDTO0 : null));
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getHasJoinCondition() {
        return this.hasJoinCondition;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final JoinConditionRequestDTO getJoinCondition() {
        return this.joinCondition;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSelectedProfileId() {
        return this.selectedProfileId;
    }

    public final WriteConditionRequestDTO getWriteCondition() {
        return this.writeCondition;
    }

    public static final void write$Self$app_prodRelease(OtableCreateRequestDTO otableCreateRequestDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableCreateRequestDTO0.name);
        h0.encodeStringElement(r0, 1, otableCreateRequestDTO0.description);
        I0 i00 = I0.INSTANCE;
        h0.encodeNullableSerializableElement(r0, 2, i00, otableCreateRequestDTO0.imageUrl);
        if(h0.shouldEncodeElementDefault(r0, 3) || otableCreateRequestDTO0.selectedProfileId != null) {
            h0.encodeNullableSerializableElement(r0, 3, i00, otableCreateRequestDTO0.selectedProfileId);
        }
        h0.encodeBooleanElement(r0, 4, otableCreateRequestDTO0.hasJoinCondition);
        if(h0.shouldEncodeElementDefault(r0, 5) || otableCreateRequestDTO0.joinCondition != null) {
            h0.encodeNullableSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO..serializer.INSTANCE, otableCreateRequestDTO0.joinCondition);
        }
        if(h0.shouldEncodeElementDefault(r0, 6) || otableCreateRequestDTO0.writeCondition != null) {
            h0.encodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.request.WriteConditionRequestDTO..serializer.INSTANCE, otableCreateRequestDTO0.writeCondition);
        }
    }
}

