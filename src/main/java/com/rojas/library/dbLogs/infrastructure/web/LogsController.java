package com.rojas.library.dbLogs.infrastructure.web;

import com.rojas.library.dbLogs.application.port.in.LogUseCase;
import com.rojas.library.dbLogs.application.views.LogView;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/logs")
public class LogsController {
    private final LogUseCase logUseCase;

    public LogsController(final LogUseCase logUseCase) {
        this.logUseCase = logUseCase;
    }

    @GetMapping
    public ResponseEntity<List<LogView>> findAll() {
        var logs = logUseCase.getAll();
        return ResponseEntity.ok(logs);
    }
}
