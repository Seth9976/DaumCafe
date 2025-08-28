package e9;

import android.os.Bundle;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.admin.view.ManageArticleEventType;

public final class a {
    public static final int $stable = 8;
    public final ManageArticleEventType a;
    public final Bundle b;

    public a(ManageArticleEventType manageArticleEventType0, Bundle bundle0) {
        A.checkNotNullParameter(manageArticleEventType0, "type");
        A.checkNotNullParameter(bundle0, "bundle");
        super();
        this.a = manageArticleEventType0;
        this.b = bundle0;
    }

    public final ManageArticleEventType component1() {
        return this.a;
    }

    public final Bundle component2() {
        return this.b;
    }

    public final a copy(ManageArticleEventType manageArticleEventType0, Bundle bundle0) {
        A.checkNotNullParameter(manageArticleEventType0, "type");
        A.checkNotNullParameter(bundle0, "bundle");
        return new a(manageArticleEventType0, bundle0);
    }

    public static a copy$default(a a0, ManageArticleEventType manageArticleEventType0, Bundle bundle0, int v, Object object0) {
        if((v & 1) != 0) {
            manageArticleEventType0 = a0.a;
        }
        if((v & 2) != 0) {
            bundle0 = a0.b;
        }
        return a0.copy(manageArticleEventType0, bundle0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return this.a == ((a)object0).a ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final Bundle getBundle() {
        return this.b;
    }

    public final ManageArticleEventType getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ManageArticleEvent(type=" + this.a + ", bundle=" + this.b + ")";
    }
}

