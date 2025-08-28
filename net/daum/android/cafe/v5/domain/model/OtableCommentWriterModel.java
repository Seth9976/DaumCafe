package net.daum.android.cafe.v5.domain.model;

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
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002\"#B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\b\b\u0002\u0010\t\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u000BBS\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\n\u0010\u0010J%\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0015R\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012R\u001A\u0010\t\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profileId", "", "imageUrl", "nickname", "isPostWriter", "", "suspendStatus", "didIBlock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getImageUrl", "getNickname", "()Z", "getSuspendStatus", "getDidIBlock", "setDidIBlock", "(Z)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCommentWriterModel implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/domain/model/OtableCommentWriterModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCommentWriterModel$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCommentWriterModel$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel", otableCommentWriterModel$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("isPostWriter", false);
            pluginGeneratedSerialDescriptor0.addElement("suspendStatus", false);
            pluginGeneratedSerialDescriptor0.addElement("didIBlock", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, i.INSTANCE, I0.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCommentWriterModel deserialize(j j0) {
            int v;
            String s7;
            String s6;
            String s5;
            boolean z2;
            boolean z1;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                boolean z = f0.decodeBooleanElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                s4 = s;
                z1 = f0.decodeBooleanElement(r0, 5);
                z2 = z;
                s5 = s3;
                s6 = s2;
                s7 = s1;
                v = 0x3F;
            }
            else {
                String s8 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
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
                            s8 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s11 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            z4 = f0.decodeBooleanElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            s9 = f0.decodeStringElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            z3 = f0.decodeBooleanElement(r0, 5);
                            v1 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                s4 = s8;
                z1 = z3;
                z2 = z4;
                s5 = s9;
                s6 = s10;
                s7 = s11;
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableCommentWriterModel(v, s4, s7, s6, z2, s5, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableCommentWriterModel)object0));
        }

        public final void serialize(l l0, OtableCommentWriterModel otableCommentWriterModel0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCommentWriterModel0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCommentWriterModel.write$Self$app_prodRelease(otableCommentWriterModel0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private boolean didIBlock;
    private final String imageUrl;
    private final boolean isPostWriter;
    private final String nickname;
    private final String profileId;
    private final String suspendStatus;

    static {
        OtableCommentWriterModel.Companion = new Companion(null);
        OtableCommentWriterModel.$stable = 8;
    }

    public OtableCommentWriterModel(int v, String s, String s1, String s2, boolean z, String s3, boolean z1, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        this.isPostWriter = z;
        this.suspendStatus = s3;
        if((v & 0x20) == 0) {
            this.didIBlock = false;
            return;
        }
        this.didIBlock = z1;
    }

    public OtableCommentWriterModel(String s, String s1, String s2, boolean z, String s3, boolean z1) {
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
        this.didIBlock = z1;
    }

    public OtableCommentWriterModel(String s, String s1, String s2, boolean z, String s3, boolean z1, int v, s s4) {
        if((v & 0x20) != 0) {
            z1 = false;
        }
        this(s, s1, s2, z, s3, z1);
    }

    public final boolean getDidIBlock() {
        return this.didIBlock;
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

    public final void setDidIBlock(boolean z) {
        this.didIBlock = z;
    }

    public static final void write$Self$app_prodRelease(OtableCommentWriterModel otableCommentWriterModel0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableCommentWriterModel0.profileId);
        h0.encodeStringElement(r0, 1, otableCommentWriterModel0.imageUrl);
        h0.encodeStringElement(r0, 2, otableCommentWriterModel0.nickname);
        h0.encodeBooleanElement(r0, 3, otableCommentWriterModel0.isPostWriter);
        h0.encodeStringElement(r0, 4, otableCommentWriterModel0.suspendStatus);
        if(h0.shouldEncodeElementDefault(r0, 5) || otableCommentWriterModel0.didIBlock) {
            h0.encodeBooleanElement(r0, 5, otableCommentWriterModel0.didIBlock);
        }
    }
}

