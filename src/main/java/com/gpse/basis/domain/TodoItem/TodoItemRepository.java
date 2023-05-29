package com.gpse.basis.domain.TodoItem;

import com.gpse.basis.domain.Credentials.Credential;
import org.springframework.data.repository.CrudRepository;

public interface TodoItemRepository extends CrudRepository<Credential, Long> {


}
