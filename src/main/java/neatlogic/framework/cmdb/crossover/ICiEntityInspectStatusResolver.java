package neatlogic.framework.cmdb.crossover;

import neatlogic.framework.crossover.ICrossoverService;

/** 允许巡检模块在资源状态写入时合并同一份报告的额外告警。 */
public interface ICiEntityInspectStatusResolver extends ICrossoverService {
    /** 返回本作业最新报告的合并状态，没有对应报告时保留上报值。 */
    String resolveInspectStatus(Long resourceId, Long jobId, String reportedStatus);
}
