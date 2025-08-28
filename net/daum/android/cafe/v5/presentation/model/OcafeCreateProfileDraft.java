package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.Type;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000E\u001A\u00020\u0000H\u0016R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001A\u00020\u000BX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeCreateProfileDraft;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileDraft;", "<init>", "()V", "profileType", "Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "getProfileType", "()Lnet/daum/android/cafe/v5/presentation/model/ProfileType;", "setProfileType", "(Lnet/daum/android/cafe/v5/presentation/model/ProfileType;)V", "type", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "getType", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/OcafeProfileCreateOrEditViewModel$Type;", "copyObj", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateProfileDraft extends OcafeProfileDraft {
    public static final int $stable = 8;
    private ProfileType profileType;
    private final Type type;

    public OcafeCreateProfileDraft() {
        super();
        this.type = Type.Create;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft
    public Object copyObj() {
        return this.copyObj();
    }

    public OcafeCreateProfileDraft copyObj() {
        OcafeCreateProfileDraft ocafeCreateProfileDraft0 = new OcafeCreateProfileDraft();
        this.copyTo(ocafeCreateProfileDraft0);
        ocafeCreateProfileDraft0.profileType = this.profileType;
        return ocafeCreateProfileDraft0;
    }

    public final ProfileType getProfileType() {
        return this.profileType;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft
    public Type getType() {
        return this.type;
    }

    public final void setProfileType(ProfileType profileType0) {
        this.profileType = profileType0;
    }
}

