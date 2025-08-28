package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.FavoriteTableInfoModel;
import net.daum.android.cafe.v5.domain.model.FavoriteTableTypeModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*+B#\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB9\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\u0010\u0010\u0019\u001A\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J.\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001BJ\u0013\u0010\u001C\u001A\u00020\b2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\fHÖ\u0001J\t\u0010 \u001A\u00020!HÖ\u0001J%\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001A\u0004\b\u0007\u0010\u0014¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableInfoModel;", "type", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "table", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "isExistNewPost", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;", "getTable", "()Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toModel", "component1", "component2", "component3", "copy", "(Lnet/daum/android/cafe/v5/data/model/FavoriteTableTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO;", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class FavoriteTableInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer favoriteTableInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = favoriteTableInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.FavoriteTableInfoDTO", favoriteTableInfoDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("isExistNewPost", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{FavoriteTableInfoDTO.$childSerializers[0].getValue(), net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, I8.a.getNullable(i.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final FavoriteTableInfoDTO deserialize(j j0) {
            int v;
            Boolean boolean0;
            TableSummaryDTO tableSummaryDTO0;
            FavoriteTableTypeDTO favoriteTableTypeDTO1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = FavoriteTableInfoDTO.$childSerializers;
            FavoriteTableTypeDTO favoriteTableTypeDTO0 = null;
            if(f0.decodeSequentially()) {
                favoriteTableTypeDTO1 = (FavoriteTableTypeDTO)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                tableSummaryDTO0 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, null);
                boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, null);
                v = 7;
            }
            else {
                int v1 = 0;
                TableSummaryDTO tableSummaryDTO1 = null;
                Boolean boolean1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            favoriteTableTypeDTO0 = (FavoriteTableTypeDTO)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), favoriteTableTypeDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            tableSummaryDTO1 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, tableSummaryDTO1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            boolean1 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, boolean1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                favoriteTableTypeDTO1 = favoriteTableTypeDTO0;
                tableSummaryDTO0 = tableSummaryDTO1;
                boolean0 = boolean1;
            }
            f0.endStructure(r0);
            return new FavoriteTableInfoDTO(v, favoriteTableTypeDTO1, tableSummaryDTO0, boolean0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((FavoriteTableInfoDTO)object0));
        }

        public final void serialize(J8.l l0, FavoriteTableInfoDTO favoriteTableInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(favoriteTableInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            FavoriteTableInfoDTO.write$Self$app_prodRelease(favoriteTableInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final Boolean isExistNewPost;
    private final TableSummaryDTO table;
    private final FavoriteTableTypeDTO type;

    static {
        FavoriteTableInfoDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(25);
        FavoriteTableInfoDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, g0), null, null};
    }

    public FavoriteTableInfoDTO(int v, FavoriteTableTypeDTO favoriteTableTypeDTO0, TableSummaryDTO tableSummaryDTO0, Boolean boolean0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.type = favoriteTableTypeDTO0;
        this.table = tableSummaryDTO0;
        if((v & 4) == 0) {
            this.isExistNewPost = Boolean.FALSE;
            return;
        }
        this.isExistNewPost = boolean0;
    }

    public FavoriteTableInfoDTO(FavoriteTableTypeDTO favoriteTableTypeDTO0, TableSummaryDTO tableSummaryDTO0, Boolean boolean0) {
        A.checkNotNullParameter(favoriteTableTypeDTO0, "type");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        super();
        this.type = favoriteTableTypeDTO0;
        this.table = tableSummaryDTO0;
        this.isExistNewPost = boolean0;
    }

    public FavoriteTableInfoDTO(FavoriteTableTypeDTO favoriteTableTypeDTO0, TableSummaryDTO tableSummaryDTO0, Boolean boolean0, int v, s s0) {
        if((v & 4) != 0) {
            boolean0 = Boolean.FALSE;
        }
        this(favoriteTableTypeDTO0, tableSummaryDTO0, boolean0);
    }

    private static final b _childSerializers$_anonymous_() {
        return FavoriteTableTypeDTO.Companion.serializer();
    }

    public static b a() {
        return FavoriteTableInfoDTO._childSerializers$_anonymous_();
    }

    public final FavoriteTableTypeDTO component1() {
        return this.type;
    }

    public final TableSummaryDTO component2() {
        return this.table;
    }

    public final Boolean component3() {
        return this.isExistNewPost;
    }

    public final FavoriteTableInfoDTO copy(FavoriteTableTypeDTO favoriteTableTypeDTO0, TableSummaryDTO tableSummaryDTO0, Boolean boolean0) {
        A.checkNotNullParameter(favoriteTableTypeDTO0, "type");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        return new FavoriteTableInfoDTO(favoriteTableTypeDTO0, tableSummaryDTO0, boolean0);
    }

    public static FavoriteTableInfoDTO copy$default(FavoriteTableInfoDTO favoriteTableInfoDTO0, FavoriteTableTypeDTO favoriteTableTypeDTO0, TableSummaryDTO tableSummaryDTO0, Boolean boolean0, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteTableTypeDTO0 = favoriteTableInfoDTO0.type;
        }
        if((v & 2) != 0) {
            tableSummaryDTO0 = favoriteTableInfoDTO0.table;
        }
        if((v & 4) != 0) {
            boolean0 = favoriteTableInfoDTO0.isExistNewPost;
        }
        return favoriteTableInfoDTO0.copy(favoriteTableTypeDTO0, tableSummaryDTO0, boolean0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FavoriteTableInfoDTO)) {
            return false;
        }
        if(this.type != ((FavoriteTableInfoDTO)object0).type) {
            return false;
        }
        return A.areEqual(this.table, ((FavoriteTableInfoDTO)object0).table) ? A.areEqual(this.isExistNewPost, ((FavoriteTableInfoDTO)object0).isExistNewPost) : false;
    }

    public final TableSummaryDTO getTable() {
        return this.table;
    }

    public final FavoriteTableTypeDTO getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = this.type.hashCode();
        int v1 = this.table.hashCode();
        return this.isExistNewPost == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.isExistNewPost.hashCode();
    }

    public final Boolean isExistNewPost() {
        return this.isExistNewPost;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public FavoriteTableInfoModel toModel() {
        FavoriteTableTypeModel favoriteTableTypeModel0 = (FavoriteTableTypeModel)this.type.toModel();
        OffsetDateTime offsetDateTime0 = OffsetDateTime.now(ZoneOffset.UTC);
        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
        TableSummaryModel tableSummaryModel0 = this.table.toModel();
        return this.isExistNewPost == null ? new FavoriteTableInfoModel(favoriteTableTypeModel0, offsetDateTime0, tableSummaryModel0, false) : new FavoriteTableInfoModel(favoriteTableTypeModel0, offsetDateTime0, tableSummaryModel0, this.isExistNewPost.booleanValue());
    }

    @Override
    public String toString() {
        return "FavoriteTableInfoDTO(type=" + this.type + ", table=" + this.table + ", isExistNewPost=" + this.isExistNewPost + ")";
    }

    public static final void write$Self$app_prodRelease(FavoriteTableInfoDTO favoriteTableInfoDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)FavoriteTableInfoDTO.$childSerializers[0].getValue()), favoriteTableInfoDTO0.type);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, favoriteTableInfoDTO0.table);
        if(h0.shouldEncodeElementDefault(r0, 2) || !A.areEqual(favoriteTableInfoDTO0.isExistNewPost, Boolean.FALSE)) {
            h0.encodeNullableSerializableElement(r0, 2, i.INSTANCE, favoriteTableInfoDTO0.isExistNewPost);
        }
    }
}

