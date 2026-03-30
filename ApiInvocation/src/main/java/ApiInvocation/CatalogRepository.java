package ApiInvocation;

import ApiInvocation.InvocationCatalogEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CatalogRepository extends MongoRepository<InvocationCatalogEntry, Integer> {}