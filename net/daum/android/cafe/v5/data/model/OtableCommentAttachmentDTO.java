package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import com.google.common.base.z;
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
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentTypeModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256BQ\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EB]\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001E\u001A\u00020\u0002H\u0016J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010!\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010\"\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010#\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\t\u0010$\u001A\u00020\u0004H\u00C6\u0003J\t\u0010%\u001A\u00020\fH\u00C6\u0003JW\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\fH\u00C6\u0001J\u0013\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020\u0010H\u00D6\u0001J\t\u0010,\u001A\u00020\u0006H\u00D6\u0001J%\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020\u00002\u0006\u00100\u001A\u0002012\u0006\u00102\u001A\u000203H\u0001\u00A2\u0006\u0002\b4R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0015R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001D\u00A8\u00067"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "seq", "", "name", "", "src", "url", "mimeType", "size", "type", "Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentTypeDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSeq", "()J", "getName", "()Ljava/lang/String;", "getSrc", "getUrl", "getMimeType", "getSize", "getType", "()Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentTypeDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableCommentAttachmentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableCommentAttachmentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableCommentAttachmentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableCommentAttachmentDTO", otableCommentAttachmentDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("seq", false);
            pluginGeneratedSerialDescriptor0.addElement("name", true);
            pluginGeneratedSerialDescriptor0.addElement("src", true);
            pluginGeneratedSerialDescriptor0.addElement("url", true);
            pluginGeneratedSerialDescriptor0.addElement("mimeType", true);
            pluginGeneratedSerialDescriptor0.addElement("size", true);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableCommentAttachmentDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), d0.INSTANCE, arr_l[6].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableCommentAttachmentDTO deserialize(j j0) {
            long v4;
            long v3;
            String s8;
            String s7;
            String s6;
            int v2;
            String s5;
            OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableCommentAttachmentDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                String s2 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                long v1 = f0.decodeLongElement(r0, 5);
                otableCommentAttachmentTypeDTO0 = (OtableCommentAttachmentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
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
                OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO1 = null;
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
                            s10 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, s10);
                            v5 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s11);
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
                            otableCommentAttachmentTypeDTO1 = (OtableCommentAttachmentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), otableCommentAttachmentTypeDTO1);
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
                otableCommentAttachmentTypeDTO0 = otableCommentAttachmentTypeDTO1;
                v3 = v6;
                v4 = v7;
            }
            f0.endStructure(r0);
            return new OtableCommentAttachmentDTO(v2, v3, s8, s7, s6, s5, v4, otableCommentAttachmentTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableCommentAttachmentDTO)object0));
        }

        public final void serialize(J8.l l0, OtableCommentAttachmentDTO otableCommentAttachmentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableCommentAttachmentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableCommentAttachmentDTO.write$Self$app_prodRelease(otableCommentAttachmentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final OtableCommentAttachmentTypeDTO type;
    private final String url;

    static {
        OtableCommentAttachmentDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(4);
        OtableCommentAttachmentDTO.$childSerializers = new l[]{null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0)};
    }

    public OtableCommentAttachmentDTO(int v, long v1, String s, String s1, String s2, String s3, long v2, OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0, D0 d00) {
        if(65 != (v & 65)) {
            t0.throwMissingFieldException(v, 65, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.seq = v1;
        this.name = (v & 2) == 0 ? null : s;
        this.src = (v & 4) == 0 ? null : s1;
        this.url = (v & 8) == 0 ? null : s2;
        this.mimeType = (v & 16) == 0 ? null : s3;
        this.size = (v & 0x20) == 0 ? 0L : v2;
        this.type = otableCommentAttachmentTypeDTO0;
    }

    public OtableCommentAttachmentDTO(long v, String s, String s1, String s2, String s3, long v1, OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0) {
        A.checkNotNullParameter(otableCommentAttachmentTypeDTO0, "type");
        super();
        this.seq = v;
        this.name = s;
        this.src = s1;
        this.url = s2;
        this.mimeType = s3;
        this.size = v1;
        this.type = otableCommentAttachmentTypeDTO0;
    }

    public OtableCommentAttachmentDTO(long v, String s, String s1, String s2, String s3, long v1, OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0, int v2, s s4) {
        this(v, ((v2 & 2) == 0 ? s : null), ((v2 & 4) == 0 ? s1 : null), ((v2 & 8) == 0 ? s2 : null), ((v2 & 16) == 0 ? s3 : null), ((v2 & 0x20) == 0 ? v1 : 0L), otableCommentAttachmentTypeDTO0);
    }

    private static final b _childSerializers$_anonymous_() {
        return OtableCommentAttachmentTypeDTO.Companion.serializer();
    }

    public final long component1() {
        return this.seq;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.src;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.mimeType;
    }

    public final long component6() {
        return this.size;
    }

    public final OtableCommentAttachmentTypeDTO component7() {
        return this.type;
    }

    public final OtableCommentAttachmentDTO copy(long v, String s, String s1, String s2, String s3, long v1, OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0) {
        A.checkNotNullParameter(otableCommentAttachmentTypeDTO0, "type");
        return new OtableCommentAttachmentDTO(v, s, s1, s2, s3, v1, otableCommentAttachmentTypeDTO0);
    }

    public static OtableCommentAttachmentDTO copy$default(OtableCommentAttachmentDTO otableCommentAttachmentDTO0, long v, String s, String s1, String s2, String s3, long v1, OtableCommentAttachmentTypeDTO otableCommentAttachmentTypeDTO0, int v2, Object object0) {
        long v3 = (v2 & 1) == 0 ? v : otableCommentAttachmentDTO0.seq;
        String s4 = (v2 & 2) == 0 ? s : otableCommentAttachmentDTO0.name;
        String s5 = (v2 & 4) == 0 ? s1 : otableCommentAttachmentDTO0.src;
        String s6 = (v2 & 8) == 0 ? s2 : otableCommentAttachmentDTO0.url;
        String s7 = (v2 & 16) == 0 ? s3 : otableCommentAttachmentDTO0.mimeType;
        long v4 = (v2 & 0x20) == 0 ? v1 : otableCommentAttachmentDTO0.size;
        return (v2 & 0x40) == 0 ? otableCommentAttachmentDTO0.copy(v3, s4, s5, s6, s7, v4, otableCommentAttachmentTypeDTO0) : otableCommentAttachmentDTO0.copy(v3, s4, s5, s6, s7, v4, otableCommentAttachmentDTO0.type);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCommentAttachmentDTO)) {
            return false;
        }
        if(this.seq != ((OtableCommentAttachmentDTO)object0).seq) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableCommentAttachmentDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.src, ((OtableCommentAttachmentDTO)object0).src)) {
            return false;
        }
        if(!A.areEqual(this.url, ((OtableCommentAttachmentDTO)object0).url)) {
            return false;
        }
        if(!A.areEqual(this.mimeType, ((OtableCommentAttachmentDTO)object0).mimeType)) {
            return false;
        }
        return this.size == ((OtableCommentAttachmentDTO)object0).size ? this.type == ((OtableCommentAttachmentDTO)object0).type : false;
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

    public final OtableCommentAttachmentTypeDTO getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.seq);
        int v1 = 0;
        int v2 = this.name == null ? 0 : this.name.hashCode();
        int v3 = this.src == null ? 0 : this.src.hashCode();
        int v4 = this.url == null ? 0 : this.url.hashCode();
        String s = this.mimeType;
        if(s != null) {
            v1 = s.hashCode();
        }
        return this.type.hashCode() + androidx.compose.ui.contentcapture.a.c(((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1) * 0x1F, 0x1F, this.size);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableCommentAttachmentModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.type.toModel();
        return new OtableCommentAttachmentModel(this.seq, this.name, (this.src == null ? "" : this.src), (this.url == null ? "" : this.url), this.mimeType, this.size, ((OtableCommentAttachmentTypeModel)a0));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableCommentAttachmentDTO(seq=", this.seq, ", name=", this.name);
        z.z(stringBuilder0, ", src=", this.src, ", url=", this.url);
        stringBuilder0.append(", mimeType=");
        stringBuilder0.append(this.mimeType);
        stringBuilder0.append(", size=");
        stringBuilder0.append(this.size);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtableCommentAttachmentDTO otableCommentAttachmentDTO0, h h0, r r0) {
        l[] arr_l = OtableCommentAttachmentDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, otableCommentAttachmentDTO0.seq);
        if(h0.shouldEncodeElementDefault(r0, 1) || otableCommentAttachmentDTO0.name != null) {
            h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, otableCommentAttachmentDTO0.name);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || otableCommentAttachmentDTO0.src != null) {
            h0.encodeNullableSerializableElement(r0, 2, I0.INSTANCE, otableCommentAttachmentDTO0.src);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || otableCommentAttachmentDTO0.url != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, otableCommentAttachmentDTO0.url);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || otableCommentAttachmentDTO0.mimeType != null) {
            h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, otableCommentAttachmentDTO0.mimeType);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || otableCommentAttachmentDTO0.size != 0L) {
            h0.encodeLongElement(r0, 5, otableCommentAttachmentDTO0.size);
        }
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)arr_l[6].getValue()), otableCommentAttachmentDTO0.type);
    }
}

