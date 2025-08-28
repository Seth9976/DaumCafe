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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.FilesizeModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000BJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0004HÆ\u0003J\u001D\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u0004HÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u001C\u0010\u0003\u001A\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000E\n\u0000\u0012\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000FR\u001C\u0010\u0005\u001A\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000E\n\u0000\u0012\u0004\b\u0010\u0010\r\u001A\u0004\b\u0011\u0010\u000F¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/FilesizeModel;", "original", "", "service", "<init>", "(II)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOriginal$annotations", "()V", "getOriginal", "()I", "getService$annotations", "getService", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class FileSizeDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/FileSizeDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer fileSizeDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = fileSizeDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.FileSizeDTO", fileSizeDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("original", false);
            pluginGeneratedSerialDescriptor0.addElement("service", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{S.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final FileSizeDTO deserialize(j j0) {
            int v2;
            int v1;
            int v;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                v = f0.decodeIntElement(r0, 0);
                v1 = f0.decodeIntElement(r0, 1);
                v2 = 3;
            }
            else {
                v = 0;
                int v3 = 0;
                int v4 = 0;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v = f0.decodeIntElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            v3 = f0.decodeIntElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new FileSizeDTO(v2, v, v1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((FileSizeDTO)object0));
        }

        public final void serialize(l l0, FileSizeDTO fileSizeDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(fileSizeDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            FileSizeDTO.write$Self$app_prodRelease(fileSizeDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FileSizeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int original;
    private final int service;

    static {
        FileSizeDTO.Companion = new Companion(null);
    }

    public FileSizeDTO(int v, int v1) {
        super();
        this.original = v;
        this.service = v1;
    }

    public FileSizeDTO(int v, int v1, int v2, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.original = v1;
        this.service = v2;
    }

    public final int component1() {
        return this.original;
    }

    public final int component2() {
        return this.service;
    }

    public final FileSizeDTO copy(int v, int v1) {
        return new FileSizeDTO(v, v1);
    }

    public static FileSizeDTO copy$default(FileSizeDTO fileSizeDTO0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = fileSizeDTO0.original;
        }
        if((v2 & 2) != 0) {
            v1 = fileSizeDTO0.service;
        }
        return fileSizeDTO0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FileSizeDTO)) {
            return false;
        }
        return this.original == ((FileSizeDTO)object0).original ? this.service == ((FileSizeDTO)object0).service : false;
    }

    public final int getOriginal() {
        return this.original;
    }

    public static void getOriginal$annotations() {
    }

    public final int getService() {
        return this.service;
    }

    public static void getService$annotations() {
    }

    @Override
    public int hashCode() {
        return this.service + this.original * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public FilesizeModel toModel() {
        return new FilesizeModel(this.original, this.service);
    }

    @Override
    public String toString() {
        return "FileSizeDTO(original=" + this.original + ", service=" + this.service + ")";
    }

    public static final void write$Self$app_prodRelease(FileSizeDTO fileSizeDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, fileSizeDTO0.original);
        h0.encodeIntElement(r0, 1, fileSizeDTO0.service);
    }
}

