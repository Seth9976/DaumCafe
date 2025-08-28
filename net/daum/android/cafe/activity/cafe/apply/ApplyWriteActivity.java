package net.daum.android.cafe.activity.cafe.apply;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.G;
import androidx.fragment.app.Q0;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import g9.C;
import g9.I;
import g9.x;
import java.util.ArrayList;
import java.util.Map;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.PickerError;
import net.daum.android.cafe.activity.photo.m;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.a;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.apply.ApplyWriteResult;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.util.x0;

public class ApplyWriteActivity extends I {
    public String A;
    public static final String ARTICLEID = "ARTICLEID";
    public int B;
    public String C;
    public String D;
    public boolean E;
    public int F;
    public static final String FLDID = "FLDID";
    public final x G;
    public static final String GRPCODE = "GRPCODE";
    public static final String ISLEVELUP = "ISLEVELUP";
    public static final String PERIOD = "PERIOD";
    public static final String TITLE = "TITLE";
    public Q0 x;
    public C y;
    public String z;

    public ApplyWriteActivity() {
        super();
        this.G = new x(this);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final G getOnBackPressedCallback() {
        return this.G;
    }

    public static Intent newIntent(Context context0, String s, String s1, String s2, String s3, int v, boolean z) {
        Intent intent0 = new Intent(context0, ApplyWriteActivity.class);
        intent0.putExtra("GRPCODE", s);
        intent0.putExtra("FLDID", s1);
        intent0.putExtra("TITLE", s2);
        intent0.putExtra("PERIOD", s3);
        intent0.putExtra("ARTICLEID", v);
        intent0.putExtra("ISLEVELUP", z);
        return intent0;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            if(v == RequestCode.GET_PHOTO.getCode()) {
                try {
                    ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
                    this.y.onPickImage(((String)arrayList0.get(0)), this.F);
                }
                catch(Exception unused_ex) {
                    Toast.makeText(this, Z0.ResizePhotoException_attach_fail, 0).show();
                }
            }
        }
        else if(v1 == 0 && v == RequestCode.GET_PHOTO.getCode()) {
            int v2 = intent0.getIntExtra("pickerErrorCode", 0);
            x0.showToast(this, PickerError.Companion.getMessage(v2));
        }
    }

    @Override  // g9.I
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_apply_write);
        Intent intent0 = this.getIntent();
        this.z = intent0.getStringExtra("GRPCODE");
        this.A = intent0.getStringExtra("FLDID");
        this.C = intent0.getStringExtra("TITLE");
        this.D = intent0.getStringExtra("PERIOD");
        this.B = intent0.getIntExtra("ARTICLEID", -1);
        boolean z = intent0.getBooleanExtra("ISLEVELUP", false);
        this.E = z;
        this.y = C.newInstance(this.z, this.A, this.D, this.B, this.C, z);
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        this.x = q00;
        q00.replace(T0.fragment_apply_write_wrap, this.y, C.TAG);
        this.x.commit();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onPause() {
        super.onPause();
        this.overridePendingTransition(N0.hold, N0.slide_down);
    }

    public void onWriteSuccess(ApplyWriteResult applyWriteResult0) {
        String s = this.z;
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = this.A;
        if(s2 != null) {
            s1 = s2;
        }
        String s3 = Integer.toString(applyWriteResult0.getConfig().getArticleId());
        Map map0 = new a().grpCode(s).fldId(s1).dataId(s3).build();
        Meta meta0 = new Builder().id(s + "_" + s1 + "_" + s3).author(applyWriteResult0.getConfig().getNickName()).build();
        t.pageViewWithQuery((this.E ? Section.level : Section.apply), Page.write_page, map0, meta0);
        Intent intent0 = new Intent();
        intent0.putExtra("ARTICLEID", applyWriteResult0.getConfig().getArticleId());
        intent0.putExtra("GRPCODE", this.z);
        intent0.putExtra("FLDID", this.A);
        intent0.putExtra("TITLE", this.C);
        intent0.putExtra("PERIOD", this.D);
        intent0.putExtra("ISLEVELUP", this.E);
        this.setResult(-1, intent0);
        this.finish();
    }

    public void startGetPhotoActivity(int v) {
        t.click((this.E ? Section.level : Section.apply), Page.write_page, Layer.img_add_btn);
        this.F = v;
        m.builder().needUpload(this.z, UploadContentType.CAFE_IMAGE, "apply").startActivity(this, RequestCode.GET_PHOTO.getCode());
    }
}

