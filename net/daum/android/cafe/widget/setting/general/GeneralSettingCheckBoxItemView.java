package net.daum.android.cafe.widget.setting.general;

import Ib.u2;
import Od.a;
import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u001F\u001A\u00020 2\u001C\u0010!\u001A\u0018\u0012\u0004\u0012\u00020\u001B\u0012\u0004\u0012\u00020 0\"j\b\u0012\u0004\u0012\u00020\u001B`#J\u000E\u0010$\u001A\u00020 2\u0006\u0010%\u001A\u00020\u0007J\u0012\u0010&\u001A\u00020 2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001A\u00020 2\u0006\u0010*\u001A\u00020\u001BH\u0016R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u000FR\u0014\u0010\u0014\u001A\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000FR\u0014\u0010\u0016\u001A\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u0019R$\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001A\u001A\u00020\u001B8F@FX\u0086\u000E¢\u0006\f\u001A\u0004\b\u001A\u0010\u001C\"\u0004\b\u001D\u0010\u001E¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/widget/setting/general/GeneralSettingCheckBoxItemView;", "Lnet/daum/android/cafe/widget/setting/general/BaseGeneralSettingItemView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ItemSettingCheckboxBinding;", "tvDescription", "Landroid/widget/TextView;", "getTvDescription", "()Landroid/widget/TextView;", "tvTitle", "getTvTitle", "ivIsNewSetting", "getIvIsNewSetting", "ivIsCafeOnly", "getIvIsCafeOnly", "ivHasNewValueBadge", "Landroid/widget/ImageView;", "getIvHasNewValueBadge", "()Landroid/widget/ImageView;", "isChecked", "", "()Z", "setChecked", "(Z)V", "setOnCheckChanged", "", "listener", "Lkotlin/Function1;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "setContentDescription", "titleDescRes", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "onSetEnabled", "enabled", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GeneralSettingCheckBoxItemView extends a {
    public static final int $stable = 8;
    public final u2 b;
    public final TextView c;

    public GeneralSettingCheckBoxItemView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public GeneralSettingCheckBoxItemView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public GeneralSettingCheckBoxItemView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        u2 u20 = u2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(u20, "inflate(...)");
        this.b = u20;
        A.checkNotNullExpressionValue(u20.tvIconIsCafeOnly, "tvIconIsCafeOnly");
        this.c = u20.tvIconIsCafeOnly;
        this.a(context0, attributeSet0, v);
    }

    public GeneralSettingCheckBoxItemView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public final boolean isChecked() {
        return this.b.swItemCheck.getChecked();
    }

    @Override  // Nd.a
    public void onSetEnabled(boolean z) {
        this.b.settingItem.setEnabled(z);
        this.b.tvItemTitle.setEnabled(z);
        this.b.tvItemDesc.setEnabled(z);
        this.b.swItemCheck.setEnabled(z);
    }

    public final void setChecked(boolean z) {
        this.b.swItemCheck.setChecked(z);
    }

    public final void setContentDescription(int v) {
        String s = this.getContext().getString((this.isChecked() ? Z0.setting_item_checkbox_selected_description : Z0.setting_item_checkbox_not_selected_description));
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.setTitleDescription(this.getContext().getString(v) + " " + s);
    }

    public final void setOnCheckChanged(l l0) {
        A.checkNotNullParameter(l0, "listener");
        this.setOnClickListener(new A9.a(10, this, l0));
        this.b.swItemCheck.setListener(l0);
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        super.setOnClickListener(view$OnClickListener0);
        this.b.swItemCheck.setOnItemClickListener(view$OnClickListener0);
    }
}

