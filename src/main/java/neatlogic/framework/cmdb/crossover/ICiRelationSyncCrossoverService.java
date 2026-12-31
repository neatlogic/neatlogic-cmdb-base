package neatlogic.framework.cmdb.crossover;

import neatlogic.framework.cmdb.dto.cientity.CiRelationSyncResultVo;
import neatlogic.framework.cmdb.dto.cientity.CiRelationSyncVo;
import neatlogic.framework.crossover.ICrossoverService;

/** 以单条关系为单位，复用配置项变更事务和历史。 */
public interface ICiRelationSyncCrossoverService extends ICrossoverService {
    /** 在当前租户事务内提交变更并返回实际关系实例。 */
    CiRelationSyncResultVo apply(CiRelationSyncVo request);

    /** 只读检查模型、双端约束和实例归属，不生成事务。 */
    CiRelationSyncResultVo preview(CiRelationSyncVo request);

    /** 查询原关系实例的解除时间（毫秒），未解除时返回空。 */
    Long getRemovedAt(Long relEntityId);
}
