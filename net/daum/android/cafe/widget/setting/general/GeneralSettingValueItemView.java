package net.daum.android.cafe.widget.setting.general;

import Ib.x2;
import Od.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import w0.t;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ<\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001D2\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020 2\u0006\u0010\"\u001A\u00020\u00072\u0006\u0010#\u001A\u00020 H\u0016J\u000E\u0010$\u001A\u00020\u001B2\u0006\u0010%\u001A\u00020\u001DJ\u0010\u0010$\u001A\u00020\u001B2\b\b\u0001\u0010&\u001A\u00020\u0007J\u0010\u0010\'\u001A\u00020\u001B2\b\b\u0002\u0010(\u001A\u00020\u001DJ\u0006\u0010)\u001A\u00020\u001BJ\u0010\u0010*\u001A\u00020\u001B2\u0006\u0010+\u001A\u00020 H\u0016R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u000FR\u0014\u0010\u0014\u001A\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000FR\u0014\u0010\u0016\u001A\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/widget/setting/general/GeneralSettingValueItemView;", "Lnet/daum/android/cafe/widget/setting/general/BaseGeneralSettingItemView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ItemSettingValueBinding;", "tvDescription", "Landroid/widget/TextView;", "getTvDescription", "()Landroid/widget/TextView;", "tvTitle", "getTvTitle", "ivIsNewSetting", "getIvIsNewSetting", "ivIsCafeOnly", "getIvIsCafeOnly", "ivHasNewValueBadge", "Landroid/widget/ImageView;", "getIvHasNewValueBadge", "()Landroid/widget/ImageView;", "initWithValues", "", "title", "", "desc", "isNewBadge", "", "isCafeOnly", "positionType", "isHighlightValue", "setValue", "value", "valueRes", "setValueDescription", "valueDesc", "setValueAlertColor", "onSetEnabled", "enabled", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GeneralSettingValueItemView extends a {
    public static final int $stable = 8;
    public final x2 b;
    public final TextView c;

    public GeneralSettingValueItemView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public GeneralSettingValueItemView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public GeneralSettingValueItemView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        x2 x20 = x2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(x20, "inflate(...)");
        this.b = x20;
        A.checkNotNullExpressionValue(x20.tvIconIsCafeOnly, "tvIconIsCafeOnly");
        this.c = x20.tvIconIsCafeOnly;
        this.a(context0, attributeSet0, v);
    }

    public GeneralSettingValueItemView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // Nd.a
    public ImageView getIvHasNewValueBadge() {
        A.checkNotNullExpressionValue(this.b.ivHasNewValueBadge, "ivHasNewValueBadge");
        return this.b.ivHasNewValueBadge;
    }

    @Override  // Nd.a
    public TextView getIvIsCafeOnly() {
        return this.c;
    }

    @Override  // Nd.a
    public TextView getIvIsNewSetting() {
        A.checkNotNullExpressionValue(this.b.tvIconIsNewSetting, "tvIconIsNewSetting");
        return this.b.tvIconIsNewSetting;
    }

    @Override  // Nd.a
    public TextView getTvDescription() {
        A.checkNotNullExpressionValue(this.b.tvItemDesc, "tvItemDesc");
        return this.b.tvItemDesc;
    }

    @Override  // Nd.a
    public TextView getTvTitle() {
        A.checkNotNullExpressionValue(this.b.tvItemTitle, "tvItemTitle");
        return this.b.tvItemTitle;
    }

    @Override  // Od.a
    public void initWithValues(String s, String s1, boolean z, boolean z1, int v, boolean z2) {
        super.initWithValues(s, s1, z, z1, v, z2);
        if(z2) {
            this.setValueAlertColor();
        }
    }

    @Override  // Nd.a
    public void onSetEnabled(boolean z) {
        this.b.settingItem.setEnabled(z);
        this.b.tvItemTitle.setEnabled(z);
        this.b.tvItemDesc.setEnabled(z);
        this.b.groupSettingItemValue.setEnabled(z);
        this.b.tvItemValue.setEnabled(z);
    }

    public final void setValue(int v) {
        this.b.tvItemValue.setText(v);
    }

    public final void setValue(String s) {
        A.checkNotNullParameter(s, "value");
        this.b.tvItemValue.setText(s);
    }

    public final void setValueAlertColor() {
        int v = t.getColor(this.getResources(), Q0.type_red, this.getContext().getTheme());
        this.b.tvItemValue.setTextColor(v);
    }

    public final void setValueDescription(String s) {
        A.checkNotNullParameter(s, "valueDesc");
        this.b.tvItemDesc.setContentDescription(s);
    }

    public static void setValueDescription$default(GeneralSettingValueItemView generalSettingValueItemView0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = "";
        }
        generalSettingValueItemView0.setValueDescription(s);
    }
}

