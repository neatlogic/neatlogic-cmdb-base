package neatlogic.framework.cmdb.dto.cientity;

/** 关系变更结果，区分本次新建、既有同步实例和外部关系。 */
public class CiRelationSyncResultVo {
    private Long relEntityId;
    private Long transactionId;
    private Long transactionGroupId;
    private Boolean created;
    private Boolean owned;
    private String status;

    public Long getRelEntityId() {
        return relEntityId;
    }

    public void setRelEntityId(Long relEntityId) {
        this.relEntityId = relEntityId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getTransactionGroupId() {
        return transactionGroupId;
    }

    public void setTransactionGroupId(Long transactionGroupId) {
        this.transactionGroupId = transactionGroupId;
    }

    public Boolean getCreated() {
        return created;
    }

    public void setCreated(Boolean created) {
        this.created = created;
    }

    public Boolean getOwned() {
        return owned;
    }

    public void setOwned(Boolean owned) {
        this.owned = owned;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
