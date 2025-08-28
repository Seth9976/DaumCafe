package net.daum.android.cafe.v5.di;

import android.content.Context;
import androidx.room.J;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.db.CafeDatabase;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryDB;
import net.daum.android.cafe.push.NotificationDatabase;

public final class s0 {
    public static final int $stable = 8;
    public static final s0 INSTANCE;
    public static CafeDatabase a;

    static {
        s0.INSTANCE = new s0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final CafeDatabase access$getCAFE_DATABASE_INSTANCE$p() {
        return s0.a;
    }

    public final ArticleHistoryDB providesArticleHistoryDatabase(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return (ArticleHistoryDB)J.databaseBuilder(context0, ArticleHistoryDB.class, "articleHistories.db").fallbackToDestructiveMigration().build();
    }

    public final CafeDatabase providesCafeDatabase(Context context0) {
        A.checkNotNullParameter(context0, "context");
        CafeDatabase cafeDatabase0 = (CafeDatabase)J.databaseBuilder(context0, CafeDatabase.class, "cafe-database").fallbackToDestructiveMigration().addCallback(new DatabaseModule.providesCafeDatabase.1()).build();  // 初始化器: Landroidx/room/U;-><init>()V
        s0.a = cafeDatabase0;
        if(cafeDatabase0 == null) {
            A.throwUninitializedPropertyAccessException("CAFE_DATABASE_INSTANCE");
            return null;
        }
        return cafeDatabase0;
    }

    public final NotificationDatabase providesNotificationDatabase(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "getApplicationContext(...)");
        return (NotificationDatabase)J.databaseBuilder(context1, NotificationDatabase.class, "notification_database").allowMainThreadQueries().build();
    }
}

