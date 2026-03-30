package ApiInvocation;

import ApiInvocation.InvocationCatalogEntry;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("invocation_outbox")
public class InvocationRecord {
    @Id
    private String id;

    private String owner; // username
    private InvocationStatus status;

    private Integer templateId;
    private InvocationCatalogEntry snapshot; // copie complète du template tiré

    private String createdMonsterId;

    private String lastError;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    // getters/setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public InvocationStatus getStatus() { return status; }
    public void setStatus(InvocationStatus status) { this.status = status; }
    public Integer getTemplateId() { return templateId; }
    public void setTemplateId(Integer templateId) { this.templateId = templateId; }
    public InvocationCatalogEntry getSnapshot() { return snapshot; }
    public void setSnapshot(InvocationCatalogEntry snapshot) { this.snapshot = snapshot; }
    public String getCreatedMonsterId() { return createdMonsterId; }
    public void setCreatedMonsterId(String createdMonsterId) { this.createdMonsterId = createdMonsterId; }
    public String getLastError() { return lastError; }
    public void setLastError(String lastError) { this.lastError = lastError; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}