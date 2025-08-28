package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.ExploreOtableModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002EFBg\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\u000E\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u00A2\u0006\u0004\b\u0015\u0010\u0016B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0017\u001A\u00020\f\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\n\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\u000E\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u0015\u0010\u001AJ\b\u0010+\u001A\u00020\u0002H\u0016J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\u0006H\u00C6\u0003J\t\u0010.\u001A\u00020\bH\u00C6\u0003J\t\u0010/\u001A\u00020\bH\u00C6\u0003J\t\u00100\u001A\u00020\bH\u00C6\u0003J\t\u00101\u001A\u00020\fH\u00C6\u0003J\t\u00102\u001A\u00020\fH\u00C6\u0003J\t\u00103\u001A\u00020\u0004H\u00C6\u0003J\t\u00104\u001A\u00020\u0010H\u00C6\u0003J\t\u00105\u001A\u00020\u0010H\u00C6\u0003J\u0011\u00106\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u00C6\u0003J\u007F\u00107\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\u00042\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\u00102\u0010\b\u0002\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u00C6\u0001J\u0013\u00108\u001A\u00020\u00102\b\u00109\u001A\u0004\u0018\u00010:H\u00D6\u0003J\t\u0010;\u001A\u00020\fH\u00D6\u0001J\t\u0010<\u001A\u00020\bH\u00D6\u0001J%\u0010=\u001A\u00020>2\u0006\u0010?\u001A\u00020\u00002\u0006\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020CH\u0001\u00A2\u0006\u0002\bDR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\t\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010 R\u0011\u0010\n\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010 R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\r\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$R\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001CR\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\'R\u0011\u0010\u0011\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\'R\u0019\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*\u00A8\u0006G"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ExploreOtableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/ExploreOtableModel;", "tableId", "", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "name", "", "imageUrl", "description", "favoriteUserCount", "", "guestCount", "postCount", "isFavorite", "", "newPostAlimOn", "recentPosts", "", "Lnet/daum/android/cafe/v5/data/model/TableExploreNewPostItemDTO;", "<init>", "(JLnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJZZLjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJZZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getName", "()Ljava/lang/String;", "getImageUrl", "getDescription", "getFavoriteUserCount", "()I", "getGuestCount", "getPostCount", "()Z", "getNewPostAlimOn", "getRecentPosts", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class ExploreOtableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/ExploreOtableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/ExploreOtableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer exploreOtableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = exploreOtableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.ExploreOtableDTO", exploreOtableDTO$$serializer0, 11);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteUserCount", false);
            pluginGeneratedSerialDescriptor0.addElement("guestCount", false);
            pluginGeneratedSerialDescriptor0.addElement("postCount", false);
            pluginGeneratedSerialDescriptor0.addElement("isFavorite", false);
            pluginGeneratedSerialDescriptor0.addElement("newPostAlimOn", false);
            pluginGeneratedSerialDescriptor0.addElement("recentPosts", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(((b)ExploreOtableDTO.$childSerializers[10].getValue()));
            return new b[]{d0.INSTANCE, TableTypeDTO.Companion, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, d0.INSTANCE, i.INSTANCE, i.INSTANCE, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final ExploreOtableDTO deserialize(j j0) {
            long v9;
            long v8;
            String s5;
            String s4;
            int v7;
            String s3;
            int v6;
            int v5;
            boolean z3;
            boolean z2;
            TableTypeDTO tableTypeDTO1;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = ExploreOtableDTO.$childSerializers;
            int v = 0;
            if(f0.decodeSequentially()) {
                long v1 = f0.decodeLongElement(r0, 0);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 1, TableTypeDTO.Companion, null);
                String s = f0.decodeStringElement(r0, 2);
                String s1 = f0.decodeStringElement(r0, 3);
                String s2 = f0.decodeStringElement(r0, 4);
                int v2 = f0.decodeIntElement(r0, 5);
                int v3 = f0.decodeIntElement(r0, 6);
                long v4 = f0.decodeLongElement(r0, 7);
                boolean z = f0.decodeBooleanElement(r0, 8);
                boolean z1 = f0.decodeBooleanElement(r0, 9);
                list0 = (List)f0.decodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                tableTypeDTO1 = tableTypeDTO0;
                z2 = z1;
                z3 = z;
                v5 = v3;
                v6 = v2;
                s3 = s1;
                v7 = 0x7FF;
                s4 = s2;
                s5 = s;
                v8 = v4;
                v9 = v1;
            }
            else {
                boolean z4 = false;
                List list1 = null;
                TableTypeDTO tableTypeDTO2 = null;
                String s6 = null;
                String s7 = null;
                String s8 = null;
                long v10 = 0L;
                long v11 = 0L;
                boolean z5 = false;
                int v12 = 0;
                int v13 = 0;
                boolean z6 = true;
                while(z6) {
                    int v14 = f0.decodeElementIndex(r0);
                    switch(v14) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            v11 = f0.decodeLongElement(r0, 0);
                            v |= 1;
                            break;
                        }
                        case 1: {
                            v |= 2;
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 1, TableTypeDTO.Companion, tableTypeDTO2);
                            break;
                        }
                        case 2: {
                            s6 = f0.decodeStringElement(r0, 2);
                            v |= 4;
                            break;
                        }
                        case 3: {
                            s7 = f0.decodeStringElement(r0, 3);
                            v |= 8;
                            break;
                        }
                        case 4: {
                            s8 = f0.decodeStringElement(r0, 4);
                            v |= 16;
                            break;
                        }
                        case 5: {
                            v13 = f0.decodeIntElement(r0, 5);
                            v |= 0x20;
                            break;
                        }
                        case 6: {
                            v12 = f0.decodeIntElement(r0, 6);
                            v |= 0x40;
                            break;
                        }
                        case 7: {
                            v10 = f0.decodeLongElement(r0, 7);
                            v |= 0x80;
                            break;
                        }
                        case 8: {
                            z5 = f0.decodeBooleanElement(r0, 8);
                            v |= 0x100;
                            break;
                        }
                        case 9: {
                            z4 = f0.decodeBooleanElement(r0, 9);
                            v |= 0x200;
                            break;
                        }
                        case 10: {
                            list1 = (List)f0.decodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), list1);
                            v |= 0x400;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v14);
                        }
                    }
                }
                z2 = z4;
                tableTypeDTO1 = tableTypeDTO2;
                list0 = list1;
                v7 = v;
                z3 = z5;
                v5 = v12;
                v6 = v13;
                v8 = v10;
                s5 = s6;
                s3 = s7;
                s4 = s8;
                v9 = v11;
            }
            f0.endStructure(r0);
            return new ExploreOtableDTO(v7, v9, tableTypeDTO1, s5, s3, s4, v6, v5, v8, z3, z2, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((ExploreOtableDTO)object0));
        }

        public final void serialize(J8.l l0, ExploreOtableDTO exploreOtableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(exploreOtableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            ExploreOtableDTO.write$Self$app_prodRelease(exploreOtableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ExploreOtableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/ExploreOtableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String description;
    private final int favoriteUserCount;
    private final int guestCount;
    private final String imageUrl;
    private final boolean isFavorite;
    private final String name;
    private final boolean newPostAlimOn;
    private final long postCount;
    private final List recentPosts;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        ExploreOtableDTO.Companion = new Companion(null);
        ExploreOtableDTO.$stable = 8;
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(24);
        ExploreOtableDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, g0)};
    }

    public ExploreOtableDTO(int v, long v1, TableTypeDTO tableTypeDTO0, String s, String s1, String s2, int v2, int v3, long v4, boolean z, boolean z1, List list0, D0 d00) {
        if(0x7FF != (v & 0x7FF)) {
            t0.throwMissingFieldException(v, 0x7FF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.tableType = tableTypeDTO0;
        this.name = s;
        this.imageUrl = s1;
        this.description = s2;
        this.favoriteUserCount = v2;
        this.guestCount = v3;
        this.postCount = v4;
        this.isFavorite = z;
        this.newPostAlimOn = z1;
        this.recentPosts = list0;
    }

    public ExploreOtableDTO(long v, TableTypeDTO tableTypeDTO0, String s, String s1, String s2, int v1, int v2, long v3, boolean z, boolean z1, List list0) {
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "description");
        super();
        this.tableId = v;
        this.tableType = tableTypeDTO0;
        this.name = s;
        this.imageUrl = s1;
        this.description = s2;
        this.favoriteUserCount = v1;
        this.guestCount = v2;
        this.postCount = v3;
        this.isFavorite = z;
        this.newPostAlimOn = z1;
        this.recentPosts = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.TableExploreNewPostItemDTO..serializer.INSTANCE);
    }

    public static b a() {
        return ExploreOtableDTO._childSerializers$_anonymous_();
    }

    public final long component1() {
        return this.tableId;
    }

    public final boolean component10() {
        return this.newPostAlimOn;
    }

    public final List component11() {
        return this.recentPosts;
    }

    public final TableTypeDTO component2() {
        return this.tableType;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final String component5() {
        return this.description;
    }

    public final int component6() {
        return this.favoriteUserCount;
    }

    public final int component7() {
        return this.guestCount;
    }

    public final long component8() {
        return this.postCount;
    }

    public final boolean component9() {
        return this.isFavorite;
    }

    public final ExploreOtableDTO copy(long v, TableTypeDTO tableTypeDTO0, String s, String s1, String s2, int v1, int v2, long v3, boolean z, boolean z1, List list0) {
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "description");
        return new ExploreOtableDTO(v, tableTypeDTO0, s, s1, s2, v1, v2, v3, z, z1, list0);
    }

    public static ExploreOtableDTO copy$default(ExploreOtableDTO exploreOtableDTO0, long v, TableTypeDTO tableTypeDTO0, String s, String s1, String s2, int v1, int v2, long v3, boolean z, boolean z1, List list0, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : exploreOtableDTO0.tableId;
        TableTypeDTO tableTypeDTO1 = (v4 & 2) == 0 ? tableTypeDTO0 : exploreOtableDTO0.tableType;
        String s3 = (v4 & 4) == 0 ? s : exploreOtableDTO0.name;
        String s4 = (v4 & 8) == 0 ? s1 : exploreOtableDTO0.imageUrl;
        String s5 = (v4 & 16) == 0 ? s2 : exploreOtableDTO0.description;
        int v6 = (v4 & 0x20) == 0 ? v1 : exploreOtableDTO0.favoriteUserCount;
        int v7 = (v4 & 0x40) == 0 ? v2 : exploreOtableDTO0.guestCount;
        long v8 = (v4 & 0x80) == 0 ? v3 : exploreOtableDTO0.postCount;
        boolean z2 = (v4 & 0x100) == 0 ? z : exploreOtableDTO0.isFavorite;
        boolean z3 = (v4 & 0x200) == 0 ? z1 : exploreOtableDTO0.newPostAlimOn;
        return (v4 & 0x400) == 0 ? exploreOtableDTO0.copy(v5, tableTypeDTO1, s3, s4, s5, v6, v7, v8, z2, z3, list0) : exploreOtableDTO0.copy(v5, tableTypeDTO1, s3, s4, s5, v6, v7, v8, z2, z3, exploreOtableDTO0.recentPosts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ExploreOtableDTO)) {
            return false;
        }
        if(this.tableId != ((ExploreOtableDTO)object0).tableId) {
            return false;
        }
        if(this.tableType != ((ExploreOtableDTO)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.name, ((ExploreOtableDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((ExploreOtableDTO)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.description, ((ExploreOtableDTO)object0).description)) {
            return false;
        }
        if(this.favoriteUserCount != ((ExploreOtableDTO)object0).favoriteUserCount) {
            return false;
        }
        if(this.guestCount != ((ExploreOtableDTO)object0).guestCount) {
            return false;
        }
        if(this.postCount != ((ExploreOtableDTO)object0).postCount) {
            return false;
        }
        if(this.isFavorite != ((ExploreOtableDTO)object0).isFavorite) {
            return false;
        }
        return this.newPostAlimOn == ((ExploreOtableDTO)object0).newPostAlimOn ? A.areEqual(this.recentPosts, ((ExploreOtableDTO)object0).recentPosts) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNewPostAlimOn() {
        return this.newPostAlimOn;
    }

    public final long getPostCount() {
        return this.postCount;
    }

    public final List getRecentPosts() {
        return this.recentPosts;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.f(androidx.compose.ui.contentcapture.a.c(j0.c(this.guestCount, j0.c(this.favoriteUserCount, j0.e(j0.e(j0.e((this.tableType.hashCode() + Long.hashCode(this.tableId) * 0x1F) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl), 0x1F, this.description), 0x1F), 0x1F), 0x1F, this.postCount), 0x1F, this.isFavorite), 0x1F, this.newPostAlimOn);
        return this.recentPosts == null ? v : v + this.recentPosts.hashCode();
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public ExploreOtableModel toModel() {
        List list1;
        long v = this.tableId;
        String s = this.name;
        String s1 = this.description;
        String s2 = this.imageUrl;
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        List list0 = this.recentPosts;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(((TableExploreNewPostItemDTO)object0).toModel());
            }
            list1 = arrayList0;
        }
        FavoriteState favoriteState0 = FavoriteState.Companion.from(this.isFavorite, this.newPostAlimOn);
        return new ExploreOtableModel(v, ((TableTypeModel)a0), s, s2, s1, this.favoriteUserCount, this.guestCount, this.postCount, list1, favoriteState0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ExploreOtableDTO(tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        z.z(stringBuilder0, ", name=", this.name, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", isFavorite=");
        stringBuilder0.append(this.isFavorite);
        stringBuilder0.append(", newPostAlimOn=");
        stringBuilder0.append(this.newPostAlimOn);
        stringBuilder0.append(", recentPosts=");
        stringBuilder0.append(this.recentPosts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(ExploreOtableDTO exploreOtableDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, exploreOtableDTO0.tableId);
        h0.encodeSerializableElement(r0, 1, TableTypeDTO.Companion, exploreOtableDTO0.tableType);
        h0.encodeStringElement(r0, 2, exploreOtableDTO0.name);
        h0.encodeStringElement(r0, 3, exploreOtableDTO0.imageUrl);
        h0.encodeStringElement(r0, 4, exploreOtableDTO0.description);
        h0.encodeIntElement(r0, 5, exploreOtableDTO0.favoriteUserCount);
        h0.encodeIntElement(r0, 6, exploreOtableDTO0.guestCount);
        h0.encodeLongElement(r0, 7, exploreOtableDTO0.postCount);
        h0.encodeBooleanElement(r0, 8, exploreOtableDTO0.isFavorite);
        h0.encodeBooleanElement(r0, 9, exploreOtableDTO0.newPostAlimOn);
        h0.encodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.h)ExploreOtableDTO.$childSerializers[10].getValue()), exploreOtableDTO0.recentPosts);
    }
}

