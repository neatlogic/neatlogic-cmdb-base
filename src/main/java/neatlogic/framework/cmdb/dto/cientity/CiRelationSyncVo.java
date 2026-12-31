package neatlogic.framework.cmdb.dto.cientity;

/** 单条关系变更请求，解除时必须提供原实例编号。 */
public class CiRelationSyncVo {
    private Long relId;
    private Long fromCiEntityId;
    private Long toCiEntityId;
    private Long fromCiId;
    private Long toCiId;
    private Long relEntityId;
    private String description;
    private boolean delete;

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

    public Long getRelEntityId() {
        return relEntityId;
    }

    public void setRelEntityId(Long relEntityId) {
        this.relEntityId = relEntityId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDelete() {
        return delete;
    }

    public void setDelete(boolean delete) {
        this.delete = delete;
    }
}
