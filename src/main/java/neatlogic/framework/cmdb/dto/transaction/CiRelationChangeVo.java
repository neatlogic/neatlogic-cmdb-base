package neatlogic.framework.cmdb.dto.transaction;

/** 一组单关系事务的实际变更依据，组编号沿用标准配置项事务组编号。 */
public class CiRelationChangeVo extends TransactionGroupVo {
    private static final long serialVersionUID = 1L;
    private Long transactionId;
    private Long relEntityId;
    private Long relId;
    private Long fromCiEntityId;
    private Long toCiEntityId;
    private Long fromCiId;
    private Long toCiId;
    private boolean delete;
    private Long originalGroupId;
    private Long recoveryGroupId;

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getRelEntityId() {
        return relEntityId;
    }

    public void setRelEntityId(Long relEntityId) {
        this.relEntityId = relEntityId;
    }

    public Long getRelId() {
        return relId;
    }

    public void setRelId(Long relId) {
        this.relId = relId;
    }

    public Long getFromCiEntityId() {
        return fromCiEntityId;
    }

    public void setFromCiEntityId(Long fromCiEntityId) {
        this.fromCiEntityId = fromCiEntityId;
    }

    public Long getToCiEntityId() {
        return toCiEntityId;
    }

    public void setToCiEntityId(Long toCiEntityId) {
        this.toCiEntityId = toCiEntityId;
    }

    public Long getFromCiId() {
        return fromCiId;
    }

    public void setFromCiId(Long fromCiId) {
        this.fromCiId = fromCiId;
    }

    public Long getToCiId() {
        return toCiId;
    }

    public void setToCiId(Long toCiId) {
        this.toCiId = toCiId;
    }

    public boolean isDelete() {
        return delete;
    }

    public void setDelete(boolean delete) {
        this.delete = delete;
    }

    public Long getOriginalGroupId() {
        return originalGroupId;
    }

    public void setOriginalGroupId(Long originalGroupId) {
        this.originalGroupId = originalGroupId;
    }

    public Long getRecoveryGroupId() {
        return recoveryGroupId;
    }

    public void setRecoveryGroupId(Long recoveryGroupId) {
        this.recoveryGroupId = recoveryGroupId;
    }
}
