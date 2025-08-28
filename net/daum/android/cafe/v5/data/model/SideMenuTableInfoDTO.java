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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SideMenuTableInfoModel;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001E2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001D\u001EB+\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0014\u001A\u00020\u0002H\u0016J%\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001BH\u0001¢\u0006\u0002\b\u001CR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SideMenuTableInfoModel;", "table", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;", "isExistNewPost", "", "isFavorite", "newPostAlimOn", "<init>", "(Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;ZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;ZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTable", "()Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;", "()Z", "getNewPostAlimOn", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class SideMenuTableInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer sideMenuTableInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = sideMenuTableInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SideMenuTableInfoDTO", sideMenuTableInfoDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("isExistNewPost", false);
            pluginGeneratedSerialDescriptor0.addElement("isFavorite", true);
            pluginGeneratedSerialDescriptor0.addElement("newPostAlimOn", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.SideMenuTableDTO..serializer.INSTANCE, i.INSTANCE, i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final SideMenuTableInfoDTO deserialize(j j0) {
            int v;
            boolean z4;
            boolean z3;
            boolean z2;
            SideMenuTableDTO sideMenuTableDTO1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                SideMenuTableDTO sideMenuTableDTO0 = (SideMenuTableDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.SideMenuTableDTO..serializer.INSTANCE, null);
                boolean z = f0.decodeBooleanElement(r0, 1);
                boolean z1 = f0.decodeBooleanElement(r0, 2);
                sideMenuTableDTO1 = sideMenuTableDTO0;
                z2 = f0.decodeBooleanElement(r0, 3);
                z3 = z1;
                z4 = z;
                v = 15;
            }
            else {
                boolean z5 = false;
                boolean z6 = false;
                int v1 = 0;
                SideMenuTableDTO sideMenuTableDTO2 = null;
                boolean z7 = false;
                boolean z8 = true;
                while(z8) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z8 = false;
                            break;
                        }
                        case 0: {
                            sideMenuTableDTO2 = (SideMenuTableDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.SideMenuTableDTO..serializer.INSTANCE, sideMenuTableDTO2);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            z6 = f0.decodeBooleanElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z7 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            z5 = f0.decodeBooleanElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z2 = z5;
                z3 = z7;
                z4 = z6;
                v = v1;
                sideMenuTableDTO1 = sideMenuTableDTO2;
            }
            f0.endStructure(r0);
            return new SideMenuTableInfoDTO(v, sideMenuTableDTO1, z4, z3, z2, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((SideMenuTableInfoDTO)object0));
        }

        public final void serialize(l l0, SideMenuTableInfoDTO sideMenuTableInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(sideMenuTableInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            SideMenuTableInfoDTO.write$Self$app_prodRelease(sideMenuTableInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean isExistNewPost;
    private final boolean isFavorite;
    private final boolean newPostAlimOn;
    private final SideMenuTableDTO table;

    static {
        SideMenuTableInfoDTO.Companion = new Companion(null);
    }

    public SideMenuTableInfoDTO(int v, SideMenuTableDTO sideMenuTableDTO0, boolean z, boolean z1, boolean z2, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.table = sideMenuTableDTO0;
        this.isExistNewPost = z;
        this.isFavorite = (v & 4) == 0 ? false : z1;
        if((v & 8) == 0) {
            this.newPostAlimOn = false;
            return;
        }
        this.newPostAlimOn = z2;
    }

    public SideMenuTableInfoDTO(SideMenuTableDTO sideMenuTableDTO0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(sideMenuTableDTO0, "table");
        super();
        this.table = sideMenuTableDTO0;
        this.isExistNewPost = z;
        this.isFavorite = z1;
        this.newPostAlimOn = z2;
    }

    public SideMenuTableInfoDTO(SideMenuTableDTO sideMenuTableDTO0, boolean z, boolean z1, boolean z2, int v, s s0) {
        if((v & 4) != 0) {
            z1 = false;
        }
        if((v & 8) != 0) {
            z2 = false;
        }
        this(sideMenuTableDTO0, z, z1, z2);
    }

    public final boolean getNewPostAlimOn() {
        return this.newPostAlimOn;
    }

    public final SideMenuTableDTO getTable() {
        return this.table;
    }

    public final boolean isExistNewPost() {
        return this.isExistNewPost;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SideMenuTableInfoModel toModel() {
        return new SideMenuTableInfoModel(this.table.toModel(), this.isExistNewPost, this.isFavorite, this.newPostAlimOn);
    }

    public static final void write$Self$app_prodRelease(SideMenuTableInfoDTO sideMenuTableInfoDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.SideMenuTableDTO..serializer.INSTANCE, sideMenuTableInfoDTO0.table);
        h0.encodeBooleanElement(r0, 1, sideMenuTableInfoDTO0.isExistNewPost);
        if(h0.shouldEncodeElementDefault(r0, 2) || sideMenuTableInfoDTO0.isFavorite) {
            h0.encodeBooleanElement(r0, 2, sideMenuTableInfoDTO0.isFavorite);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || sideMenuTableInfoDTO0.newPostAlimOn) {
            h0.encodeBooleanElement(r0, 3, sideMenuTableInfoDTO0.newPostAlimOn);
        }
    }
}

