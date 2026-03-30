package ApiInvocation;


import ApiInvocation.InvocationRecord;
import ApiInvocation.InvocationStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OutboxRepository extends MongoRepository<InvocationRecord, String> {
    List<InvocationRecord> findByOwnerOrderByCreatedAtDesc(String owner);
    List<InvocationRecord> findByStatusIn(List<InvocationStatus> statuses);
}
