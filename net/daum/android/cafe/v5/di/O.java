package net.daum.android.cafe.v5.di;

import Cc.f;
import Hb.C;
import Hb.e;
import Hb.s;
import Hb.u;
import Hb.w;
import Hb.z;
import Kb.b;
import Lb.g;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.db.CafeDatabase;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryDB;
import net.daum.android.cafe.db.history.visit.VisitLogDao;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.push.NotificationDatabase;
import net.daum.android.cafe.push.h;
import net.daum.android.cafe.util.U;
import net.daum.android.cafe.v5.data.local.d;
import ub.a;
import ub.c;

public final class o {
    public static final int $stable;
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b provideArticleHistoryDao(ArticleHistoryDB articleHistoryDB0) {
        A.checkNotNullParameter(articleHistoryDB0, "database");
        return articleHistoryDB0.articleHistoryDao();
    }

    public final vb.b provideBitmapUtils(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new vb.b(context0);
    }

    public final e provideCafeApi() {
        return v.getCafeApi();
    }

    public final a provideCafeDraftArticleApi() {
        return v.INSTANCE.getArticleDraftApi();
    }

    public final c provideCafeKeUploadApi() {
        return v.INSTANCE.getCafeKeFileUploadApi();
    }

    public final Lb.a provideCafeReadUnreadHistoryDao(CafeDatabase cafeDatabase0) {
        A.checkNotNullParameter(cafeDatabase0, "database");
        return cafeDatabase0.readCafeUnreadHistoryDao();
    }

    public final ub.b provideCafeWriteArticleApi() {
        return v.INSTANCE.getArticleWriteApi();
    }

    public final R9.a provideCommentsApi() {
        return v.getCommentsApi();
    }

    public final U provideFileUploadUtil(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new U(context0);
    }

    public final s provideMyFeedApi() {
        return v.INSTANCE.getMyFeedApi();
    }

    public final u provideMyNoticeApi() {
        return v.INSTANCE.getMyNoticeApi();
    }

    public final Hb.v provideNoticeChatApi() {
        return v.INSTANCE.getNoticeChatApi();
    }

    public final net.daum.android.cafe.push.a provideNotificationApi() {
        return v.INSTANCE.getNotificationApi();
    }

    public final h provideNotificationDataDao(NotificationDatabase notificationDatabase0) {
        A.checkNotNullParameter(notificationDatabase0, "database");
        return notificationDatabase0.notificationDataDao();
    }

    public final Cc.b provideOcafeApi() {
        return v.INSTANCE.getOcafeApi();
    }

    public final Cc.c provideOcafeCompatApi() {
        return v.INSTANCE.getOcafeCompatApi();
    }

    public final d provideOcafeDataStore(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new d(context0);
    }

    public final Cc.d provideOcafeDevApi() {
        v.INSTANCE.getOcafeDevApi();
        return null;
    }

    public final Cc.e provideOcafeSearchApi() {
        return v.INSTANCE.getOcafeSearchApi();
    }

    public final f provideOcafeUploadApi() {
        return v.INSTANCE.getOcafeUploadApi();
    }

    public final z provideOldSearchApi() {
        return v.getSearchApi();
    }

    public final g provideOtableReadUnreadHistoryDao(CafeDatabase cafeDatabase0) {
        A.checkNotNullParameter(cafeDatabase0, "database");
        return cafeDatabase0.readOtableUnreadHistoryDao();
    }

    public final w providePageViewApi() {
        return v.INSTANCE.getPageApi();
    }

    public final Y8.a providePageViewRepository() {
        return new Y8.a();
    }

    public final Ia.a providePopularApi() {
        return v.getPopularApi();
    }

    public final RetrofitManager provideRetrofitManager() {
        return new RetrofitManager();
    }

    public final E9.a provideSearchContentsApi() {
        return v.INSTANCE.getSearchContentsApi();
    }

    public final C provideV5SearchApi() {
        return v.getV5SearchApi();
    }

    public final VisitLogDao provideVisitLogDao(CafeDatabase cafeDatabase0) {
        A.checkNotNullParameter(cafeDatabase0, "database");
        return cafeDatabase0.visitLogDao();
    }
}

