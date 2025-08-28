package net.daum.android.cafe.util;

import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Base64;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.compose.ui.contentcapture.a;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.InvalidParameterException;
import java.text.BreakIterator;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;
import net.daum.android.cafe.model.popular.PopularCategory;
import xd.m;

public final class z {
    public static final String EMPTY_STRING = "";
    public static final Pattern PATTERN_EMBED = null;
    public static final String TEMP_WRITE = "f0e7912a5b8eea2a7f733b40027dc883";
    public static final Pattern a;
    public static final Pattern b;
    public static final Pattern c;
    public static final Pattern d;
    public static final DecimalFormat e;

    static {
        z.PATTERN_EMBED = Pattern.compile("<embed[^>]*(src)=[\"\']?([^>\"\']+)[\"\']?[^>]*>", 2);
        z.a = Pattern.compile("<(/)?([a-zA-Z0-9]*)(\\s[a-zA-Z0-9]*=[^>]*)?(\\s)*(/)?>");
        z.b = Pattern.compile("([a-zA-Z0-9]*)\\s?=\\s?[\"\']?([^\\s>\"\']*)[\"\']?");
        z.c = Pattern.compile("<a href=[\\\"\']show-attach-list:#[\\\"\']?([^>\"\']+)[\"\']?[^>]*>.*?</a>", 2);
        z.d = Pattern.compile("[^A-Za-z0-9.-]");
        z.e = new DecimalFormat("#,###,###");
    }

    public z() {
        super();
    }

    public static String convertAllUrlToLink(String s) {
        Matcher matcher0 = v.RFC3987_WEB_URL.matcher(s);
        StringBuffer stringBuffer0 = new StringBuffer(s.length());
        while(matcher0.find()) {
            matcher0.appendReplacement(stringBuffer0, a.r("<a href=\"", matcher0.group(), "\">", matcher0.group(), "</a>"));
        }
        return matcher0.appendTail(stringBuffer0).toString();
    }

    public static String convertBase64ToString(String s) {
        try {
            return new String(Base64.decode(s.getBytes(), 0), "UTF-8");
        }
        catch(IllegalArgumentException | UnsupportedEncodingException unused_ex) {
            return "";
        }
    }

    public static String convertByteLongToSimpleText(long v) {
        return ((float)v) > 1048576.0f ? String.format("%.1fMB", ((float)(((float)v) / 1048576.0f))) : String.format("%.1fKB", ((float)(((float)v) / 1024.0f)));
    }

    public static String convertStringToBase64(String s) {
        return Base64.encodeToString(s.getBytes(), 0).replace("\n", "");
    }

