package com.re.manager_device.service;

import com.re.manager_device.model.BorrowRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BorrowRequestService {

    private final List<BorrowRequest> requests = new ArrayList<>();
    private Long nextId = 1L;

    public void save(BorrowRequest request) {
        request.setId(nextId++);
        requests.add(request);
    }

    public List<BorrowRequest> findAll() {
        return requests;
    }
}