package c9;

import java.util.Map;
import re.f;
import re.o;
import re.s;
import re.u;
import v7.N;

public interface a {
    @o("v1/admin/changerolecode/{grpcode}/{userid}/{rolecode}")
    N changeRoleCode(@s("grpcode") String arg1, @s("userid") String arg2, @s("rolecode") String arg3);

    @f("v1/folders/{grpcode}")
    N getBoardList(@s("grpcode") String arg1);

    @f("v1/admin/articles/{grpcode}")
    N getManagementArticles(@s("grpcode") String arg1, @u Map arg2);

    @f("v1/statistics/{grpcode}")
    N getStatistics(@s("grpcode") String arg1);

    @o("v1/admin/move/article/{grpcode}/{fldid}/{dataid}/{targetFldid}")
    N moveArticle(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3, @s("targetFldid") String arg4);

    @o("v2/article/delete-spam/{grpcode}/{fldid}/{dataid}")
    N spamArticle(@s("grpcode") String arg1, @s("fldid") String arg2, @s("dataid") String arg3);
}

