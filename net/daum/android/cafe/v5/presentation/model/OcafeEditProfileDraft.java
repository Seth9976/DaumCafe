package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.Type;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000E\u001A\u00020\u0000H\u0016R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001A\u00020\u000BX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeEditProfileDraft;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileDraft;", "<init>", "()V", "profileId", "", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "type", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "getType", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "copyObj", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeEditProfileDraft extends OcafeProfileDraft {
    public static final int $stable = 8;
    private String profileId;
    private final Type type;

    public OcafeEditProfileDraft() {
        super();
        this.profileId = "";
        this.type = Type.Edit;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft
    public Object copyObj() {
        return this.copyObj();
    }

    public OcafeEditProfileDraft copyObj() {
        OcafeEditProfileDraft ocafeEditProfileDraft0 = new OcafeEditProfileDraft();
        this.copyTo(ocafeEditProfileDraft0);
        ocafeEditProfileDraft0.profileId = this.profileId;
        return ocafeEditProfileDraft0;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft
    public Type getType() {
        return this.type;
    }

    public final void setProfileId(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.profileId = s;
    }
}

