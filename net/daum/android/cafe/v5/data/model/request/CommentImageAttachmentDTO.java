package net.daum.android.cafe.v5.data.model.request;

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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.CommentImageAttachmentModel;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001D2\u00020\u0001:\u0002\u001D\u001EB\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ%\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001BH\u0001¢\u0006\u0002\b\u001CR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO;", "", "name", "", "src", "mimeType", "size", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getSrc", "getMimeType", "getSize", "()J", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CommentImageAttachmentDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer commentImageAttachmentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = commentImageAttachmentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.CommentImageAttachmentDTO", commentImageAttachmentDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("src", false);
            pluginGeneratedSerialDescriptor0.addElement("mimeType", false);
            pluginGeneratedSerialDescriptor0.addElement("size", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, d0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CommentImageAttachmentDTO deserialize(j j0) {
            long v1;
            String s4;
            String s3;
            int v;
            String s2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                s2 = s;
                v = 15;
                s3 = f0.decodeStringElement(r0, 2);
                s4 = s1;
                v1 = f0.decodeLongElement(r0, 3);
            }
            else {
                String s5 = null;
                String s6 = null;
                long v2 = 0L;
                String s7 = null;
                int v3 = 0;
                boolean z = true;
                while(z) {
                    int v4 = f0.decodeElementIndex(r0);
                    switch(v4) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s5 = f0.decodeStringElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s6 = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            s7 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            v2 = f0.decodeLongElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v4);
                        }
                    }
                }
                s2 = s5;
                v = v3;
                s3 = s7;
                s4 = s6;
                v1 = v2;
            }
            f0.endStructure(r0);
            return new CommentImageAttachmentDTO(v, s2, s4, s3, v1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((CommentImageAttachmentDTO)object0));
        }

        public final void serialize(l l0, CommentImageAttachmentDTO commentImageAttachmentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(commentImageAttachmentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CommentImageAttachmentDTO.write$Self$app_prodRelease(commentImageAttachmentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/CommentImageAttachmentModel;", "Lnet/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((CommentImageAttachmentModel)b0));
        }

        public CommentImageAttachmentDTO from(CommentImageAttachmentModel commentImageAttachmentModel0) {
            A.checkNotNullParameter(commentImageAttachmentModel0, "requestModel");
            return new CommentImageAttachmentDTO(commentImageAttachmentModel0.getName(), commentImageAttachmentModel0.getUrl(), commentImageAttachmentModel0.getMimeType(), commentImageAttachmentModel0.getSize());
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String mimeType;
    private final String name;
    private final long size;
    private final String src;

    static {
        CommentImageAttachmentDTO.Companion = new Companion(null);
    }

    public CommentImageAttachmentDTO(int v, String s, String s1, String s2, long v1, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.name = s;
        this.src = s1;
        this.mimeType = s2;
        this.size = v1;
    }

    public CommentImageAttachmentDTO(String s, String s1, String s2, long v) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "src");
        A.checkNotNullParameter(s2, "mimeType");
        super();
        this.name = s;
        this.src = s1;
        this.mimeType = s2;
        this.size = v;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getSrc() {
        return this.src;
    }

    public static final void write$Self$app_prodRelease(CommentImageAttachmentDTO commentImageAttachmentDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, commentImageAttachmentDTO0.name);
        h0.encodeStringElement(r0, 1, commentImageAttachmentDTO0.src);
        h0.encodeStringElement(r0, 2, commentImageAttachmentDTO0.mimeType);
        h0.encodeLongElement(r0, 3, commentImageAttachmentDTO0.size);
    }
}

