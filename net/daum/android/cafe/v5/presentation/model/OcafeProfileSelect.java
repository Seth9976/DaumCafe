package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect;", "", "<init>", "()V", "Item", "New", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$New;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeProfileSelect {
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-BA\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\b\u0002\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0006\u0010\u001D\u001A\u00020\u001EJ\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0005H\u00C6\u0003J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\tH\u00C6\u0003J\t\u0010$\u001A\u00020\u000BH\u00C6\u0003J\t\u0010%\u001A\u00020\rH\u00C6\u0003JO\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0013\u0010\'\u001A\u00020\r2\b\u0010(\u001A\u0004\u0018\u00010)H\u00D6\u0003J\t\u0010*\u001A\u00020+H\u00D6\u0001J\t\u0010,\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u001A\u0010\f\u001A\u00020\rX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\u001A\"\u0004\b\u001B\u0010\u001C\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect;", "profileId", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "nickname", "introduction", "type", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "status", "Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "isSelected", "", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/ProfileType;Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;Z)V", "getProfileId", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getNickname", "getIntroduction", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/ProfileStatusModel;", "()Z", "setSelected", "(Z)V", "toOcafeProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Item extends OcafeProfileSelect {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion implements a {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((OcafeProfileModel)a0));
            }

            public Item from(OcafeProfileModel ocafeProfileModel0) {
                A.checkNotNullParameter(ocafeProfileModel0, "model");
                return new Item(ocafeProfileModel0.getProfileId(), new OcafeImage(ocafeProfileModel0.getImageUrl()), ocafeProfileModel0.getNickname(), ocafeProfileModel0.getIntroduction(), ProfileType.Companion.from(ocafeProfileModel0.getType()), ocafeProfileModel0.getStatus(), false, 0x40, null);
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final OcafeImage image;
        private final String introduction;
        private boolean isSelected;
        private final String nickname;
        private final String profileId;
        private final ProfileStatusModel status;
        private final ProfileType type;

        static {
            Item.Companion = new Companion(null);
            Item.$stable = 8;
        }

        public Item(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z) {
            A.checkNotNullParameter(s, "profileId");
            A.checkNotNullParameter(ocafeImage0, "image");
            A.checkNotNullParameter(s1, "nickname");
            A.checkNotNullParameter(s2, "introduction");
            A.checkNotNullParameter(profileType0, "type");
            A.checkNotNullParameter(profileStatusModel0, "status");
            super(null);
            this.profileId = s;
            this.image = ocafeImage0;
            this.nickname = s1;
            this.introduction = s2;
            this.type = profileType0;
            this.status = profileStatusModel0;
            this.isSelected = z;
        }

        public Item(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z, int v, s s3) {
            this(s, ocafeImage0, s1, s2, profileType0, profileStatusModel0, ((v & 0x40) == 0 ? z : false));
        }

        public final String component1() {
            return this.profileId;
        }

        public final OcafeImage component2() {
            return this.image;
        }

        public final String component3() {
            return this.nickname;
        }

        public final String component4() {
            return this.introduction;
        }

        public final ProfileType component5() {
            return this.type;
        }

        public final ProfileStatusModel component6() {
            return this.status;
        }

        public final boolean component7() {
            return this.isSelected;
        }

        public final Item copy(String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z) {
            A.checkNotNullParameter(s, "profileId");
            A.checkNotNullParameter(ocafeImage0, "image");
            A.checkNotNullParameter(s1, "nickname");
            A.checkNotNullParameter(s2, "introduction");
            A.checkNotNullParameter(profileType0, "type");
            A.checkNotNullParameter(profileStatusModel0, "status");
            return new Item(s, ocafeImage0, s1, s2, profileType0, profileStatusModel0, z);
        }

        public static Item copy$default(Item ocafeProfileSelect$Item0, String s, OcafeImage ocafeImage0, String s1, String s2, ProfileType profileType0, ProfileStatusModel profileStatusModel0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeProfileSelect$Item0.profileId;
            }
            if((v & 2) != 0) {
                ocafeImage0 = ocafeProfileSelect$Item0.image;
            }
            if((v & 4) != 0) {
                s1 = ocafeProfileSelect$Item0.nickname;
            }
            if((v & 8) != 0) {
                s2 = ocafeProfileSelect$Item0.introduction;
            }
            if((v & 16) != 0) {
                profileType0 = ocafeProfileSelect$Item0.type;
            }
            if((v & 0x20) != 0) {
                profileStatusModel0 = ocafeProfileSelect$Item0.status;
            }
            if((v & 0x40) != 0) {
                z = ocafeProfileSelect$Item0.isSelected;
            }
            return ocafeProfileSelect$Item0.copy(s, ocafeImage0, s1, s2, profileType0, profileStatusModel0, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Item)) {
                return false;
            }
            if(!A.areEqual(this.profileId, ((Item)object0).profileId)) {
                return false;
            }
            if(!A.areEqual(this.image, ((Item)object0).image)) {
                return false;
            }
            if(!A.areEqual(this.nickname, ((Item)object0).nickname)) {
                return false;
            }
            if(!A.areEqual(this.introduction, ((Item)object0).introduction)) {
                return false;
            }
            if(this.type != ((Item)object0).type) {
                return false;
            }
            return this.status == ((Item)object0).status ? this.isSelected == ((Item)object0).isSelected : false;
        }

        public final OcafeImage getImage() {
            return this.image;
        }

        public final String getIntroduction() {
            return this.introduction;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final ProfileStatusModel getStatus() {
            return this.status;
        }

        public final ProfileType getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isSelected) + (this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(z.d(this.image, this.profileId.hashCode() * 0x1F, 0x1F), 0x1F, this.nickname), 0x1F, this.introduction)) * 0x1F) * 0x1F;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public final void setSelected(boolean z) {
            this.isSelected = z;
        }

        public final OcafeProfile toOcafeProfile() {
            return new OcafeProfile(this.profileId, this.image, this.nickname, this.introduction, this.type, false, this.status);
        }

        @Override
        public String toString() {
            boolean z = this.isSelected;
            StringBuilder stringBuilder0 = new StringBuilder("Item(profileId=");
            stringBuilder0.append(this.profileId);
            stringBuilder0.append(", image=");
            stringBuilder0.append(this.image);
            stringBuilder0.append(", nickname=");
            z.z(stringBuilder0, this.nickname, ", introduction=", this.introduction, ", type=");
            stringBuilder0.append(this.type);
            stringBuilder0.append(", status=");
            stringBuilder0.append(this.status);
            stringBuilder0.append(", isSelected=");
            return z.l(stringBuilder0, z, ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$New;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class New extends OcafeProfileSelect {
        public static final int $stable;
        public static final New INSTANCE;

        static {
            New.INSTANCE = new New();
        }

        private New() {
            super(null);
        }
    }

    public static final int $stable;

    private OcafeProfileSelect() {
        super();
    }

    public OcafeProfileSelect(s s0) {
        this();
    }
}

