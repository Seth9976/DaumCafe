package androidx.compose.ui.text;

import androidx.compose.ui.text.style.Q;
import g0.c;
import kotlin.jvm.internal.A;

public final class j {
    public static final int $stable;
    public final Z a;

    public j(Z z0) {
        super();
        this.a = z0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        Z z0 = this.a;
        if(!A.areEqual(z0.getText(), ((j)object0).a.getText())) {
            return false;
        }
        if(!z0.getStyle().hasSameLayoutAffectingAttributes(((j)object0).a.getStyle())) {
            return false;
        }
        if(!A.areEqual(z0.getPlaceholders(), ((j)object0).a.getPlaceholders())) {
            return false;
        }
        if(z0.getMaxLines() != ((j)object0).a.getMaxLines()) {
            return false;
        }
        if(z0.getSoftWrap() != ((j)object0).a.getSoftWrap()) {
            return false;
        }
        if(!Q.equals-impl0(z0.getOverflow-gIe3tQ8(), ((j)object0).a.getOverflow-gIe3tQ8())) {
            return false;
        }
        if(!A.areEqual(z0.getDensity(), ((j)object0).a.getDensity())) {
            return false;
        }
        if(z0.getLayoutDirection() != ((j)object0).a.getLayoutDirection()) {
            return false;
        }
        if(z0.getFontFamilyResolver() != ((j)object0).a.getFontFamilyResolver()) {
            return false;
        }
        return c.getMaxWidth-impl(z0.getConstraints-msEJaDk()) == c.getMaxWidth-impl(((j)object0).a.getConstraints-msEJaDk()) ? c.getMaxHeight-impl(z0.getConstraints-msEJaDk()) == c.getMaxHeight-impl(((j)object0).a.getConstraints-msEJaDk()) : false;
    }

    public final Z getTextLayoutInput() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.getStyle().hashCodeLayoutAffectingAttributes$ui_text_release();
        return c.getMaxHeight-impl(this.a.getConstraints-msEJaDk()) + (c.getMaxWidth-impl(this.a.getConstraints-msEJaDk()) + (this.a.getFontFamilyResolver().hashCode() + (this.a.getLayoutDirection().hashCode() + (this.a.getDensity().hashCode() + (Q.hashCode-impl(this.a.getOverflow-gIe3tQ8()) + (Boolean.hashCode(this.a.getSoftWrap()) + (this.a.getMaxLines() + (this.a.getPlaceholders().hashCode() + (v + this.a.getText().hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }
}

