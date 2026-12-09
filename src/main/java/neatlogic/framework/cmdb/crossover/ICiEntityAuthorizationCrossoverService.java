package neatlogic.framework.cmdb.crossover;

import neatlogic.framework.cmdb.enums.group.GroupType;
import neatlogic.framework.crossover.ICrossoverService;

import java.util.Collection;
import java.util.Set;

/** 查询当前用户在配置项上的有效权限。 */
public interface ICiEntityAuthorizationCrossoverService extends ICrossoverService {
    /** 查询可查看的配置项，合并模型及团体授权。 */
    Set<Long> getReadableIds(Collection<Long> ids);

    /** 查询指定类型团体授予的配置项，模型权限不参与判断。 */
    Set<Long> getGroupAuthorizedIds(Collection<Long> ids, GroupType type);
}
