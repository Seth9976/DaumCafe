package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.model.UserSideMenuModel;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%BC\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\b\u0002\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EB]\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000E\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\b\u0010\u001B\u001A\u00020\u0002H\u0016J%\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0017\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001A¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserSideMenuDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/UserSideMenuModel;", "profile", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "favoriteTables", "", "Lnet/daum/android/cafe/v5/data/model/SideMenuFavoriteTableInfoDTO;", "recentVisitTables", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableInfoDTO;", "createdTables", "favoriteTableMaxCnt", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfile", "()Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "getFavoriteTables", "()Ljava/util/List;", "getRecentVisitTables", "getCreatedTables", "getFavoriteTableMaxCnt", "()I", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UserSideMenuDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/UserSideMenuDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserSideMenuDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer userSideMenuDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = userSideMenuDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.UserSideMenuDTO", userSideMenuDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("profile", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteTables", false);
            pluginGeneratedSerialDescriptor0.addElement("recentVisitTables", false);
            pluginGeneratedSerialDescriptor0.addElement("createdTables", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteTableMaxCnt", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = UserSideMenuDTO.$childSerializers;
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, arr_l[1].getValue(), arr_l[2].getValue(), arr_l[3].getValue(), S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UserSideMenuDTO deserialize(j j0) {
            List list4;
            List list3;
            int v1;
            int v;
            OcafeProfileDTO ocafeProfileDTO1;
            List list2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = UserSideMenuDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                OcafeProfileDTO ocafeProfileDTO0 = (OcafeProfileDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, null);
                List list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                List list1 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                list2 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                ocafeProfileDTO1 = ocafeProfileDTO0;
                v = f0.decodeIntElement(r0, 4);
                v1 = 0x1F;
                list3 = list1;
                list4 = list0;
            }
            else {
                int v2 = 0;
                OcafeProfileDTO ocafeProfileDTO2 = null;
                List list5 = null;
                List list6 = null;
                List list7 = null;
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
                            ocafeProfileDTO2 = (OcafeProfileDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, ocafeProfileDTO2);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            list5 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list5);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            list6 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list6);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            list7 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), list7);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            v2 = f0.decodeIntElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v4);
                        }
                    }
                }
                v = v2;
                v1 = v3;
                ocafeProfileDTO1 = ocafeProfileDTO2;
                list4 = list5;
                list3 = list6;
                list2 = list7;
            }
            f0.endStructure(r0);
            return new UserSideMenuDTO(v1, ocafeProfileDTO1, list4, list3, list2, v, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((UserSideMenuDTO)object0));
        }

        public final void serialize(J8.l l0, UserSideMenuDTO userSideMenuDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(userSideMenuDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UserSideMenuDTO.write$Self$app_prodRelease(userSideMenuDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserSideMenuDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserSideMenuDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List createdTables;
    private final int favoriteTableMaxCnt;
    private final List favoriteTables;
    private final OcafeProfileDTO profile;
    private final List recentVisitTables;

    static {
        UserSideMenuDTO.Companion = new Companion(null);
        UserSideMenuDTO.$stable = 8;
        d d0 = new d(10);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
        d d1 = new d(11);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d1);
        d d2 = new d(12);
        UserSideMenuDTO.$childSerializers = new l[]{null, l0, l1, n.lazy(LazyThreadSafetyMode.PUBLICATION, d2), null};
    }

    public UserSideMenuDTO(int v, OcafeProfileDTO ocafeProfileDTO0, List list0, List list1, List list2, int v1, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profile = ocafeProfileDTO0;
        this.favoriteTables = list0;
        this.recentVisitTables = list1;
        this.createdTables = list2;
        if((v & 16) == 0) {
            this.favoriteTableMaxCnt = 0x7FFFFFFF;
            return;
        }
        this.favoriteTableMaxCnt = v1;
    }

    public UserSideMenuDTO(OcafeProfileDTO ocafeProfileDTO0, List list0, List list1, List list2, int v) {
        A.checkNotNullParameter(ocafeProfileDTO0, "profile");
        A.checkNotNullParameter(list0, "favoriteTables");
        A.checkNotNullParameter(list1, "recentVisitTables");
        A.checkNotNullParameter(list2, "createdTables");
        super();
        this.profile = ocafeProfileDTO0;
        this.favoriteTables = list0;
        this.recentVisitTables = list1;
        this.createdTables = list2;
        this.favoriteTableMaxCnt = v;
    }

    public UserSideMenuDTO(OcafeProfileDTO ocafeProfileDTO0, List list0, List list1, List list2, int v, int v1, s s0) {
        if((v1 & 16) != 0) {
            v = 0x7FFFFFFF;
        }
        this(ocafeProfileDTO0, list0, list1, list2, v);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.SideMenuFavoriteTableInfoDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$3() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.SideMenuTableInfoDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$4() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.SideMenuTableInfoDTO..serializer.INSTANCE);
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    public final int getFavoriteTableMaxCnt() {
        return this.favoriteTableMaxCnt;
    }

    public final List getFavoriteTables() {
        return this.favoriteTables;
    }

    public final OcafeProfileDTO getProfile() {
        return this.profile;
    }

    public final List getRecentVisitTables() {
        return this.recentVisitTables;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public UserSideMenuModel toModel() {
        OcafeProfileModel ocafeProfileModel0 = this.profile.toModel();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.favoriteTables, 10));
        for(Object object0: this.favoriteTables) {
            arrayList0.add(((SideMenuFavoriteTableInfoDTO)object0).toModel());
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.recentVisitTables, 10));
        for(Object object1: this.recentVisitTables) {
            arrayList1.add(((SideMenuTableInfoDTO)object1).toModel());
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(this.createdTables, 10));
        for(Object object2: this.createdTables) {
            arrayList2.add(((SideMenuTableInfoDTO)object2).toModel());
        }
        return new UserSideMenuModel(ocafeProfileModel0, arrayList1, arrayList0, arrayList2, this.favoriteTableMaxCnt);
    }

    public static final void write$Self$app_prodRelease(UserSideMenuDTO userSideMenuDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeProfileDTO..serializer.INSTANCE, userSideMenuDTO0.profile);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)UserSideMenuDTO.$childSerializers[1].getValue()), userSideMenuDTO0.favoriteTables);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)UserSideMenuDTO.$childSerializers[2].getValue()), userSideMenuDTO0.recentVisitTables);
        h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)UserSideMenuDTO.$childSerializers[3].getValue()), userSideMenuDTO0.createdTables);
        if(h0.shouldEncodeElementDefault(r0, 4) || userSideMenuDTO0.favoriteTableMaxCnt != 0x7FFFFFFF) {
            h0.encodeIntElement(r0, 4, userSideMenuDTO0.favoriteTableMaxCnt);
        }
    }
}

