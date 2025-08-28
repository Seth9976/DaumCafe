package com.kakao.keditor.plugin.common;

import Bb.h;
import U7.p;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.v;
import com.kakao.common.view.SoftInputKt;
import com.kakao.common.widget.ContentDescriptionKt;
import com.kakao.keditor.R.color;
import com.kakao.keditor.R.id;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.R.string;
import com.kakao.keditor.R.style;
import com.kakao.keditor.util.SimpleTextWatcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\n\u0010\u000BJ/\u0010\f\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0011\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u00072\u0006\u0010\u000E\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001D\u001A\u0004\u0018\u00010\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\b\u0010\u001B\u001A\u0004\u0018\u00010\u001A2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ!\u0010 \u001A\u00020\u00152\u0006\u0010\u001F\u001A\u00020\u001C2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b \u0010!J\u0019\u0010\"\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b\"\u0010\u0017R\u0014\u0010#\u001A\u00020\u00048\u0002X\u0082D\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u001C\u0010\'\u001A\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\'\u0010(R,\u0010*\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b*\u0010+\u00A8\u0006-"}, d2 = {"Lcom/kakao/keditor/plugin/common/LinkFormDialog;", "Landroidx/fragment/app/v;", "<init>", "()V", "", "url", "title", "", "isImageLink", "isModifyMode", "isEnableConfirm", "(Ljava/lang/String;Ljava/lang/String;ZZ)Z", "isValidData", "(ZLjava/lang/String;Ljava/lang/String;Z)Z", "text", "isNeedHttpProtocolBelowText", "(Ljava/lang/String;)Z", "isValidUrl", "isNotEmptyText", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "DEFAULT_SCHEME", "Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "ALLOWED_TYPE_PATTERN", "Ljava/util/regex/Pattern;", "Lkotlin/Function2;", "confirmListener", "LU7/p;", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LinkFormDialog extends v {
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000E\u001A\u00020\r2\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001A\u00020\u00072\u001A\u0010\f\u001A\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\t¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/common/LinkFormDialog$Companion;", "", "<init>", "()V", "", "linkTitle", "url", "", "isImageLink", "Lkotlin/Function2;", "", "Lkotlin/L;", "confirmListener", "Lcom/kakao/keditor/plugin/common/LinkFormDialog;", "newInstance", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLU7/p;)Lcom/kakao/keditor/plugin/common/LinkFormDialog;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final LinkFormDialog newInstance(CharSequence charSequence0, CharSequence charSequence1, boolean z, p p0) {
            A.checkNotNullParameter(p0, "confirmListener");
            LinkFormDialog linkFormDialog0 = new LinkFormDialog();
            Bundle bundle0 = new Bundle();
            bundle0.putCharSequence("linkTitle", charSequence0);
            bundle0.putCharSequence("url", charSequence1);
            bundle0.putBoolean("isImageLink", z);
            linkFormDialog0.setArguments(bundle0);
            linkFormDialog0.confirmListener = p0;
            return linkFormDialog0;
        }

        public static LinkFormDialog newInstance$default(Companion linkFormDialog$Companion0, CharSequence charSequence0, CharSequence charSequence1, boolean z, p p0, int v, Object object0) {
            if((v & 1) != 0) {
                charSequence0 = "";
            }
            if((v & 2) != 0) {
                charSequence1 = "";
            }
            if((v & 4) != 0) {
                z = false;
            }
            return linkFormDialog$Companion0.newInstance(charSequence0, charSequence1, z, p0);
        }
    }

    private final Pattern ALLOWED_TYPE_PATTERN;
    public static final Companion Companion;
    private final String DEFAULT_SCHEME;
    private p confirmListener;

    static {
        LinkFormDialog.Companion = new Companion(null);
    }

    public LinkFormDialog() {
        super();
        this.DEFAULT_SCHEME = "http";
        this.ALLOWED_TYPE_PATTERN = Pattern.compile("(^https?:\\/\\/.+\\..+|[^@]+@[^@]+\\.[^@]+|mailto:[^@]+@[^@]+\\.[^@]+|^tel:\\d{2,5}(-\\d{2,5}){0,3})");
    }

    // 去混淆评级： 中等(50)
    private final boolean isEnableConfirm(String s, String s1, boolean z, boolean z1) {
        return (z1 && s.length() == 0 || this.isValidUrl(s) || this.isValidUrl(this.DEFAULT_SCHEME + "://" + s)) && (z || !T.isBlank(T.trim(s1).toString()));
    }

    // 去混淆评级： 低(20)
    private final boolean isNeedHttpProtocolBelowText(String s) {
        return !this.ALLOWED_TYPE_PATTERN.matcher(s).matches() && this.ALLOWED_TYPE_PATTERN.matcher(this.DEFAULT_SCHEME + "://" + s).matches();
    }

    private final boolean isNotEmptyText(String s) {
        return N.replace$default(s, ".", "", false, 4, null).length() > 0 && s.length() > 0;
    }

    // 去混淆评级： 中等(60)
    private final boolean isValidData(boolean z, String s, String s1, boolean z1) {
        return z ? s.length() > 0 || z1 : s1.length() > 0 && (s.length() > 0 || z1);
    }

    private final boolean isValidUrl(String s) {
        return this.ALLOWED_TYPE_PATTERN.matcher(s).matches();
    }

    @Override  // androidx.fragment.app.v
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            dialog0.setCanceledOnTouchOutside(true);
        }
        Dialog dialog1 = this.getDialog();
        if(dialog1 != null) {
            Window window0 = dialog1.getWindow();
            if(window0 != null) {
                window0.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setStyle(1, style.KeditorDialog);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            Window window0 = dialog0.getWindow();
            if(window0 != null) {
                window0.setSoftInputMode(20);
            }
        }
        Dialog dialog1 = this.getDialog();
        if(dialog1 != null) {
            dialog1.setOnShowListener(new b(this, 0));
        }
        return layoutInflater0.inflate(layout.ke_dialog_link_form, viewGroup0);
    }

    private static final void onCreateView$lambda$0(LinkFormDialog linkFormDialog0, DialogInterface dialogInterface0) {
        A.checkNotNullParameter(linkFormDialog0, "this$0");
        View view0 = linkFormDialog0.getView();
        if(view0 != null) {
            view0.announceForAccessibility(linkFormDialog0.getString(string.cd_alert_link_opened));
        }
        Context context0 = linkFormDialog0.getContext();
        if(context0 != null) {
            SoftInputKt.showSoftInput$default(context0, false, 1, null);
        }
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        View view1 = view0.findViewById(id.ke_edit_link_url);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        View view2 = view0.findViewById(id.ke_edit_link_title);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        View view3 = view0.findViewById(id.ke_edit_link_title_layout);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        View view4 = view0.findViewById(id.ke_dialog_cancel);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        View view5 = view0.findViewById(id.ke_dialog_confirm);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        Bundle bundle1 = this.getArguments();
        CharSequence charSequence0 = null;
        CharSequence charSequence1 = bundle1 == null ? null : bundle1.getCharSequence("url");
        Bundle bundle2 = this.getArguments();
        boolean z = bundle2 == null ? false : bundle2.getBoolean("isImageLink");
        boolean z1 = charSequence1 != null && charSequence1.length() > 0;
        Bundle bundle3 = this.getArguments();
        if(bundle3 != null) {
            charSequence0 = bundle3.getCharSequence("linkTitle");
        }
        ((EditText)view2).setText(charSequence0);
        ((EditText)view1).setText(charSequence1);
        view5.setEnabled(this.isEnableConfirm(((EditText)view1).getText().toString(), ((EditText)view2).getText().toString(), z, z1));
        ((EditText)view1).addTextChangedListener(new SimpleTextWatcher(this, ((EditText)view2), z, z1) {
            final View $confirm;
            final EditText $editTitle;
            final boolean $isImageLink;
            final boolean $isModifyMode;

            {
                this.$confirm = view0;
                LinkFormDialog.this = linkFormDialog0;
                this.$editTitle = editText0;
                this.$isImageLink = z;
                this.$isModifyMode = z1;
                super();
            }

            @Override  // com.kakao.keditor.util.SimpleTextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                A.checkNotNullParameter(charSequence0, "s");
                String s = this.$editTitle.getText().toString();
                boolean z = LinkFormDialog.this.isEnableConfirm(charSequence0.toString(), s, this.$isImageLink, this.$isModifyMode);
                this.$confirm.setEnabled(z);
            }
        });
        ((EditText)view2).addTextChangedListener(new SimpleTextWatcher(this, ((EditText)view1), z, z1) {
            final View $confirm;
            final EditText $editUrl;
            final boolean $isImageLink;
            final boolean $isModifyMode;

            {
                this.$confirm = view0;
                LinkFormDialog.this = linkFormDialog0;
                this.$editUrl = editText0;
                this.$isImageLink = z;
                this.$isModifyMode = z1;
                super();
            }

            @Override  // com.kakao.keditor.util.SimpleTextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                A.checkNotNullParameter(charSequence0, "s");
                String s = this.$editUrl.getText().toString();
                boolean z = LinkFormDialog.this.isEnableConfirm(s, charSequence0.toString(), this.$isImageLink, this.$isModifyMode);
                this.$confirm.setEnabled(z);
            }
        });
        if(z) {
            ((LinearLayout)view3).setVisibility(8);
        }
        else {
            ((LinearLayout)view3).setVisibility(0);
            Editable editable0 = ((EditText)view2).getText();
            A.checkNotNullExpressionValue(editable0, "getText(...)");
            if(editable0.length() == 0) {
                ((EditText)view2).setEnabled(true);
                Context context0 = this.getContext();
                if(context0 != null) {
                    ((EditText)view2).setTextColor(context0.getResources().getColor(color.ke_color_text));
                }
            }
            else {
                ((EditText)view2).setEnabled(false);
                Context context1 = this.getContext();
                if(context1 != null) {
                    ((EditText)view2).setTextColor(context1.getResources().getColor(color.ke_color_text_disabled));
                }
            }
        }
        ContentDescriptionKt.applyAccessibilityInfo$default(view4, G.getOrCreateKotlinClass(Button.class), null, null, null, null, 30, null);
        ContentDescriptionKt.applyAccessibilityInfo$default(view5, G.getOrCreateKotlinClass(Button.class), null, null, null, null, 30, null);
        view4.setOnClickListener(new h(this, 12));
        view5.setOnClickListener(new a(((EditText)view1), ((EditText)view2), this, z, z1));
    }

    private static final void onViewCreated$lambda$3(LinkFormDialog linkFormDialog0, View view0) {
        A.checkNotNullParameter(linkFormDialog0, "this$0");
        Dialog dialog0 = linkFormDialog0.getDialog();
        if(dialog0 != null) {
            dialog0.dismiss();
        }
    }

    private static final void onViewCreated$lambda$4(EditText editText0, EditText editText1, LinkFormDialog linkFormDialog0, boolean z, boolean z1, View view0) {
        A.checkNotNullParameter(editText0, "$editUrl");
        A.checkNotNullParameter(editText1, "$editTitle");
        A.checkNotNullParameter(linkFormDialog0, "this$0");
        String s = editText0.getText().toString();
        String s1 = editText1.getText().toString();
        if(linkFormDialog0.isValidData(z, s, s1, z1)) {
            if((s == null || T.isBlank(s)) && z1) {
                p p0 = linkFormDialog0.confirmListener;
                if(p0 != null) {
                    p0.invoke(null, s1);
                }
            }
            else if(linkFormDialog0.isNeedHttpProtocolBelowText(s)) {
                p p1 = linkFormDialog0.confirmListener;
                if(p1 != null) {
                    p1.invoke(linkFormDialog0.DEFAULT_SCHEME + "://" + s, s1);
                }
            }
            else {
                p p2 = linkFormDialog0.confirmListener;
                if(p2 != null) {
                    p2.invoke(s, s1);
                }
            }
            Dialog dialog0 = linkFormDialog0.getDialog();
            if(dialog0 != null) {
                dialog0.dismiss();
            }
        }
    }
}