    public static ArrayList createFilter(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            if(z.isNotEmpty(s)) {
                arrayList0.add(s);
            }
        }
        return arrayList0;
    }

    public static String createPermalink(Article article0) {
        return z.createPermalink(article0, "cafeapp");
    }

    public static String createPermalink(Article article0, String s) {
        if(article0 != null && article0.getCafeInfo() != null) {
            StringBuilder stringBuilder0 = new StringBuilder("https://m.cafe.daum.net/");
            stringBuilder0.append(article0.getCafeInfo().getGrpcode());
            stringBuilder0.append("/");
            stringBuilder0.append(article0.getFldid());
            stringBuilder0.append("/");
            stringBuilder0.append(article0.getDataid());
            if(article0.isSearchOpen()) {
                stringBuilder0.append("?svc=");
                stringBuilder0.append(s);
            }
            return stringBuilder0.toString();
        }
        return "";
    }

    public static String createRedirectLink(PopularCategory popularCategory0) {
        return "https://top.cafe.daum.net/_c21_/popular?direct=true&categorytype=" + popularCategory0.getType() + "&categoryid=" + popularCategory0.getId();
    }

    public static String cutString(String s, int v) {
        if(s == null) {
            return null;
        }
        int v1 = -1;
        int v2 = 0;
        int v3 = 0;
        while(v2 < s.length()) {
            v3 = s.charAt(v2) > 0x7F ? v3 + 2 : v3 + 1;
            if(v3 + 2 <= v) {
                v1 = v2 + 1;
            }
            if(v3 > v) {
                --v2;
                break;
            }
            ++v2;
        }
        if(v2 < s.length()) {
            return v1 >= 0 ? s.substring(0, v1) + ".." : s.substring(0, v2 + 1);
        }
        return s;
    }

    public static String cutStringUpperCase2Byte(String s, int v) {
        if(s == null) {
            return "";
        }
        int v1 = -1;
        int v2 = 0;
        int v3 = 0;
        while(v2 < s.length()) {
            v3 = s.charAt(v2) > 0x7F || s.charAt(v2) >= 65 && s.charAt(v2) <= 90 ? v3 + 2 : v3 + 1;
            if(v3 + 2 <= v) {
                v1 = v2 + 1;
            }
            if(v3 > v) {
                --v2;
                break;
            }
            ++v2;
        }
        if(v2 < s.length()) {
            return v1 >= 0 ? s.substring(0, v1) + "…" : s.substring(0, v2 + 1);
        }
        return s;
    }

    public static String cutStringWithMiddleCustomEllipse(String s, int v, int v1) {
        String s1 = z.cutStringUpperCase2Byte(s, v);
        if(s.length() >= 2) {
            int v2 = s.length();
            int v3 = v2 - 1;
            int v4 = 0;
            while(v3 > 0) {
                v4 = s.charAt(v3) > 0x7F || s.charAt(v3) >= 65 && s.charAt(v3) <= 90 ? v4 + 2 : v4 + 1;
                if(v4 > v1) {
                    break;
                }
                --v3;
            }
            s = s.substring(v3, v2);
        }
        return s1 + "..." + s;
    }

    public static String cutStringWithMiddleEllipse(String s, int v) {
        if(s == null) {
            return null;
        }
        int v1 = v / 2 - 1;
        return z.cutStringWithMiddleCustomEllipse(s, v1, v1);
    }

    public static String cutStringWithoutDot(String s, int v) {
        if(s == null) {
            return null;
        }
        int v1 = 0;
        int v2 = 0;
        while(v1 < s.length()) {
            v2 = s.charAt(v1) > 0x7F ? v2 + 2 : v2 + 1;
            if(v2 > v) {
                break;
            }
            ++v1;
        }
        return v1 >= s.length() ? s : s.substring(0, v1);
    }

    public static boolean equals(String s, String s1) {
        return s != null && s.equals(s1);
    }

    public static String escapeHtmlForOnlyLTGT(CharSequence charSequence0) {
        if(charSequence0 == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = charSequence0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = charSequence0.charAt(v1);
            if(v2 == 60) {
                stringBuilder0.append("&lt;");
            }
            else if(v2 == 62) {
                stringBuilder0.append("&gt;");
            }
            else {
                stringBuilder0.append(((char)v2));
            }
        }
        return stringBuilder0.toString();
    }

    public static String escapeSingleQuoteForSQLLite(String s) {
        return s == null || s.trim().equals("") ? s : s.replace("\'", "\'\'");
    }

    public static List filterNotShowingImageContent(List list0) {
        List list1 = new ArrayList();
        if(list0 != null && list0.size() != 0) {
            for(Object object0: list0) {
                String s = (String)object0;
                if(!z.isNotShowingImageContent(s)) {
                    ((ArrayList)list1).add(s);
                }
            }
        }
        return list1;
    }

    public static String getBreakIteratorSubstring(String s, int v) {
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        int v1 = breakIterator0.following(v - 2);
        return v1 < 0 ? s : s.substring(0, v1);
    }

    public static String getDecimalFormatString(int v) {
        return z.e.format(((long)v));
    }

    // 去混淆评级： 低(20)
    public static String getEmptyStringIfStringNull(String s) {
        return s.toLowerCase().replaceAll(" ", "").equals("null") ? "" : s;
    }

    public static int getGraphemeLength(String s) {
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        return breakIterator0.last();
    }

    public static String getJsonStringArray(String s) {
        if(s == null) {
            return "";
        }
        Matcher matcher0 = Pattern.compile("\\[.*\\]", 0x20).matcher(s);
        return matcher0.find() ? "{ \"list\" : " + matcher0.group().replaceAll("\'", "\"") + "}" : "";
    }

    public static String getJsonStringObject(String s) {
        if(s == null) {
            return "";
        }
        Matcher matcher0 = Pattern.compile("\\{.*\\}", 0x20).matcher(s);
        return matcher0.find() ? matcher0.group() : "";
    }

    public static int getLength(String s) {
        if(s == null) {
            return 0;
        }
        int v1 = 0;
        for(int v = 0; v < s.length(); ++v) {
            v1 = s.charAt(v) > 0x7F ? v1 + 2 : v1 + 1;
        }
        return v1;
    }

    public static int getLengthUpperCase2Byte(String s) {
        if(s == null) {
            return 0;
        }
        int v1 = 0;
        for(int v = 0; v < s.length(); ++v) {
            v1 = s.charAt(v) > 0x7F || s.charAt(v) >= 65 && s.charAt(v) <= 90 ? v1 + 2 : v1 + 1;
        }
        return v1;
    }

    public static String getMatchGroup(String s, String s1) {
        Matcher matcher0 = Pattern.compile(s).matcher(s1);
        return matcher0.find() ? matcher0.group() : null;
    }

    public static Set getQueryParameterNames(Uri uri0) {
        if(uri0 == null) {
            throw new InvalidParameterException("Can\'t get parameter from a null Uri");
        }
        if(uri0.isOpaque()) {
            throw new UnsupportedOperationException("This isn\'t a hierarchical URI.");
        }
        String s = uri0.getEncodedQuery();
        if(s == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        int v = 0;
        do {
            int v1 = s.indexOf(38, v);
            if(v1 == -1) {
                v1 = s.length();
            }
            int v2 = s.indexOf(61, v);
            linkedHashSet0.add(Uri.decode(s.substring(v, (v2 <= v1 && v2 != -1 ? s.indexOf(61, v) : v1))));
            v = v1 + 1;
        }
        while(v < s.length());
        return Collections.unmodifiableSet(linkedHashSet0);
    }

    public static Spanned getTemplateMessage(Context context0, int v, String[] arr_s) {
        return z.getTemplateMessage(context0.getString(v), arr_s);
    }

    public static Spanned getTemplateMessage(String s, String[] arr_s) {
        String[] arr_s1 = s.split("\\{#\\}");
        StringBuffer stringBuffer0 = new StringBuffer();
        int v1 = 0;
        for(int v = 0; true; ++v) {
            String s1 = "";
            if(v >= arr_s1.length) {
                break;
            }
            stringBuffer0.append(arr_s1[v]);
            if(v < arr_s1.length - 1) {
                if(v < arr_s.length) {
                    s1 = z.escapeHtmlForOnlyLTGT(arr_s[v]);
                }
                else {
                    bc.a.e("errorExpr : %s", new Object[]{s});
                }
                stringBuffer0.append(s1);
            }
            v1 = v;
        }
        if(s.endsWith("{#}")) {
            if(v1 < arr_s.length) {
                stringBuffer0.append(arr_s[v1]);
                return Html.fromHtml(stringBuffer0.toString());
            }
            bc.a.e("errorExpr : %s", new Object[]{s});
        }
        return Html.fromHtml(stringBuffer0.toString());
    }

    public static Map getValueFromQueryString(String s) {
        Map map0 = new HashMap();
        try {
            String[] arr_s = URLDecoder.decode(s, "utf-8").replaceAll("\\+", "%20").split("&");
            for(int v = 0; v < arr_s.length; ++v) {
                String[] arr_s1 = arr_s[v].split("=");
                if(arr_s1.length > 1) {
                    ((HashMap)map0).put(arr_s1[0], arr_s1[1]);
                }
            }
        }
        catch(UnsupportedEncodingException unused_ex) {
        }
        return map0;
    }

    public static boolean hasEmoji(String s) {
        if(s == null) {
            return false;
        }
        int v = 0;
        while(v < s.length()) {
            if(Character.getType(s.charAt(v)) != 19 && Character.getType(s.charAt(v)) != 28) {
                ++v;
                continue;
            }
            return true;
        }
        return false;
    }

    public static boolean hasNotAcceptedCharacter(CharSequence charSequence0) {
        return z.d.matcher(charSequence0).find();
    }

    public static String htmlTextFromLTGT(String s) {
        return s.replace("&lt;", "<").replace("&gt;", ">");
    }

    public static boolean isAddFilePattern(String s) {
        return s == null ? false : s.startsWith("show-attach-list:#");
    }

    public static boolean isEmpty(CharSequence charSequence0) {
        return charSequence0 == null || charSequence0.length() == 0;
    }

    public static Boolean isMatchFind(String s, String s1) {
        return Boolean.valueOf(Pattern.compile(s).matcher(s1).find());
    }

    public static boolean isNotEmpty(CharSequence charSequence0) {
        return !z.isEmpty(charSequence0);
    }

    // 去混淆评级： 中等(60)
    public static boolean isNotShowingImageContent(String s) {
        return !z.isMatchFind("https?://i1.daumcdn.net/", s).booleanValue() && !z.isMatchFind("https?://1.daumcdn.net/deco", s).booleanValue() && !z.isMatchFind("https?://mobilemap.daum.net/", s).booleanValue() && !z.isMatchFind("https?://map2.daum.net/", s).booleanValue() && !z.isMatchFind("https?://m1.daumcdn.net/cafeimg/mobile/app/swf_errorimg.png", s).booleanValue() ? z.isMatchFind("https?://mk.kakaocdn.net/", s).booleanValue() : true;
    }

    public static boolean isNotVailidNicknameLength(String s) {
        return z.lengthByKorean2Bytes(s) < 4;
    }

    public static boolean isTxAttachmentButton(String s) {
        return s.contains("xxjavascript:");
    }

    // 去混淆评级： 低(20)
    public static boolean isUrlPattern(String s) {
        return V.isHttpScheme(s) ? v.RFC3987_WEB_URL.matcher(s).find() : false;
    }

    public static String join(Collection collection0, String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        Iterator iterator0 = collection0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuilder0.append(object0.toString());
        }
        while(iterator0.hasNext()) {
            stringBuilder0.append(s);
            Object object1 = iterator0.next();
            stringBuilder0.append(object1.toString());
        }
        return stringBuilder0.toString();
    }

    public static int lengthBaseKorean(String s) {
        int v = z.lengthByKorean2Bytes(s);
        return v % 2 == 0 ? v / 2 : v / 2 + 1;
    }

    public static int lengthByKorean2Bytes(String s) {
        if(s == null) {
            return 0;
        }
        int v1 = 0;
        for(int v = 0; v < s.length(); ++v) {
            v1 = s.charAt(v) > 0x7F ? v1 + 2 : v1 + 1;
        }
        return v1;
    }

    public static boolean limitByteLength(EditText editText0, TextView textView0, int v) {
        boolean z = false;
        if(editText0 == null) {
            return false;
        }
        String s = editText0.getEditableText().toString();
        if(z.getLength(s) > v) {
            editText0.setText(z.cutStringWithoutDot(s, v));
            editText0.setSelection(editText0.length());
            z = true;
        }
        textView0.setText(String.valueOf(z.getLength(editText0.getEditableText().toString())));
        return z;
    }

    public static void limitEditTextByByteLength(EditText editText0, int v, String s) {
        if(editText0 == null) {
            return;
        }
        String s1 = editText0.getEditableText().toString();
        if(z.getLength(s1) > v) {
            editText0.setText(z.cutStringWithoutDot(s1, v));
            editText0.setSelection(editText0.length());
            Context context0 = editText0.getContext();
            if(context0 != null) {
                Toast.makeText(context0, z.getTemplateMessage(s, new String[]{Integer.toString(v / 2)}), 0).show();
            }
        }
    }

    public static boolean limitEditTextByByteLength(EditText editText0, int v) {
        return z.limitEditTextByByteLength(editText0, v, Z0.common_text_limit_over);
    }

    public static boolean limitEditTextByByteLength(EditText editText0, int v, int v1) {
        if(editText0 == null) {
            return false;
        }
        String s = editText0.getEditableText().toString();
        if(z.getLength(s) > v) {
            editText0.setText(z.cutStringWithoutDot(s, v));
            editText0.setSelection(editText0.length());
            Context context0 = editText0.getContext();
            if(context0 != null) {
                Toast.makeText(context0, z.getTemplateMessage(context0, v1, new String[]{Integer.toString(v / 2)}), 0).show();
            }
            return true;
        }
        return false;
    }

    public static boolean limitEditTextByCharLength(EditText editText0, int v) {
        int v1 = Z0.common_text_limit_over;
        if(editText0 != null) {
            Editable editable0 = editText0.getEditableText();
            if(editText0.length() > v) {
                editText0.setText(editable0.delete(v, editable0.length()));
                editText0.setSelection(editText0.length());
                Context context0 = editText0.getContext();
                if(context0 != null) {
                    x0.showToast(context0, z.getTemplateMessage(context0, v1, new String[]{Integer.toString(v)}));
                }
                return true;
            }
        }
        return false;
    }

    public static boolean limitEditTextByLengthForWriteTitle(EditText editText0, int v) {
        return z.limitEditTextCountWithAlert(editText0, v, Z0.WriteFragment_alert_max_title_length);
    }

    public static boolean limitEditTextCountWithAlert(EditText editText0, int v, int v1) {
        if(editText0 == null) {
            return false;
        }
        Editable editable0 = editText0.getEditableText();
        if(editText0.length() > v) {
            if(Character.isLowSurrogate(editable0.charAt(v))) {
                --v;
            }
            editText0.setText(editable0.delete(v, editable0.length()));
            editText0.setSelection(editText0.length());
            Context context0 = editText0.getContext();
            if(context0 != null) {
                Spanned spanned0 = z.getTemplateMessage(context0, v1, new String[]{Integer.toString(v)});
                new m(context0).setTitle(spanned0.toString()).setNeutralButton(Z0.ok, new G(22)).show();
            }
            return true;
        }
        return false;
    }

    public static String makePcUrl(String s, String s1, String s2) {
        return net.daum.android.cafe.dao.base.a.INSTANCE.getDesktopSiteUrl(s, s1, s2);
    }

    public static String makePcUrl(Article article0) {
        return z.makePcUrl(article0.getCafeInfo().getGrpcode(), article0.getFldid(), Integer.toString(article0.getDataid()));
    }

    public static String makePcUrl(ArticleMeta articleMeta0) {
        return z.makePcUrl(articleMeta0.getGrpcode(), articleMeta0.getFldid(), articleMeta0.getDataid());
    }

    public static String makePcUrl(NoticeCafeAction noticeCafeAction0) {
        return z.makePcUrl(noticeCafeAction0.getGrpcode(), noticeCafeAction0.getFldid(), noticeCafeAction0.getDataid());
    }

    public static String makePcUrl(NoticeNewComment noticeNewComment0) {
        return z.makePcUrl(noticeNewComment0.getGrpcode(), noticeNewComment0.getFldid(), noticeNewComment0.getDataid());
    }

    public static String makeStartEndTimeToast(Context context0, NestedCafeException nestedCafeException0) {
        String s1;
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        String s = "";
        try {
            s1 = "";
            s1 = K.convertToDateFormatForMeridiem(K.parseForArticle(nestedCafeException0.getNestException().getStartTime()));
            s = K.defaultMobileTime(K.parseForArticle(nestedCafeException0.getNestException().getEndTime()));
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        if(z.isNotEmpty(s1) && z.isNotEmpty(s)) {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.MCAFE_NOTICE_URGENCY_FAVORIE_ACTION_TOAST, new String[]{s1, s}));
            return spannableStringBuilder0.toString();
        }
        return context0.getResources().getString(Z0.FavoriteActionTemplateForCafe_toast_failed);
    }

    public static String makeStringExcludeSpecialCharacter(String s) {
        if(z.isEmpty(s)) {
            return "";
        }
        String s1 = s.length() <= 0 || !"*".equals(s.substring(0, 1)) ? s : s.substring(1);
        return s1.length() <= 0 || !"*".equals(s1.substring(s1.length() - 1)) ? s1 : s1.substring(0, s.length() - 1);
    }

    public static String matchAndReplaceAll(String s, Pattern pattern0, String s1) {
        if(s != null && s != "") {
            Matcher matcher0 = pattern0.matcher(s);
            return matcher0.find() ? matcher0.replaceAll(s1) : s;
        }
        return s;
    }

    public static String matchAndReplaceAllForEmbed(String s, Pattern pattern0) {
        if(s != null && s != "") {
            Matcher matcher0 = pattern0.matcher(s);
            while(matcher0.find()) {
                s = z.isUrlPattern(matcher0.group(2)) ? s.replace(matcher0.group(0), "<div class=\"msgBox\"><div style=\"overflow:hidden;padding:14.66px 16px\"><div style=\"float:left;margin-right:12px\"><img src=\"https://m1.daumcdn.net/cafeimg/mobile/app/swf_errorimg.png\" height=\"50\" width=\"64\" alt=\"에러 이미지\"></div><div style=\"overflow:hidden;text-align:left\"><span style=\"color: #666;font-size: 13px;line-height:17px\"> 해당 OS에서는 플래시파일 재생을 지원하지 않습니다.</span></div></div></div>") : s.replace(matcher0.group(0), "");
            }
            return s.replace("</embed>", "");
        }
        return s;
    }

    public static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }

    public static String removeAttachTag(String s) {
        Matcher matcher0 = z.c.matcher(s);
        return matcher0.find() ? s.replace(matcher0.group(0), "") : s;
    }

    public static String removeBlankTarget(String s) {
        Matcher matcher0 = z.a.matcher(s);
        while(matcher0.find()) {
            String s1 = matcher0.group();
            Matcher matcher1 = z.b.matcher(s1);
            while(matcher1.find()) {
                if(matcher1.group(1) != null && matcher1.group(1).equalsIgnoreCase("target") && matcher1.group(2) != null && matcher1.group(2).equalsIgnoreCase("_blank")) {
                    s = s.replace(matcher1.group(), "");
                }
            }
        }
        return s;
    }

    public static final String removeHtmlTags(String s) {
        return z.matchAndReplaceAll(s, z.a, "");
    }

    public static CharSequence replace(CharSequence charSequence0, Matcher matcher0, CharSequence charSequence1) {
        return y.replace(charSequence0, matcher0, charSequence1);
    }

    public static String replaceEmbedTag(String s) {
        if(z.isEmpty(s)) {
            return s;
        }
        int v = s.length();
        for(int v1 = 0; v1 <= v - 5; ++v1) {
            if(s.regionMatches(true, v1, "embed", 0, 5)) {
                return z.matchAndReplaceAllForEmbed(s, z.PATTERN_EMBED);
            }
        }
        return s;
    }

    public static String replaceFullSpaceToHalfSpace(String s) {
        return s == null ? "" : s.replaceAll("　", " ").trim();
    }

    public static String replaceSpaceToNoBlockSpace(String s) {
        if(s == null) {
            s = "";
        }
        return s.replaceAll(" ", " ");
    }

    @Deprecated
    public static String separateLargeNumberByComma(int v) {
        Formatter formatter0 = new Formatter().format("%,d", v);
        formatter0.close();
        return formatter0.toString();
    }

    @Deprecated
    public static String separateLargeNumberByComma(long v) {
        Formatter formatter0 = new Formatter().format("%,d", v);
        formatter0.close();
        return formatter0.toString();
    }

    public static void setLimitEditTextByLength(EditText editText0, int v) {
        editText0.addTextChangedListener(new x(editText0, v));
    }

    public static void setLimitEditTextByLength(EditText editText0, int v, Consumer consumer0) {
        editText0.addTextChangedListener(new w(editText0, v, consumer0));
    }

    public static String unescapeSingleQuoteForSQLLite(String s) {
        return s == null || s.trim().equals("") ? s : s.replace("\'\'", "\'");
    }
}

