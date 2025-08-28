package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001F2\u00020\u0001:\u0002\u001E\u001FB\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\bHÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO;", "", "icons", "", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationIconDTO;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIcons", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class AppHomeMigrationRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer appHomeMigrationRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = appHomeMigrationRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.AppHomeMigrationRequestDTO", appHomeMigrationRequestDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("icons", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{AppHomeMigrationRequestDTO.$childSerializers[0].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final AppHomeMigrationRequestDTO deserialize(j j0) {
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = AppHomeMigrationRequestDTO.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
            }
            else {
                int v1 = 0;
                List list1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list1 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), list1);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                v = v1;
            }
            f0.endStructure(r0);
            return new AppHomeMigrationRequestDTO(v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((AppHomeMigrationRequestDTO)object0));
        }

        public final void serialize(J8.l l0, AppHomeMigrationRequestDTO appHomeMigrationRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(appHomeMigrationRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            AppHomeMigrationRequestDTO.write$Self$app_prodRelease(appHomeMigrationRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List icons;

    static {
        AppHomeMigrationRequestDTO.Companion = new Companion(null);
        AppHomeMigrationRequestDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(16);
        AppHomeMigrationRequestDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public AppHomeMigrationRequestDTO(int v, List list0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.icons = list0;
    }

    public AppHomeMigrationRequestDTO(List list0) {
        A.checkNotNullParameter(list0, "icons");
        super();
        this.icons = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDTO..serializer.INSTANCE);
    }

    public static b a() {
        return AppHomeMigrationRequestDTO._childSerializers$_anonymous_();
    }

    public final List component1() {
        return this.icons;
    }

    public final AppHomeMigrationRequestDTO copy(List list0) {
        A.checkNotNullParameter(list0, "icons");
        return new AppHomeMigrationRequestDTO(list0);
    }

    public static AppHomeMigrationRequestDTO copy$default(AppHomeMigrationRequestDTO appHomeMigrationRequestDTO0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = appHomeMigrationRequestDTO0.icons;
        }
        return appHomeMigrationRequestDTO0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof AppHomeMigrationRequestDTO ? A.areEqual(this.icons, ((AppHomeMigrationRequestDTO)object0).icons) : false;
    }

    public final List getIcons() {
        return this.icons;
    }

    @Override
    public int hashCode() {
        return this.icons.hashCode();
    }

    @Override
    public String toString() {
        return "AppHomeMigrationRequestDTO(icons=" + this.icons + ")";
    }

    public static final void write$Self$app_prodRelease(AppHomeMigrationRequestDTO appHomeMigrationRequestDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)AppHomeMigrationRequestDTO.$childSerializers[0].getValue()), appHomeMigrationRequestDTO0.icons);
    }
}

