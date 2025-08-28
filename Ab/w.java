package Ab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.animation.j0;
import java.util.List;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.activity.write.memo.WriteMemoActivity;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.map.AttachMapModel;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.N;
import net.daum.android.cafe.util.t;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class w {
    public w() {
        super();
    }

    public static void a(Activity activity0, String s, String s1, Article article0, int v, t t0) {
        WriteType writeType0;
        t0.putExtraIfNotEmpty("GRPCODE", s);
        t0.putExtraIfNotEmpty("FLDID", s1);
        t0.putExtraIfNotNull("ARTICLE", article0);
        if(v == RequestCode.WRITE_ACTIVITY_EDIT.getCode()) {
            writeType0 = WriteType.Modify;
        }
        else {
            writeType0 = v == RequestCode.WRITE_ACTIVITY_REPLY.getCode() ? WriteType.Reply : WriteType.Write;
        }
        t0.putExtraIfNotNull("WRITE_TYPE", writeType0);
        activity0.startActivityForResult(t0.getIntent(), v);
    }

    public static boolean checkValidationWriteArticleEntity(Context context0, WriteArticleEntity writeArticleEntity0) {
        if(context0 == null) {
            return false;
        }
        if(w.isEmptyContent(writeArticleEntity0.getWritableDataInfoList())) {
            x0.showToast(context0, Z0.WriteFragment_toast_no_content);
            return false;
        }
        if(writeArticleEntity0.checkExceedMaxImageAttachSize()) {
            x0.showToast(context0, Z0.WriteFragment_toast_attach_image_size_over);
            return false;
        }
        if(writeArticleEntity0.checkExceedImageAttachSizePerFile()) {
            x0.showToast(context0, Z0.SelectPhotoView_toast_limit_size);
            return false;
        }
        if(writeArticleEntity0.checkExceedMaxFileAttachSize()) {
            x0.showToast(context0, z.getTemplateMessage(context0, Z0.WriteFragment_toast_attach_file_size_over, new String[]{z.convertByteLongToSimpleText(writeArticleEntity0.getMaxAttachFileSize())}).toString());
            return false;
        }
        return true;
    }

    public static int getAttachCount(List list0, WriteContentType writeContentType0) {
        int v = 0;
        for(Object object0: list0) {
            if(((WritableData)object0).getType() == writeContentType0) {
                ++v;
            }
        }
        return v;
    }

    public static String getMapKey(AttachMapModel attachMapModel0) {
        if(attachMapModel0 == null) {
            return "";
        }
        String s = z.isEmpty(attachMapModel0.getDocId()) ? "0" : attachMapModel0.getDocId();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("emap_" + ((int)(Math.random() * 1000000.0)));
        stringBuilder0.append("^");
        stringBuilder0.append(attachMapModel0.getPositionX().replaceAll("\\.0", ""));
        stringBuilder0.append("^");
        stringBuilder0.append(attachMapModel0.getPositionY().replaceAll("\\.0", ""));
        com.google.common.base.z.z(stringBuilder0, "^", attachMapModel0.getPlaceId(), "^", attachMapModel0.getAddr());
        com.google.common.base.z.z(stringBuilder0, "^", attachMapModel0.getLabel(), "^", attachMapModel0.getRcode());
        return j0.r(stringBuilder0, "^1^", s);
    }

    // 去混淆评级： 低(20)
    public static long getMaxAttachFileSize(boolean z) {
        return z ? 0x1400000L : 0xA00000L;
    }

    public static String getMenuString(Context context0, int v, int v1) {
        if(context0 == null) {
            return "";
        }
        String[] arr_s = context0.getResources().getStringArray(v);
        return arr_s == null || v1 < 0 || v1 >= arr_s.length ? "" : arr_s[v1];
    }

    public static int getTempWriteArticleId(Context context0, Intent intent0) {
        if(intent0 == null) {
            x0.showToast(context0, Z0.WriteActivity_load_temp_write_fail);
            return -1;
        }
        return intent0.getIntExtra("tempWriteArticle", -1);
    }

    public static boolean isBoardManager(Member member0, String s) {
        if(member0 == null) {
            return false;
        }
        String s1 = member0.getUserid();
        return member0.isBoardManager() && z.isNotEmpty(s1) && s1.equals(s);
    }

    public static boolean isEmptyContent(List list0) {
        int v = 0;
        for(Object object0: list0) {
            WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
            if(writableDataInfo0.isText()) {
                v += writableDataInfo0.getContent().trim().length();
            }
        }
        return v == 0;
    }

    // 去混淆评级： 低(20)
    public static boolean isIntentFromShare(String s) {
        return "android.intent.action.SEND".equals(s) || "android.intent.action.SEND_MULTIPLE".equals(s);
    }

    public static boolean isIntentFromWeb2App(String s) {
        return "android.intent.action.VIEW".equals(s);
    }

    public static boolean isVideoUploadFromTypeMobile(Context context0, WriteArticleEntity writeArticleEntity0) {
        return writeArticleEntity0.hasVideoList() && N.checkNetworkConnect(context0) == 3;
    }

    public static String replaceNewLineCharFromTag(String s) {
        return s.replace("<br />", "\n").replaceAll(" ", " ");
    }

    public static String replaceNewLineCharToTag(String s) {
        return s.replace("\n", "<br />").trim().replaceAll(" ", " ");
    }

    public static String replaceNoBreakSpace(String s) {
        return s.replaceAll(" ", " ");
    }

    public static void startWriteArticleActivity(Activity activity0, String s, String s1, Article article0, int v) {
        w.a(activity0, s, s1, article0, v, new t(activity0, CafeWriteArticleActivity.class));
    }

    public static void startWriteMemoActivity(Activity activity0, String s, String s1, Article article0, int v) {
        w.a(activity0, s, s1, article0, v, new t(activity0, WriteMemoActivity.class));
    }
}

