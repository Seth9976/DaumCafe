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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0004¢\u0006\u0004\b\n\u0010\u000BBK\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u0015R\u0011\u0010\t\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "profileId", "", "imageUrl", "nickname", "isPostWriter", "", "suspendStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getImageUrl", "getNickname", "()Z", "getSuspendStatus", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCommentWriterDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableCommentWriterDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCommentWriterDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCommentWriterDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO", otableCommentWriterDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("isPostWriter", false);
            pluginGeneratedSerialDescriptor0.addElement("suspendStatus", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, i.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCommentWriterDTO deserialize(j j0) {
            int v;
            String s6;
            String s5;
            String s4;
            boolean z;
            String s3;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                s3 = s;
                z = f0.decodeBooleanElement(r0, 3);
                s4 = f0.decodeStringElement(r0, 4);
                s5 = s2;
                s6 = s1;
                v = 0x1F;
            }
            else {
                String s7 = null;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                boolean z1 = false;
                int v1 = 0;
                boolean z2 = true;
                while(z2) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            s7 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s10 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s9 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            z1 = f0.decodeBooleanElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            s8 = f0.decodeStringElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                s3 = s7;
                z = z1;
                s4 = s8;
                s5 = s9;
                s6 = s10;
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableCommentWriterDTO(v, s3, s6, s5, z, s4, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableCommentWriterDTO)object0));
        }

        public final void serialize(l l0, OtableCommentWriterDTO otableCommentWriterDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCommentWriterDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCommentWriterDTO.write$Self$app_prodRelease(otableCommentWriterDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String imageUrl;
    private final boolean isPostWriter;
    private final String nickname;
    private final String profileId;
    private final String suspendStatus;

    static {
        OtableCommentWriterDTO.Companion = new Companion(null);
    }

    public OtableCommentWriterDTO(int v, String s, String s1, String s2, boolean z, String s3, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        this.isPostWriter = z;
        this.suspendStatus = s3;
    }

    public OtableCommentWriterDTO(String s, String s1, String s2, boolean z, String s3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "nickname");
        A.checkNotNullParameter(s3, "suspendStatus");
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        this.isPostWriter = z;
        this.suspendStatus = s3;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getSuspendStatus() {
        return this.suspendStatus;
    }

    public final boolean isPostWriter() {
        return this.isPostWriter;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableCommentWriterModel toModel() {
        return new OtableCommentWriterModel(this.profileId, this.imageUrl, this.nickname, this.isPostWriter, this.suspendStatus, false, 0x20, null);
    }

    public static final void write$Self$app_prodRelease(OtableCommentWriterDTO otableCommentWriterDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableCommentWriterDTO0.profileId);
        h0.encodeStringElement(r0, 1, otableCommentWriterDTO0.imageUrl);
        h0.encodeStringElement(r0, 2, otableCommentWriterDTO0.nickname);
        h0.encodeBooleanElement(r0, 3, otableCommentWriterDTO0.isPostWriter);
        h0.encodeStringElement(r0, 4, otableCommentWriterDTO0.suspendStatus);
    }
}

