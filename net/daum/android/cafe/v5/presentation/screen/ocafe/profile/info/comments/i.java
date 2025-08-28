package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.AttachmentTypeModel;

public final class i {
    public static final int $stable;
    public static final h Companion;
    public final AttachmentTypeModel a;
    public final String b;

    static {
        i.Companion = new h(null);
    }

    public i(AttachmentTypeModel attachmentTypeModel0, String s) {
        A.checkNotNullParameter(attachmentTypeModel0, "type");
        A.checkNotNullParameter(s, "url");
        super();
        this.a = attachmentTypeModel0;
        this.b = s;
    }

    public final AttachmentTypeModel component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final i copy(AttachmentTypeModel attachmentTypeModel0, String s) {
        A.checkNotNullParameter(attachmentTypeModel0, "type");
        A.checkNotNullParameter(s, "url");
        return new i(attachmentTypeModel0, s);
    }

    public static i copy$default(i i0, AttachmentTypeModel attachmentTypeModel0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            attachmentTypeModel0 = i0.a;
        }
        if((v & 2) != 0) {
            s = i0.b;
        }
        return i0.copy(attachmentTypeModel0, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.a == ((i)object0).a ? A.areEqual(this.b, ((i)object0).b) : false;
    }

    public final AttachmentTypeModel getType() {
        return this.a;
    }

    public final String getUrl() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeProfileCommentInfoThumbnail(type=" + this.a + ", url=" + this.b + ")";
    }
}

