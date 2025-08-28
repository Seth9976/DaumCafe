package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.X;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.Type;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0015\u001A\u00020\u0016J\u0006\u0010\u0017\u001A\u00020\u0018J\u0016\u0010\u0019\u001A\u00020\u001A2\f\u0010\u001B\u001A\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001A\u0010\u000B\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001A\u0010\u000E\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\b\"\u0004\b\u0010\u0010\nR\u0012\u0010\u0011\u001A\u00020\u0012X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileDraft;", "T", "Lnet/daum/android/cafe/v5/presentation/base/Updatable;", "<init>", "()V", "profileImageUrl", "", "getProfileImageUrl", "()Ljava/lang/String;", "setProfileImageUrl", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "name", "getName", "setName", "type", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "getType", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "toProfileImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "isCreate", "", "copyTo", "", "target", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeProfileDraft implements X {
    public static final int $stable = 8;
    private String description;
    private String name;
    private String profileImageUrl;

    public OcafeProfileDraft() {
        super();
        this.profileImageUrl = "";
        this.description = "";
        this.name = "";
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.X
    public abstract Object copyObj();

    public final void copyTo(OcafeProfileDraft ocafeProfileDraft0) {
        A.checkNotNullParameter(ocafeProfileDraft0, "target");
        ocafeProfileDraft0.profileImageUrl = this.profileImageUrl;
        ocafeProfileDraft0.description = this.description;
        ocafeProfileDraft0.name = this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    public abstract Type getType();

    public final boolean isCreate() {
        return this instanceof OcafeCreateProfileDraft;
    }

    public final void setDescription(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.description = s;
    }

    public final void setName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.name = s;
    }

    public final void setProfileImageUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.profileImageUrl = s;
    }

    public final OcafeImage toProfileImage() {
        return new OcafeImage(this.profileImageUrl);
    }
}

