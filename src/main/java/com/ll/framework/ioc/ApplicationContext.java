package com.ll.framework.ioc;

import com.ll.domain.testPost.testPost.repository.TestPostRepository;
import com.ll.domain.testPost.testPost.service.TestPostService;

import java.util.HashMap;
import java.util.Map;

public class ApplicationContext {
    private final Map<String, Object> bean = new HashMap<>();

    public ApplicationContext() {
        TestPostRepository testPostRepository = new TestPostRepository();
        TestPostService testPostService = new TestPostService(testPostRepository);

        bean.put("testPostRepository", testPostRepository);
        bean.put("testPostService", testPostService);

    }

    public <T> T genBean(String beanName) {
        return (T) bean.get(beanName);
    }
}
