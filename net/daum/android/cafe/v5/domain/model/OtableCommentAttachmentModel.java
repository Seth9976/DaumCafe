package net.daum.android.cafe.v5.domain.model;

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
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&BC\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rB]\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0014R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "seq", "", "name", "", "src", "url", "mimeType", "size", "type", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentTypeModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentTypeModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentTypeModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSeq", "()J", "getName", "()Ljava/lang/String;", "getSrc", "getUrl", "getMimeType", "getSize", "getType", "()Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentTypeModel;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCommentAttachmentModel implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCommentAttachmentModel$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCommentAttachmentModel$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel", otableCommentAttachmentModel$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("seq", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("src", false);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("mimeType", false);
            pluginGeneratedSerialDescriptor0.addElement("size", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableCommentAttachmentModel.$childSerializers;
            return new b[]{d0.INSTANCE, I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(I0.INSTANCE), d0.INSTANCE, arr_l[6].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCommentAttachmentModel deserialize(j j0) {
            long v4;
            long v3;
            String s8;
            String s7;
            String s6;
            int v2;
            String s5;
            OtableCommentAttachmentTypeModel otableCommentAttachmentTypeModel0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableCommentAttachmentModel.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                long v1 = f0.decodeLongElement(r0, 5);
                otableCommentAttachmentTypeModel0 = (OtableCommentAttachmentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                s5 = s4;
                v2 = 0x7F;
                s6 = s3;
                s7 = s2;
                s8 = s1;
                v3 = v;
                v4 = v1;
            }
            else {
                int v5 = 0;
                String s9 = null;
                OtableCommentAttachmentTypeModel otableCommentAttachmentTypeModel1 = null;
                long v6 = 0L;
                long v7 = 0L;
                String s10 = null;
                String s11 = null;
                boolean z = true;
                while(z) {
                    int v8 = f0.decodeElementIndex(r0);
                    switch(v8) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v6 = f0.decodeLongElement(r0, 0);
                            v5 |= 1;
                            break;
                        }
                        case 1: {
                            s = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, s);
                            v5 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v5 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = f0.decodeStringElement(r0, 3);
                            v5 |= 8;
                            break;
                        }
                        case 4: {
                            s9 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s9);
                            v5 |= 16;
                            break;
                        }
                        case 5: {
                            v7 = f0.decodeLongElement(r0, 5);
                            v5 |= 0x20;
                            break;
                        }
                        case 6: {
                            otableCommentAttachmentTypeModel1 = (OtableCommentAttachmentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), otableCommentAttachmentTypeModel1);
                            v5 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v8);
                        }
                    }
                }
                v2 = v5;
                s8 = s;
                s7 = s10;
                s6 = s11;
                s5 = s9;
                otableCommentAttachmentTypeModel0 = otableCommentAttachmentTypeModel1;
                v3 = v6;
                v4 = v7;
            }
            f0.endStructure(r0);
            return new OtableCommentAttachmentModel(v2, v3, s8, s7, s6, s5, v4, otableCommentAttachmentTypeModel0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableCommentAttachmentModel)object0));
        }

        public final void serialize(J8.l l0, OtableCommentAttachmentModel otableCommentAttachmentModel0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCommentAttachmentModel0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCommentAttachmentModel.write$Self$app_prodRelease(otableCommentAttachmentModel0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String mimeType;
    private final String name;
    private final long seq;
    private final long size;
    private final String src;
    private final OtableCommentAttachmentTypeModel type;
    private final String url;

    static {
        OtableCommentAttachmentModel.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(17);
        OtableCommentAttachmentModel.$childSerializers = new l[]{null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public OtableCommentAttachmentModel(int v, long v1, String s, String s1, String s2, String s3, long v2, OtableCommentAttachmentTypeModel otableCommentAttachmentTypeModel0, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.seq = v1;
        this.name = s;
        this.src = s1;
        this.url = s2;
        this.mimeType = s3;
        this.size = v2;
        this.type = otableCommentAttachmentTypeModel0;
    }

    public OtableCommentAttachmentModel(long v, String s, String s1, String s2, String s3, long v1, OtableCommentAttachmentTypeModel otableCommentAttachmentTypeModel0) {
        A.checkNotNullParameter(s1, "src");
        A.checkNotNullParameter(s2, "url");
        A.checkNotNullParameter(otableCommentAttachmentTypeModel0, "type");
        super();
        this.seq = v;
        this.name = s;
        this.src = s1;
        this.url = s2;
        this.mimeType = s3;
        this.size = v1;
        this.type = otableCommentAttachmentTypeModel0;
    }

    private static final b _childSerializers$_anonymous_() {
        return OtableCommentAttachmentTypeModel.Companion.serializer();
    }

    public static b a() {
        return OtableCommentAttachmentModel._childSerializers$_anonymous_();
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSeq() {
        return this.seq;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getSrc() {
        return this.src;
    }

    public final OtableCommentAttachmentTypeModel getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public static final void write$Self$app_prodRelease(OtableCommentAttachmentModel otableCommentAttachmentModel0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, otableCommentAttachmentModel0.seq);
        h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, otableCommentAttachmentModel0.name);
        h0.encodeStringElement(r0, 2, otableCommentAttachmentModel0.src);
        h0.encodeStringElement(r0, 3, otableCommentAttachmentModel0.url);
        h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, otableCommentAttachmentModel0.mimeType);
        h0.encodeLongElement(r0, 5, otableCommentAttachmentModel0.size);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)OtableCommentAttachmentModel.$childSerializers[6].getValue()), otableCommentAttachmentModel0.type);
    }
}

