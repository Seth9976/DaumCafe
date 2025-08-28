package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CheckCreateOtableLimitModel;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001B\u001CB\u001B\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J%\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0019H\u0001¢\u0006\u0002\b\u001AR\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CheckCreateOtableLimitModel;", "limitTypeOfUser", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "tableCreationLimitPolicy", "Lnet/daum/android/cafe/v5/data/model/TableCreationLimitPolicyDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableCreationLimitPolicyDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableCreationLimitPolicyDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLimitTypeOfUser", "()Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "getTableCreationLimitPolicy", "()Lnet/daum/android/cafe/v5/data/model/TableCreationLimitPolicyDTO;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CheckCreateOtableLimitDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer checkCreateOtableLimitDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = checkCreateOtableLimitDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.CheckCreateOtableLimitDTO", checkCreateOtableLimitDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("limitTypeOfUser", true);
            pluginGeneratedSerialDescriptor0.addElement("tableCreationLimitPolicy", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I8.a.getNullable(((b)CheckCreateOtableLimitDTO.$childSerializers[0].getValue())), net.daum.android.cafe.v5.data.model.TableCreationLimitPolicyDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CheckCreateOtableLimitDTO deserialize(j j0) {
            int v;
            TableCreationLimitPolicyDTO tableCreationLimitPolicyDTO0;
            LimitTypeOfUserDTO limitTypeOfUserDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CheckCreateOtableLimitDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                limitTypeOfUserDTO0 = (LimitTypeOfUserDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                tableCreationLimitPolicyDTO0 = (TableCreationLimitPolicyDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableCreationLimitPolicyDTO..serializer.INSTANCE, null);
                v = 3;
            }
            else {
                int v1 = 0;
                LimitTypeOfUserDTO limitTypeOfUserDTO1 = null;
                TableCreationLimitPolicyDTO tableCreationLimitPolicyDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            limitTypeOfUserDTO1 = (LimitTypeOfUserDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), limitTypeOfUserDTO1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            tableCreationLimitPolicyDTO1 = (TableCreationLimitPolicyDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableCreationLimitPolicyDTO..serializer.INSTANCE, tableCreationLimitPolicyDTO1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                limitTypeOfUserDTO0 = limitTypeOfUserDTO1;
                tableCreationLimitPolicyDTO0 = tableCreationLimitPolicyDTO1;
                v = v1;
            }
            f0.endStructure(r0);
            return new CheckCreateOtableLimitDTO(v, limitTypeOfUserDTO0, tableCreationLimitPolicyDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CheckCreateOtableLimitDTO)object0));
        }

        public final void serialize(J8.l l0, CheckCreateOtableLimitDTO checkCreateOtableLimitDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(checkCreateOtableLimitDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CheckCreateOtableLimitDTO.write$Self$app_prodRelease(checkCreateOtableLimitDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final LimitTypeOfUserDTO limitTypeOfUser;
    private final TableCreationLimitPolicyDTO tableCreationLimitPolicy;

    static {
        CheckCreateOtableLimitDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(11);
        CheckCreateOtableLimitDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, g0), null};
    }

    public CheckCreateOtableLimitDTO(int v, LimitTypeOfUserDTO limitTypeOfUserDTO0, TableCreationLimitPolicyDTO tableCreationLimitPolicyDTO0, D0 d00) {
        if(2 != (v & 2)) {
            t0.throwMissingFieldException(v, 2, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.limitTypeOfUser = (v & 1) == 0 ? null : limitTypeOfUserDTO0;
        this.tableCreationLimitPolicy = tableCreationLimitPolicyDTO0;
    }

    public CheckCreateOtableLimitDTO(LimitTypeOfUserDTO limitTypeOfUserDTO0, TableCreationLimitPolicyDTO tableCreationLimitPolicyDTO0) {
        A.checkNotNullParameter(tableCreationLimitPolicyDTO0, "tableCreationLimitPolicy");
        super();
        this.limitTypeOfUser = limitTypeOfUserDTO0;
        this.tableCreationLimitPolicy = tableCreationLimitPolicyDTO0;
    }

    public CheckCreateOtableLimitDTO(LimitTypeOfUserDTO limitTypeOfUserDTO0, TableCreationLimitPolicyDTO tableCreationLimitPolicyDTO0, int v, s s0) {
        if((v & 1) != 0) {
            limitTypeOfUserDTO0 = null;
        }
        this(limitTypeOfUserDTO0, tableCreationLimitPolicyDTO0);
    }

    private static final b _childSerializers$_anonymous_() {
        return LimitTypeOfUserDTO.Companion.serializer();
    }

    public static b a() {
        return CheckCreateOtableLimitDTO._childSerializers$_anonymous_();
    }

    public final LimitTypeOfUserDTO getLimitTypeOfUser() {
        return this.limitTypeOfUser;
    }

    public final TableCreationLimitPolicyDTO getTableCreationLimitPolicy() {
        return this.tableCreationLimitPolicy;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public CheckCreateOtableLimitModel toModel() {
        return this.limitTypeOfUser == null ? new CheckCreateOtableLimitModel(null, this.tableCreationLimitPolicy.toModel()) : new CheckCreateOtableLimitModel(((LimitTypeOfUserModel)this.limitTypeOfUser.toModel()), this.tableCreationLimitPolicy.toModel());
    }

    public static final void write$Self$app_prodRelease(CheckCreateOtableLimitDTO checkCreateOtableLimitDTO0, h h0, r r0) {
        l[] arr_l = CheckCreateOtableLimitDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || checkCreateOtableLimitDTO0.limitTypeOfUser != null) {
            h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)arr_l[0].getValue()), checkCreateOtableLimitDTO0.limitTypeOfUser);
        }
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableCreationLimitPolicyDTO..serializer.INSTANCE, checkCreateOtableLimitDTO0.tableCreationLimitPolicy);
    }
}

