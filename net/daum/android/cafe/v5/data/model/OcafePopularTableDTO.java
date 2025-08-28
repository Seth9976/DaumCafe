package net.daum.android.cafe.v5.data.model;

import I8.a;
import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlinx.serialization.internal.y;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.model.CategoryPopularTableType;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.PopularTableModel;
import net.daum.android.cafe.v5.domain.model.TableExploreNewPostItemModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 B2\u00020\u0001:\u0002ABB\u00A1\u0001\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\n\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\b\u0002\u0010\u000F\u001A\u00020\u0010\u0012\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u001A\u001A\u00020\b\u00A2\u0006\u0004\b\u001B\u0010\u001CB\u00AD\u0001\b\u0010\u0012\u0006\u0010\u001D\u001A\u00020\u0003\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\n\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u000E\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0010\u0012\u0006\u0010\u0017\u001A\u00020\u0010\u0012\u0006\u0010\u0018\u001A\u00020\u0003\u0012\u0006\u0010\u0019\u001A\u00020\u0003\u0012\u0006\u0010\u001A\u001A\u00020\b\u0012\b\u0010\u001E\u001A\u0004\u0018\u00010\u001F\u00A2\u0006\u0004\b\u001B\u0010 J\b\u00107\u001A\u000208H\u0016J%\u00109\u001A\u00020:2\u0006\u0010;\u001A\u00020\u00002\u0006\u0010<\u001A\u00020=2\u0006\u0010>\u001A\u00020?H\u0001\u00A2\u0006\u0002\b@R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010)R\u0011\u0010\f\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010)R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010.R\u0017\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00130\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0013\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0011\u0010\u0016\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010.R\u0011\u0010\u0017\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u0010.R\u0011\u0010\u0018\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010\"R\u0011\u0010\u0019\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010\"R\u0011\u0010\u001A\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010\'\u00A8\u0006C"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "rank", "", "previousRank", "score", "", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "isHot", "", "posts", "", "Lnet/daum/android/cafe/v5/data/model/TableExploreNewPostItemDTO;", "categoryPopularTableType", "Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "isFavorite", "newPostAlimOn", "favoriteCount", "guestCount", "postCount", "<init>", "(IIDJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;ZLjava/util/List;Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;ZZIIJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIDJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;ZLjava/util/List;Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;ZZIIJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRank", "()I", "getPreviousRank", "getScore", "()D", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "()Z", "getPosts", "()Ljava/util/List;", "getCategoryPopularTableType", "()Lnet/daum/android/cafe/v5/data/model/CategoryPopularTableTypeDTO;", "getNewPostAlimOn", "getFavoriteCount", "getGuestCount", "getPostCount", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafePopularTableDTO extends OcafeMainHomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafePopularTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafePopularTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafePopularTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafePopularTableDTO", ocafePopularTableDTO$$serializer0, 16);
            pluginGeneratedSerialDescriptor0.addElement("rank", true);
            pluginGeneratedSerialDescriptor0.addElement("previousRank", true);
            pluginGeneratedSerialDescriptor0.addElement("score", false);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("isHot", true);
            pluginGeneratedSerialDescriptor0.addElement("posts", false);
            pluginGeneratedSerialDescriptor0.addElement("categoryPopularTableType", true);
            pluginGeneratedSerialDescriptor0.addElement("isFavorite", true);
            pluginGeneratedSerialDescriptor0.addElement("newPostAlimOn", true);
            pluginGeneratedSerialDescriptor0.addElement("favoriteCount", true);
            pluginGeneratedSerialDescriptor0.addElement("guestCount", true);
            pluginGeneratedSerialDescriptor0.addElement("postCount", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafePopularTableDTO.$childSerializers;
            return new b[]{S.INSTANCE, S.INSTANCE, y.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, i.INSTANCE, arr_l[9].getValue(), a.getNullable(((b)arr_l[10].getValue())), i.INSTANCE, i.INSTANCE, S.INSTANCE, S.INSTANCE, d0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafePopularTableDTO deserialize(j j0) {
            long v9;
            double f2;
            int v8;
            long v7;
            int v6;
            int v5;
            boolean z3;
            String s5;
            String s4;
            TableTypeDTO tableTypeDTO1;
            boolean z2;
            String s3;
            int v4;
            List list1;
            boolean z1;
            int v3;
            CategoryPopularTableTypeDTO categoryPopularTableTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafePopularTableDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                int v1 = f0.decodeIntElement(r0, 1);
                double f1 = f0.decodeDoubleElement(r0, 2);
                long v2 = f0.decodeLongElement(r0, 3);
                String s = f0.decodeStringElement(r0, 4);
                String s1 = f0.decodeStringElement(r0, 5);
                String s2 = f0.decodeStringElement(r0, 6);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 7, TableTypeDTO.Companion, null);
                boolean z = f0.decodeBooleanElement(r0, 8);
                List list0 = (List)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), null);
                categoryPopularTableTypeDTO0 = (CategoryPopularTableTypeDTO)f0.decodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                v3 = v;
                z1 = f0.decodeBooleanElement(r0, 11);
                list1 = list0;
                v4 = v1;
                s3 = s;
                z2 = f0.decodeBooleanElement(r0, 12);
                tableTypeDTO1 = tableTypeDTO0;
                s4 = s2;
                s5 = s1;
                z3 = z;
                v5 = f0.decodeIntElement(r0, 13);
                v6 = f0.decodeIntElement(r0, 14);
                v7 = f0.decodeLongElement(r0, 15);
                v8 = 0xFFFF;
                f2 = f1;
                v9 = v2;
            }
            else {
                int v10 = 0;
                int v11 = 0;
                boolean z4 = false;
                boolean z5 = false;
                int v12 = 0;
                int v13 = 0;
                List list2 = null;
                CategoryPopularTableTypeDTO categoryPopularTableTypeDTO1 = null;
                double f3 = 0.0;
                long v14 = 0L;
                long v15 = 0L;
                int v16 = 0;
                String s6 = null;
                String s7 = null;
                String s8 = null;
                TableTypeDTO tableTypeDTO2 = null;
                boolean z6 = false;
                boolean z7 = true;
                while(z7) {
                    int v17 = f0.decodeElementIndex(r0);
                    switch(v17) {
                        case -1: {
                            z7 = false;
                            break;
                        }
                        case 0: {
                            v11 |= 1;
                            v10 = f0.decodeIntElement(r0, 0);
                            break;
                        }
                        case 1: {
                            v16 = f0.decodeIntElement(r0, 1);
                            v11 |= 2;
                            break;
                        }
                        case 2: {
                            f3 = f0.decodeDoubleElement(r0, 2);
                            v11 |= 4;
                            break;
                        }
                        case 3: {
                            v15 = f0.decodeLongElement(r0, 3);
                            v11 |= 8;
                            break;
                        }
                        case 4: {
                            s6 = f0.decodeStringElement(r0, 4);
                            v11 |= 16;
                            break;
                        }
                        case 5: {
                            s7 = f0.decodeStringElement(r0, 5);
                            v11 |= 0x20;
                            break;
                        }
                        case 6: {
                            s8 = f0.decodeStringElement(r0, 6);
                            v11 |= 0x40;
                            break;
                        }
                        case 7: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 7, TableTypeDTO.Companion, tableTypeDTO2);
                            v11 |= 0x80;
                            break;
                        }
                        case 8: {
                            z5 = f0.decodeBooleanElement(r0, 8);
                            v11 |= 0x100;
                            break;
                        }
                        case 9: {
                            list2 = (List)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), list2);
                            v11 |= 0x200;
                            break;
                        }
                        case 10: {
                            categoryPopularTableTypeDTO1 = (CategoryPopularTableTypeDTO)f0.decodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), categoryPopularTableTypeDTO1);
                            v11 |= 0x400;
                            break;
                        }
                        case 11: {
                            v11 |= 0x800;
                            z6 = f0.decodeBooleanElement(r0, 11);
                            break;
                        }
                        case 12: {
                            z4 = f0.decodeBooleanElement(r0, 12);
                            v11 |= 0x1000;
                            break;
                        }
                        case 13: {
                            v12 = f0.decodeIntElement(r0, 13);
                            v11 |= 0x2000;
                            break;
                        }
                        case 14: {
                            v13 = f0.decodeIntElement(r0, 14);
                            v11 |= 0x4000;
                            break;
                        }
                        case 15: {
                            v14 = f0.decodeLongElement(r0, 15);
                            v11 |= 0x8000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v17);
                        }
                    }
                }
                v3 = v10;
                list1 = list2;
                tableTypeDTO1 = tableTypeDTO2;
                z1 = z6;
                v8 = v11;
                categoryPopularTableTypeDTO0 = categoryPopularTableTypeDTO1;
                v4 = v16;
                s3 = s6;
                s5 = s7;
                s4 = s8;
                z2 = z4;
                z3 = z5;
                v5 = v12;
                v6 = v13;
                v7 = v14;
                f2 = f3;
                v9 = v15;
            }
            f0.endStructure(r0);
            return new OcafePopularTableDTO(v8, v3, v4, f2, v9, s3, s5, s4, tableTypeDTO1, z3, list1, categoryPopularTableTypeDTO0, z1, z2, v5, v6, v7, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafePopularTableDTO)object0));
        }

        public final void serialize(J8.l l0, OcafePopularTableDTO ocafePopularTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafePopularTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafePopularTableDTO.write$Self$app_prodRelease(ocafePopularTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafePopularTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final CategoryPopularTableTypeDTO categoryPopularTableType;
    private final String description;
    private final int favoriteCount;
    private final int guestCount;
    private final String imageUrl;
    private final boolean isFavorite;
    private final boolean isHot;
    private final String name;
    private final boolean newPostAlimOn;
    private final long postCount;
    private final List posts;
    private final int previousRank;
    private final int rank;
    private final double score;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        OcafePopularTableDTO.Companion = new Companion(null);
        OcafePopularTableDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(14);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(15);
        OcafePopularTableDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1), null, null, null, null, null};
    }

    public OcafePopularTableDTO(int v, int v1, double f, long v2, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, boolean z, List list0, CategoryPopularTableTypeDTO categoryPopularTableTypeDTO0, boolean z1, boolean z2, int v3, int v4, long v5) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(list0, "posts");
        super(null);
        this.rank = v;
        this.previousRank = v1;
        this.score = f;
        this.tableId = v2;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.isHot = z;
        this.posts = list0;
        this.categoryPopularTableType = categoryPopularTableTypeDTO0;
        this.isFavorite = z1;
        this.newPostAlimOn = z2;
        this.favoriteCount = v3;
        this.guestCount = v4;
        this.postCount = v5;
    }

    public OcafePopularTableDTO(int v, int v1, double f, long v2, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, boolean z, List list0, CategoryPopularTableTypeDTO categoryPopularTableTypeDTO0, boolean z1, boolean z2, int v3, int v4, long v5, int v6, s s3) {
        this(((v6 & 1) == 0 ? v : -1), ((v6 & 2) == 0 ? v1 : -1), f, v2, s, s1, s2, tableTypeDTO0, ((v6 & 0x100) == 0 ? z : false), list0, ((v6 & 0x400) == 0 ? categoryPopularTableTypeDTO0 : null), ((v6 & 0x800) == 0 ? z1 : false), ((v6 & 0x1000) == 0 ? z2 : false), ((v6 & 0x2000) == 0 ? v3 : 0), ((v6 & 0x4000) == 0 ? v4 : 0), ((v6 & 0x8000) == 0 ? v5 : 0L));
    }

    public OcafePopularTableDTO(int v, int v1, int v2, double f, long v3, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, boolean z, List list0, CategoryPopularTableTypeDTO categoryPopularTableTypeDTO0, boolean z1, boolean z2, int v4, int v5, long v6, D0 d00) {
        if(0x2FC != (v & 0x2FC)) {
            t0.throwMissingFieldException(v, 0x2FC, .serializer.INSTANCE.getDescriptor());
        }
        CategoryPopularTableTypeDTO categoryPopularTableTypeDTO1 = null;
        super(null);
        this.rank = (v & 1) == 0 ? -1 : v1;
        this.previousRank = (v & 2) == 0 ? -1 : v2;
        this.score = f;
        this.tableId = v3;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.isHot = (v & 0x100) == 0 ? false : z;
        this.posts = list0;
        if((v & 0x400) != 0) {
            categoryPopularTableTypeDTO1 = categoryPopularTableTypeDTO0;
        }
        this.categoryPopularTableType = categoryPopularTableTypeDTO1;
        this.isFavorite = (v & 0x800) == 0 ? false : z1;
        this.newPostAlimOn = (v & 0x1000) == 0 ? false : z2;
        this.favoriteCount = (v & 0x2000) == 0 ? 0 : v4;
        this.guestCount = (v & 0x4000) == 0 ? 0 : v5;
        this.postCount = (v & 0x8000) == 0 ? 0L : v6;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.TableExploreNewPostItemDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$1() {
        return CategoryPopularTableTypeDTO.Companion.serializer();
    }

    public final CategoryPopularTableTypeDTO getCategoryPopularTableType() {
        return this.categoryPopularTableType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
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

    public final List getPosts() {
        return this.posts;
    }

    public final int getPreviousRank() {
        return this.previousRank;
    }

    public final int getRank() {
        return this.rank;
    }

    public final double getScore() {
        return this.score;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isHot() {
        return this.isHot;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public PopularTableModel toModel() {
        long v = this.tableId;
        String s = this.name;
        String s1 = this.description;
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        int v1 = this.rank;
        int v2 = this.previousRank;
        double f = this.score;
        int v3 = this.favoriteCount;
        int v4 = this.guestCount;
        boolean z = this.isHot;
        long v5 = this.postCount;
        String s2 = this.imageUrl;
        FavoriteState favoriteState0 = FavoriteState.Companion.from(this.isFavorite, this.newPostAlimOn);
        CategoryPopularTableType categoryPopularTableType0 = this.categoryPopularTableType == null ? null : ((CategoryPopularTableType)this.categoryPopularTableType.toModel());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.posts, 10));
        for(Object object0: this.posts) {
            TableExploreNewPostItemModel tableExploreNewPostItemModel0 = ((TableExploreNewPostItemDTO)object0).toModel();
            tableExploreNewPostItemModel0.setTableId(this.tableId);
            arrayList0.add(tableExploreNewPostItemModel0);
        }
        return new PopularTableModel(v1, v2, f, v, v3, v4, v5, s, s1, s2, ((TableTypeModel)a0), z, favoriteState0, arrayList0, categoryPopularTableType0);
    }

    public static final void write$Self$app_prodRelease(OcafePopularTableDTO ocafePopularTableDTO0, h h0, r r0) {
        l[] arr_l = OcafePopularTableDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || ocafePopularTableDTO0.rank != -1) {
            h0.encodeIntElement(r0, 0, ocafePopularTableDTO0.rank);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || ocafePopularTableDTO0.previousRank != -1) {
            h0.encodeIntElement(r0, 1, ocafePopularTableDTO0.previousRank);
        }
        h0.encodeDoubleElement(r0, 2, ocafePopularTableDTO0.score);
        h0.encodeLongElement(r0, 3, ocafePopularTableDTO0.tableId);
        h0.encodeStringElement(r0, 4, ocafePopularTableDTO0.name);
        h0.encodeStringElement(r0, 5, ocafePopularTableDTO0.description);
        h0.encodeStringElement(r0, 6, ocafePopularTableDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 7, TableTypeDTO.Companion, ocafePopularTableDTO0.tableType);
        if(h0.shouldEncodeElementDefault(r0, 8) || ocafePopularTableDTO0.isHot) {
            h0.encodeBooleanElement(r0, 8, ocafePopularTableDTO0.isHot);
        }
        h0.encodeSerializableElement(r0, 9, ((kotlinx.serialization.h)arr_l[9].getValue()), ocafePopularTableDTO0.posts);
        if(h0.shouldEncodeElementDefault(r0, 10) || ocafePopularTableDTO0.categoryPopularTableType != null) {
            h0.encodeNullableSerializableElement(r0, 10, ((kotlinx.serialization.h)arr_l[10].getValue()), ocafePopularTableDTO0.categoryPopularTableType);
        }
        if(h0.shouldEncodeElementDefault(r0, 11) || ocafePopularTableDTO0.isFavorite) {
            h0.encodeBooleanElement(r0, 11, ocafePopularTableDTO0.isFavorite);
        }
        if(h0.shouldEncodeElementDefault(r0, 12) || ocafePopularTableDTO0.newPostAlimOn) {
            h0.encodeBooleanElement(r0, 12, ocafePopularTableDTO0.newPostAlimOn);
        }
        if(h0.shouldEncodeElementDefault(r0, 13) || ocafePopularTableDTO0.favoriteCount != 0) {
            h0.encodeIntElement(r0, 13, ocafePopularTableDTO0.favoriteCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 14) || ocafePopularTableDTO0.guestCount != 0) {
            h0.encodeIntElement(r0, 14, ocafePopularTableDTO0.guestCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 15) || ocafePopularTableDTO0.postCount != 0L) {
            h0.encodeLongElement(r0, 15, ocafePopularTableDTO0.postCount);
        }
    }
}

