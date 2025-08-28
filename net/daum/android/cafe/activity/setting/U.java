package net.daum.android.cafe.activity.setting;

import Ib.e0;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.setting.SettingManager;

public final class u implements c {
    public final z b;

    public u(z z0) {
        super();
        this.b = z0;
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null) {
                Uri uri0 = intent0.getData();
                if(uri0 != null) {
                    z z0 = this.b;
                    String s = z0.getFileUtil().getFileNameFromUri(uri0);
                    if(net.daum.android.cafe.util.z.isNotEmpty(s)) {
                        String s1 = V.getFileExtension(s);
                        A.checkNotNullExpressionValue(s1, "getFileExtension(...)");
                        Locale locale0 = Locale.getDefault();
                        A.checkNotNullExpressionValue(locale0, "getDefault(...)");
                        String s2 = s1.toLowerCase(locale0);
                        A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
                        if(!A.areEqual(s2, "otf")) {
                            Locale locale1 = Locale.getDefault();
                            A.checkNotNullExpressionValue(locale1, "getDefault(...)");
                            String s3 = s1.toLowerCase(locale1);
                            A.checkNotNullExpressionValue(s3, "toLowerCase(...)");
                            if(!A.areEqual(s3, "ttf")) {
                                e0 e00 = z0.m;
                                A.checkNotNull(e00);
                                e00.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_default);
                                e0 e01 = z0.m;
                                A.checkNotNull(e01);
                                e01.viewSettingCustomFont.setDescription(Z0.LabSettingFragment_use_customize_font_desc);
                                Toast.makeText(z0.getContext(), Z0.LabSettingFragment_use_customize_font_error_not_supported, 0).show();
                                return;
                            }
                        }
                        try {
                            String s4 = V.fileCopy(uri0, V.getUserFontDir(), "NanumBarunGothicLight.otf");
                            A.checkNotNullExpressionValue(s4, "fileCopy(...)");
                            SettingManager.setCustomiseFontPath(s4);
                            SettingManager.setCustomFontName(s);
                            e0 e02 = z0.m;
                            A.checkNotNull(e02);
                            e02.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_used);
                            e0 e03 = z0.m;
                            A.checkNotNull(e03);
                            String s5 = String.format("%s : %s\n%s", Arrays.copyOf(new Object[]{z0.getText(Z0.LabSettingFragment_use_customize_font_name), s, z0.getText(Z0.LabSettingFragment_use_customize_font_desc)}, 3));
                            A.checkNotNullExpressionValue(s5, "format(...)");
                            e03.viewSettingCustomFont.setDescription(s5);
                        }
                        catch(IOException unused_ex) {
                            e0 e04 = z0.m;
                            A.checkNotNull(e04);
                            e04.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_default);
                            e0 e05 = z0.m;
                            A.checkNotNull(e05);
                            e05.viewSettingCustomFont.setDescription(Z0.LabSettingFragment_use_customize_font_desc);
                            Toast.makeText(z0.getContext(), Z0.LabSettingFragment_use_customize_font_error_failed, 0).show();
                        }
                    }
                }
            }
        }
    }
}

